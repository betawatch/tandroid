// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class i80 implements k68 {
    public static final i80 a = new i80();
    public static final hj4 b = hj4.c("requestTimeMs");
    public static final hj4 c = hj4.c("requestUptimeMs");
    public static final hj4 d = hj4.c("clientInfo");
    public static final hj4 e = hj4.c("logSource");
    public static final hj4 f = hj4.c("logSourceName");
    public static final hj4 g = hj4.c("logEvent");
    public static final hj4 h = hj4.c("qosTier");

    @Override // la4
    public final void a(Object obj, Object obj2) {
        lr6 lr6Var = (lr6) obj;
        l68 l68Var = (l68) obj2;
        l68Var.g(b, ((xc0) lr6Var).a);
        xc0 xc0Var = (xc0) lr6Var;
        l68Var.g(c, xc0Var.b);
        l68Var.a(d, xc0Var.c);
        l68Var.a(e, xc0Var.d);
        l68Var.a(f, xc0Var.e);
        l68Var.a(g, xc0Var.f);
        l68Var.a(h, if9.a);
    }
}
