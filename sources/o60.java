// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class o60 implements et7 {
    public static final o60 a = new o60();
    public static final vb4 b = vb4.c("requestTimeMs");
    public static final vb4 c = vb4.c("requestUptimeMs");
    public static final vb4 d = vb4.c("clientInfo");
    public static final vb4 e = vb4.c("logSource");
    public static final vb4 f = vb4.c("logSourceName");
    public static final vb4 g = vb4.c("logEvent");
    public static final vb4 h = vb4.c("qosTier");

    @Override // q44
    public final void a(Object obj, Object obj2) {
        dg6 dg6Var = (dg6) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.g(b, ((db0) dg6Var).a);
        db0 db0Var = (db0) dg6Var;
        ft7Var.g(c, db0Var.b);
        ft7Var.a(d, db0Var.c);
        ft7Var.a(e, db0Var.d);
        ft7Var.a(f, db0Var.e);
        ft7Var.a(g, db0Var.f);
        ft7Var.a(h, e19.a);
    }
}
