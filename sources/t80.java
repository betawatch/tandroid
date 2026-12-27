// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class t80 implements f68 {
    public static final t80 a = new t80();
    public static final bj4 b = bj4.c("generator");
    public static final bj4 c = bj4.c("identifier");
    public static final bj4 d = bj4.c("appQualitySessionId");
    public static final bj4 e = bj4.c("startedAt");
    public static final bj4 f = bj4.c("endedAt");
    public static final bj4 g = bj4.c("crashed");
    public static final bj4 h = bj4.c("app");
    public static final bj4 i = bj4.c("user");
    public static final bj4 j = bj4.c("os");
    public static final bj4 k = bj4.c("device");
    public static final bj4 l = bj4.c("events");
    public static final bj4 m = bj4.c("generatorType");

    @Override // ga4
    public final void a(Object obj, Object obj2) {
        q43 q43Var = (q43) obj;
        g68 g68Var = (g68) obj2;
        g68Var.a(b, ((fb0) q43Var).a);
        fb0 fb0Var = (fb0) q43Var;
        g68Var.a(c, fb0Var.b.getBytes(r43.a));
        g68Var.a(d, fb0Var.c);
        g68Var.g(e, fb0Var.d);
        g68Var.a(f, fb0Var.e);
        g68Var.d(g, fb0Var.f);
        g68Var.a(h, fb0Var.g);
        g68Var.a(i, fb0Var.h);
        g68Var.a(j, fb0Var.i);
        g68Var.a(k, fb0Var.j);
        g68Var.a(l, fb0Var.k);
        g68Var.e(m, fb0Var.l);
    }
}
