import java.util.Scanner;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        char arr[]=new char[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.next().charAt(0);
        }
        int sum=0;
        for(int i=0;i<n;i++){
            int result=arr[i]-'a'+1;
            sum+=result;
            
        }
        System.out.println(sum);
    }
}