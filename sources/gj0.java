// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class gj0 {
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
        int i2 = xod.a;
        qqd qqdVar = hjd.c;
        Integer valueOf = Integer.valueOf(i);
        return te4.q("Response Code: ", (!qqdVar.containsKey(valueOf) ? hjd.b : (hjd) qqdVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
