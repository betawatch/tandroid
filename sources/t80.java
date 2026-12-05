// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class t80 implements gx7 {
    public static final t80 a = new t80();
    public static final ud4 b = ud4.c("sessionId");
    public static final ud4 c = ud4.c("firstSessionId");
    public static final ud4 d = ud4.c("sessionIndex");
    public static final ud4 e = ud4.c("eventTimestampUs");
    public static final ud4 f = ud4.c("dataCollectionStatus");
    public static final ud4 g = ud4.c("firebaseInstallationId");
    public static final ud4 h = ud4.c("firebaseAuthenticationToken");

    @Override // p54
    public final void a(Object obj, Object obj2) {
        uga ugaVar = (uga) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.a(b, ugaVar.a);
        hx7Var.a(c, ugaVar.b);
        hx7Var.e(d, ugaVar.c);
        hx7Var.g(e, ugaVar.d);
        hx7Var.a(f, ugaVar.e);
        hx7Var.a(g, ugaVar.f);
        hx7Var.a(h, ugaVar.g);
    }
}
