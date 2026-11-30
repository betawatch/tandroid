// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class k60 implements cu7 {
    public static final k60 a = new k60();
    public static final ub4 b = ub4.c("batteryLevel");
    public static final ub4 c = ub4.c("batteryVelocity");
    public static final ub4 d = ub4.c("proximityOn");
    public static final ub4 e = ub4.c("orientation");
    public static final ub4 f = ub4.c("ramUsed");
    public static final ub4 g = ub4.c("diskUsed");

    @Override // x34
    public final void a(Object obj, Object obj2) {
        d03 d03Var = (d03) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, ((f90) d03Var).a);
        f90 f90Var = (f90) d03Var;
        du7Var.e(c, f90Var.b);
        du7Var.d(d, f90Var.c);
        du7Var.e(e, f90Var.d);
        du7Var.g(f, f90Var.e);
        du7Var.g(g, f90Var.f);
    }
}
