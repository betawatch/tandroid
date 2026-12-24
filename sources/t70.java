// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class t70 implements m08 {
    public static final t70 a = new t70();
    public static final pe4 b = pe4.c("batteryLevel");
    public static final pe4 c = pe4.c("batteryVelocity");
    public static final pe4 d = pe4.c("proximityOn");
    public static final pe4 e = pe4.c("orientation");
    public static final pe4 f = pe4.c("ramUsed");
    public static final pe4 g = pe4.c("diskUsed");

    @Override // k64
    public final void a(Object obj, Object obj2) {
        h23 h23Var = (h23) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, ((oa0) h23Var).a);
        oa0 oa0Var = (oa0) h23Var;
        n08Var.e(c, oa0Var.b);
        n08Var.d(d, oa0Var.c);
        n08Var.e(e, oa0Var.d);
        n08Var.g(f, oa0Var.e);
        n08Var.g(g, oa0Var.f);
    }
}
