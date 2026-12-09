// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pj0 {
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
        int i2 = tud.a;
        nwd nwdVar = epd.c;
        Integer valueOf = Integer.valueOf(i);
        return bh4.q("Response Code: ", (!nwdVar.containsKey(valueOf) ? epd.b : (epd) nwdVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
