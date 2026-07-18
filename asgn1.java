//ques1
import java.util.Scanner;
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int N=sc.nextInt();
    for(int i=1;i<=N;i++){
        if(i%2==0){
            System.out.println(i+"-> Even");
        }
        else{
            System.out.println(i+"-> Odd");
        }
    }
}

//ques2
import java.util.Scanner;
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    for(int i=1;i<=n;i++){
        for(int j=1;j<=10;j++){
             System.out.print(i*j+" ");
        }
        System.out.println();
    }
}

//ques3
import java.util.Scanner;
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int start=sc.nextInt();
    int end=sc.nextInt();
   
    for (int i=start;i<=end;i++){
        int count=0;
        for(int j=2;j<=i/2;j++){
            if(i%j==0){
                count+=1;
            }
        }
        if(count==0){
            System.out.println(i);
        }
    }
}




//ques4
import java.util.Scanner;
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int secret_num=27;
    boolean flag=false;
    for(int i=0;i<5;i++){
        int n=sc.nextInt();
        if(n<27){
            System.out.println("Too Low");
        }
        else if(n==27){
            System.out.println("Congratualtions! You guessed it.");
            flag=true;
            break;
        }
        else if(n>27){
            System.out.println("Too High");
        }
        
    }
    if(flag==false){
        System.out.println("Btter Luck Next Time!");
    }
}


//ques5
import java.util.Scanner;
public static void main(String[] args){
    Scanner sc= new Scanner(System.in);
    int start=sc.nextInt();
    int end =sc.nextInt();
    for(int i=start;i<=end;i++){
        int temp=i;
        int rem=0;
        int fsum=0;
        while(temp>0){
            rem=temp%10;
            int fact=1;
            for(int j=1;j<=rem;j++){
                fact=fact*j;
            }
            fsum+=fact;
            temp=temp/10;
        }
        if(fsum==i){
            System.out.println(i);
        }
    }
}