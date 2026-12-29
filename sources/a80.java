// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class a80 implements s08 {
    public static final a80 a = new a80();
    public static final lf4 b = lf4.c("identifier");
    public static final lf4 c = lf4.c("version");
    public static final lf4 d = lf4.c("displayVersion");
    public static final lf4 e = lf4.c("organization");
    public static final lf4 f = lf4.c("installationUuid");
    public static final lf4 g = lf4.c("developmentPlatform");
    public static final lf4 h = lf4.c("developmentPlatformVersion");

    @Override // s64
    public final void a(Object obj, Object obj2) {
        f13 f13Var = (f13) obj;
        t08 t08Var = (t08) obj2;
        t08Var.a(b, ((qa0) f13Var).a);
        qa0 qa0Var = (qa0) f13Var;
        t08Var.a(c, qa0Var.b);
        t08Var.a(d, qa0Var.c);
        t08Var.a(e, null);
        t08Var.a(f, qa0Var.d);
        t08Var.a(g, qa0Var.e);
        t08Var.a(h, qa0Var.f);
    }
}
