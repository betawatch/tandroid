// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class q80 implements f68 {
    public static final q80 a = new q80();
    public static final bj4 b = bj4.c("identifier");
    public static final bj4 c = bj4.c("version");
    public static final bj4 d = bj4.c("displayVersion");
    public static final bj4 e = bj4.c("organization");
    public static final bj4 f = bj4.c("installationUuid");
    public static final bj4 g = bj4.c("developmentPlatform");
    public static final bj4 h = bj4.c("developmentPlatformVersion");

    @Override // ga4
    public final void a(Object obj, Object obj2) {
        y33 y33Var = (y33) obj;
        g68 g68Var = (g68) obj2;
        g68Var.a(b, ((gb0) y33Var).a);
        gb0 gb0Var = (gb0) y33Var;
        g68Var.a(c, gb0Var.b);
        g68Var.a(d, gb0Var.c);
        g68Var.a(e, null);
        g68Var.a(f, gb0Var.d);
        g68Var.a(g, gb0Var.e);
        g68Var.a(h, gb0Var.f);
    }
}
