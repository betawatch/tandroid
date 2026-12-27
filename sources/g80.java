// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class g80 implements f68 {
    public static final g80 a = new g80();
    public static final bj4 b = bj4.c("requestTimeMs");
    public static final bj4 c = bj4.c("requestUptimeMs");
    public static final bj4 d = bj4.c("clientInfo");
    public static final bj4 e = bj4.c("logSource");
    public static final bj4 f = bj4.c("logSourceName");
    public static final bj4 g = bj4.c("logEvent");
    public static final bj4 h = bj4.c("qosTier");

    @Override // ga4
    public final void a(Object obj, Object obj2) {
        fr6 fr6Var = (fr6) obj;
        g68 g68Var = (g68) obj2;
        g68Var.g(b, ((vc0) fr6Var).a);
        vc0 vc0Var = (vc0) fr6Var;
        g68Var.g(c, vc0Var.b);
        g68Var.a(d, vc0Var.c);
        g68Var.a(e, vc0Var.d);
        g68Var.a(f, vc0Var.e);
        g68Var.a(g, vc0Var.f);
        g68Var.a(h, df9.a);
    }
}
