// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class j80 implements f68 {
    public static final j80 a = new j80();
    public static final bj4 b = bj4.c("pid");
    public static final bj4 c = bj4.c("processName");
    public static final bj4 d = bj4.c("reasonCode");
    public static final bj4 e = bj4.c("importance");
    public static final bj4 f = bj4.c("pss");
    public static final bj4 g = bj4.c("rss");
    public static final bj4 h = bj4.c("timestamp");
    public static final bj4 i = bj4.c("traceFile");
    public static final bj4 j = bj4.c("buildIdMappingForArch");

    @Override // ga4
    public final void a(Object obj, Object obj2) {
        r33 r33Var = (r33) obj;
        g68 g68Var = (g68) obj2;
        g68Var.e(b, ((xa0) r33Var).a);
        xa0 xa0Var = (xa0) r33Var;
        g68Var.a(c, xa0Var.b);
        g68Var.e(d, xa0Var.c);
        g68Var.e(e, xa0Var.d);
        g68Var.g(f, xa0Var.e);
        g68Var.g(g, xa0Var.f);
        g68Var.g(h, xa0Var.g);
        g68Var.a(i, xa0Var.h);
        g68Var.a(j, xa0Var.i);
    }
}
