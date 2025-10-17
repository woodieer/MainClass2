public class MainClass{
	public static void main(String[] args){
		Books read = new Books();
		read.setName ("Harry Potter");
		read.setGenre   ("Fantasy");
		read.setAuthor  ("J.K.Rowling");
		read.setPages (678);
		read.setGlava  (11) ;


		System.out.println("name=" + read.getName() + " genre=" + read.getGenre() + " author=" + read.getAuthor() + " pages=" + read.getPages() + " glava=" + read.getGlava());

	}
}

    class Books{
	private String name;
	private String genre;
	private String author;
	private int pages;
	private int glava;

	public String getName(){return name;}
	public void setName(String nm){
		name = nm;

	}

	public String  getGenre(){return genre;}
	public void setGenre(String gen){
		this.genre=gen;
	}

	public String getAuthor(){return author;}
	public void setAuthor(String aut){
		this.author = aut;
	}

	public int getPages(){return pages;}
	public void setPages(int pag){
		this.pages = pag;
	}

	public int getGlava(){return glava;}
	public void setGlava(int gl){
		this.glava = gl;
	}




	





    

    

