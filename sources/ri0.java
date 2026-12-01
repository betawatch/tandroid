// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ri0 {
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
        int i2 = hrd.a;
        btd btdVar = rld.c;
        Integer valueOf = Integer.valueOf(i);
        return nf4.r("Response Code: ", (!btdVar.containsKey(valueOf) ? rld.b : (rld) btdVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
