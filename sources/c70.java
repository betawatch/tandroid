// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class c70 implements gx7 {
    public static final c70 a = new c70();
    public static final ud4 b = ud4.c("threads");
    public static final ud4 c = ud4.c("exception");
    public static final ud4 d = ud4.c("appExitInfo");
    public static final ud4 e = ud4.c("profilingManagerInfo");
    public static final ud4 f = ud4.c("signal");
    public static final ud4 g = ud4.c("binaries");

    @Override // p54
    public final void a(Object obj, Object obj2) {
        m13 m13Var = (m13) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.a(b, ((u90) m13Var).a);
        u90 u90Var = (u90) m13Var;
        hx7Var.a(c, u90Var.b);
        hx7Var.a(d, u90Var.c);
        hx7Var.a(e, u90Var.d);
        hx7Var.a(f, u90Var.e);
        hx7Var.a(g, u90Var.f);
    }
}
