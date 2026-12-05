// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class g8e implements gx7 {
    public static final g8e a = new g8e();
    public static final ud4 b = new ud4("logEventKey", a10.n(wub.r(jxd.class, new bwd(1))));
    public static final ud4 c = new ud4("eventCount", a10.n(wub.r(jxd.class, new bwd(2))));
    public static final ud4 d = new ud4("inferenceDurationStats", a10.n(wub.r(jxd.class, new bwd(3))));

    @Override // p54
    public final void a(Object obj, Object obj2) {
        m2e m2eVar = (m2e) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.a(b, m2eVar.a);
        hx7Var.a(c, m2eVar.b);
        hx7Var.a(d, m2eVar.c);
    }
}
