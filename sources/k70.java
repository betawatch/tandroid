// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class k70 implements vt7 {
    public static final k70 a = new k70();
    public static final ob4 b = ob4.c("requestTimeMs");
    public static final ob4 c = ob4.c("requestUptimeMs");
    public static final ob4 d = ob4.c("clientInfo");
    public static final ob4 e = ob4.c("logSource");
    public static final ob4 f = ob4.c("logSourceName");
    public static final ob4 g = ob4.c("logEvent");
    public static final ob4 h = ob4.c("qosTier");

    @Override // c34
    public final void a(Object obj, Object obj2) {
        zf6 zf6Var = (zf6) obj;
        wt7 wt7Var = (wt7) obj2;
        wt7Var.g(b, ((zb0) zf6Var).a);
        zb0 zb0Var = (zb0) zf6Var;
        wt7Var.g(c, zb0Var.b);
        wt7Var.a(d, zb0Var.c);
        wt7Var.a(e, zb0Var.d);
        wt7Var.a(f, zb0Var.e);
        wt7Var.a(g, zb0Var.f);
        wt7Var.a(h, f09.a);
    }
}
