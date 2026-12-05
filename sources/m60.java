// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class m60 implements gx7 {
    public static final m60 a = new m60();
    public static final ud4 b = ud4.c("requestTimeMs");
    public static final ud4 c = ud4.c("requestUptimeMs");
    public static final ud4 d = ud4.c("clientInfo");
    public static final ud4 e = ud4.c("logSource");
    public static final ud4 f = ud4.c("logSourceName");
    public static final ud4 g = ud4.c("logEvent");
    public static final ud4 h = ud4.c("qosTier");

    @Override // p54
    public final void a(Object obj, Object obj2) {
        qi6 qi6Var = (qi6) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.g(b, ((bb0) qi6Var).a);
        bb0 bb0Var = (bb0) qi6Var;
        hx7Var.g(c, bb0Var.b);
        hx7Var.a(d, bb0Var.c);
        hx7Var.a(e, bb0Var.d);
        hx7Var.a(f, bb0Var.e);
        hx7Var.a(g, bb0Var.f);
        hx7Var.a(h, i59.a);
    }
}
