// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ej0 {
    public int a;
    public int b;
    public String c;

    public static h1 a() {
        h1 h1Var = new h1();
        h1Var.b = 0;
        h1Var.c = "";
        return h1Var;
    }

    public final String toString() {
        int i = this.a;
        int i2 = hsd.a;
        aud audVar = rmd.c;
        Integer valueOf = Integer.valueOf(i);
        return jg4.q("Response Code: ", (!audVar.containsKey(valueOf) ? rmd.b : (rmd) audVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
