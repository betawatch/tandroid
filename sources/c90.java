// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class c90 implements f68 {
    public static final c90 a = new c90();
    public static final bj4 b = bj4.c("batteryLevel");
    public static final bj4 c = bj4.c("batteryVelocity");
    public static final bj4 d = bj4.c("proximityOn");
    public static final bj4 e = bj4.c("orientation");
    public static final bj4 f = bj4.c("ramUsed");
    public static final bj4 g = bj4.c("diskUsed");

    @Override // ga4
    public final void a(Object obj, Object obj2) {
        i43 i43Var = (i43) obj;
        g68 g68Var = (g68) obj2;
        g68Var.a(b, ((xb0) i43Var).a);
        xb0 xb0Var = (xb0) i43Var;
        g68Var.e(c, xb0Var.b);
        g68Var.d(d, xb0Var.c);
        g68Var.e(e, xb0Var.d);
        g68Var.g(f, xb0Var.e);
        g68Var.g(g, xb0Var.f);
    }
}
