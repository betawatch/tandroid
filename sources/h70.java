// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class h70 implements xv7 {
    public static final h70 a = new h70();
    public static final ld4 b = ld4.c("batteryLevel");
    public static final ld4 c = ld4.c("batteryVelocity");
    public static final ld4 d = ld4.c("proximityOn");
    public static final ld4 e = ld4.c("orientation");
    public static final ld4 f = ld4.c("ramUsed");
    public static final ld4 g = ld4.c("diskUsed");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        p13 p13Var = (p13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((ca0) p13Var).a);
        ca0 ca0Var = (ca0) p13Var;
        yv7Var.e(c, ca0Var.b);
        yv7Var.d(d, ca0Var.c);
        yv7Var.e(e, ca0Var.d);
        yv7Var.g(f, ca0Var.e);
        yv7Var.g(g, ca0Var.f);
    }
}
