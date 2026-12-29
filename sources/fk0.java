// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fk0 {
    public int a;
    public int b;
    public String c;

    public static g1 a() {
        g1 g1Var = new g1();
        g1Var.b = 0;
        g1Var.c = "";
        return g1Var;
    }

    public final String toString() {
        int i = this.a;
        int i2 = xmg.a;
        qog qogVar = ihg.c;
        Integer valueOf = Integer.valueOf(i);
        return zt6.p("Response Code: ", (!qogVar.containsKey(valueOf) ? ihg.b : (ihg) qogVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
