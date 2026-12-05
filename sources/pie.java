// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pie implements gx7 {
    public static final pie a = new pie();
    public static final ud4 b = new ud4("imageFormat", a10.n(wub.r(jxd.class, new bwd(1))));
    public static final ud4 c = new ud4("originalImageSize", a10.n(wub.r(jxd.class, new bwd(2))));
    public static final ud4 d = new ud4("compressedImageSize", a10.n(wub.r(jxd.class, new bwd(3))));
    public static final ud4 e = new ud4("isOdmlImage", a10.n(wub.r(jxd.class, new bwd(4))));

    @Override // p54
    public final void a(Object obj, Object obj2) {
        r3f r3fVar = (r3f) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.a(b, r3fVar.a);
        hx7Var.a(c, r3fVar.b);
        hx7Var.a(d, null);
        hx7Var.a(e, null);
    }
}
