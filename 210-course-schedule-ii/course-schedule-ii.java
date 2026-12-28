class Solution {
    public int[] findOrder(int num, int[][] pre) {
        List<Integer> ans = new ArrayList<>();
        Map<Integer, List<Integer>> map = new HashMap<>();
        for(int i = 0;i < num ; i++)
            map.put(i, new ArrayList<>());
        int[] in = new int[num];
        for(int i = 0; i < pre.length; i++){
            int u = pre[i][1];
            int v = pre[i][0];
            map.get(u).add(v);
            in[v]++;
        }
        Queue<Integer> q = new LinkedList<>();
        Set<Integer> set = new HashSet<>();
        for(int i = 0;i < num;i++){
            if(in[i] == 0){
                q.add(i);
                set.add(i);
            }
        }
        int c = 0;
        while(!q.isEmpty()){
            int u = q.remove();
            c++;
            ans.add(u);
            for(int v : map.get(u)){
                in[v]--;
                if(in[v] == 0){
                    q.add(v);
                    set.add(v);
                }
            }
        }
        int[] a = new int[num];
        for(int i=0;i<ans.size();i++)
            a[i] = ans.get(i);
        return c != num ? new int[0] : a;
    }
}