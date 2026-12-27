// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class q80 implements t68 {
    public static final q80 a = new q80();
    public static final cj4 b = cj4.c("identifier");
    public static final cj4 c = cj4.c("version");
    public static final cj4 d = cj4.c("displayVersion");
    public static final cj4 e = cj4.c("organization");
    public static final cj4 f = cj4.c("installationUuid");
    public static final cj4 g = cj4.c("developmentPlatform");
    public static final cj4 h = cj4.c("developmentPlatformVersion");

    @Override // ha4
    public final void a(Object obj, Object obj2) {
        z33 z33Var = (z33) obj;
        u68 u68Var = (u68) obj2;
        u68Var.a(b, ((gb0) z33Var).a);
        gb0 gb0Var = (gb0) z33Var;
        u68Var.a(c, gb0Var.b);
        u68Var.a(d, gb0Var.c);
        u68Var.a(e, null);
        u68Var.a(f, gb0Var.d);
        u68Var.a(g, gb0Var.e);
        u68Var.a(h, gb0Var.f);
    }
}
