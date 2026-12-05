// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class j80 implements gx7 {
    public static final j80 a = new j80();
    public static final ud4 b = new ud4("currentCacheSizeBytes", a10.n(a10.m(e39.class, new jy(1))));
    public static final ud4 c = new ud4("maxCacheSizeBytes", a10.n(a10.m(e39.class, new jy(2))));

    @Override // p54
    public final void a(Object obj, Object obj2) {
        mcb mcbVar = (mcb) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.g(b, mcbVar.a);
        hx7Var.g(c, mcbVar.b);
    }
}
