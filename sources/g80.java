// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class g80 implements t68 {
    public static final g80 a = new g80();
    public static final cj4 b = cj4.c("requestTimeMs");
    public static final cj4 c = cj4.c("requestUptimeMs");
    public static final cj4 d = cj4.c("clientInfo");
    public static final cj4 e = cj4.c("logSource");
    public static final cj4 f = cj4.c("logSourceName");
    public static final cj4 g = cj4.c("logEvent");
    public static final cj4 h = cj4.c("qosTier");

    @Override // ha4
    public final void a(Object obj, Object obj2) {
        hr6 hr6Var = (hr6) obj;
        u68 u68Var = (u68) obj2;
        u68Var.g(b, ((vc0) hr6Var).a);
        vc0 vc0Var = (vc0) hr6Var;
        u68Var.g(c, vc0Var.b);
        u68Var.a(d, vc0Var.c);
        u68Var.a(e, vc0Var.d);
        u68Var.a(f, vc0Var.e);
        u68Var.a(g, vc0Var.f);
        u68Var.a(h, dg9.a);
    }
}
