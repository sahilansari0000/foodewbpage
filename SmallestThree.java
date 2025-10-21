class SmallestThree 
{
	public static void main(String[] args) 
	{
		int a = 23;
		int b = 56;
		int c = 64;
		int result = (a<=b && a<=c) ? a : (b<=c) ? b : c ;
		System.out.println(" The given 3 number is :- ");
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(" The smallest number is : "+result);
	}
}
