class Solution {
    public int missingNumber(int[] nums) {
        int sum =0;
        int n = nums.length;
        int a = n*(n+1);
        int ans = a/2;

        for(int i=0;i<n;i++){
            sum = sum + nums[i];
        }
        int diff = ans-sum;

        return diff;
    }
}