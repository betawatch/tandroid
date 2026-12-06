// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class b70 implements nx7 {
    public static final b70 a = new b70();
    public static final yd4 b = yd4.c("identifier");
    public static final yd4 c = yd4.c("version");
    public static final yd4 d = yd4.c("displayVersion");
    public static final yd4 e = yd4.c("organization");
    public static final yd4 f = yd4.c("installationUuid");
    public static final yd4 g = yd4.c("developmentPlatform");
    public static final yd4 h = yd4.c("developmentPlatformVersion");

    @Override // t54
    public final void a(Object obj, Object obj2) {
        k13 k13Var = (k13) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.a(b, ((r90) k13Var).a);
        r90 r90Var = (r90) k13Var;
        ox7Var.a(c, r90Var.b);
        ox7Var.a(d, r90Var.c);
        ox7Var.a(e, null);
        ox7Var.a(f, r90Var.d);
        ox7Var.a(g, r90Var.e);
        ox7Var.a(h, r90Var.f);
    }
}
