// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class mhe implements gx7 {
    public static final mhe a = new mhe();
    public static final ud4 b = new ud4("maxMs", a10.n(wub.r(jxd.class, new bwd(1))));
    public static final ud4 c = new ud4("minMs", a10.n(wub.r(jxd.class, new bwd(2))));
    public static final ud4 d = new ud4("avgMs", a10.n(wub.r(jxd.class, new bwd(3))));
    public static final ud4 e = new ud4("firstQuartileMs", a10.n(wub.r(jxd.class, new bwd(4))));
    public static final ud4 f = new ud4("medianMs", a10.n(wub.r(jxd.class, new bwd(5))));
    public static final ud4 g = new ud4("thirdQuartileMs", a10.n(wub.r(jxd.class, new bwd(6))));

    @Override // p54
    public final void a(Object obj, Object obj2) {
        r2f r2fVar = (r2f) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.a(b, r2fVar.a);
        hx7Var.a(c, r2fVar.b);
        hx7Var.a(d, r2fVar.c);
        hx7Var.a(e, r2fVar.d);
        hx7Var.a(f, r2fVar.e);
        hx7Var.a(g, r2fVar.f);
    }
}
