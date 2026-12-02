// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class i60 implements hv7 {
    public static final i60 a = new i60();
    public static final pc4 b = pc4.c("identifier");
    public static final pc4 c = pc4.c("version");
    public static final pc4 d = pc4.c("displayVersion");
    public static final pc4 e = pc4.c("organization");
    public static final pc4 f = pc4.c("installationUuid");
    public static final pc4 g = pc4.c("developmentPlatform");
    public static final pc4 h = pc4.c("developmentPlatformVersion");

    @Override // t44
    public final void a(Object obj, Object obj2) {
        m03 m03Var = (m03) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.a(b, ((y80) m03Var).a);
        y80 y80Var = (y80) m03Var;
        iv7Var.a(c, y80Var.b);
        iv7Var.a(d, y80Var.c);
        iv7Var.a(e, null);
        iv7Var.a(f, y80Var.d);
        iv7Var.a(g, y80Var.e);
        iv7Var.a(h, y80Var.f);
    }
}
