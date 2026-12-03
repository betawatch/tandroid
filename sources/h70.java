// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class h70 implements wv7 {
    public static final h70 a = new h70();
    public static final kd4 b = kd4.c("batteryLevel");
    public static final kd4 c = kd4.c("batteryVelocity");
    public static final kd4 d = kd4.c("proximityOn");
    public static final kd4 e = kd4.c("orientation");
    public static final kd4 f = kd4.c("ramUsed");
    public static final kd4 g = kd4.c("diskUsed");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        p13 p13Var = (p13) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.a(b, ((ca0) p13Var).a);
        ca0 ca0Var = (ca0) p13Var;
        xv7Var.e(c, ca0Var.b);
        xv7Var.d(d, ca0Var.c);
        xv7Var.e(e, ca0Var.d);
        xv7Var.g(f, ca0Var.e);
        xv7Var.g(g, ca0Var.f);
    }
}
