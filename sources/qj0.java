// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qj0 {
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
        int i2 = swd.a;
        myd mydVar = drd.c;
        Integer valueOf = Integer.valueOf(i);
        return jo4.q("Response Code: ", (!mydVar.containsKey(valueOf) ? drd.b : (drd) mydVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
