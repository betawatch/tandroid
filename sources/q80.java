// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class q80 implements gx7 {
    public static final q80 a = new q80();
    public static final ud4 b = ud4.c("performance");
    public static final ud4 c = ud4.c("crashlytics");
    public static final ud4 d = ud4.c("sessionSamplingRate");

    @Override // p54
    public final void a(Object obj, Object obj2) {
        s83 s83Var = (s83) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.a(b, s83Var.a);
        hx7Var.a(c, s83Var.b);
        hx7Var.f(d, s83Var.c);
    }
}
