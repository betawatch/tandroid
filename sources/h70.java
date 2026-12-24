// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class h70 implements m08 {
    public static final h70 a = new h70();
    public static final pe4 b = pe4.c("identifier");
    public static final pe4 c = pe4.c("version");
    public static final pe4 d = pe4.c("displayVersion");
    public static final pe4 e = pe4.c("organization");
    public static final pe4 f = pe4.c("installationUuid");
    public static final pe4 g = pe4.c("developmentPlatform");
    public static final pe4 h = pe4.c("developmentPlatformVersion");

    @Override // k64
    public final void a(Object obj, Object obj2) {
        x13 x13Var = (x13) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, ((x90) x13Var).a);
        x90 x90Var = (x90) x13Var;
        n08Var.a(c, x90Var.b);
        n08Var.a(d, x90Var.c);
        n08Var.a(e, null);
        n08Var.a(f, x90Var.d);
        n08Var.a(g, x90Var.e);
        n08Var.a(h, x90Var.f);
    }
}
