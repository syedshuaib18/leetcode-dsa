class Solution {
    public boolean canAliceWin(int n) {
        int count=0;
        for(int i=10;i>1;i--){
            if(n>=i){
            n=n-i;
            count++;}
            else {break;}
        }

        return count%2!=0;
    

    }
}