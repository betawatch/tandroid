// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class j70 implements gx7 {
    public static final j70 a = new j70();
    public static final ud4 b = ud4.c("timestamp");
    public static final ud4 c = ud4.c(TeXSymbolParser.TYPE_ATTR);
    public static final ud4 d = ud4.c("app");
    public static final ud4 e = ud4.c("device");
    public static final ud4 f = ud4.c("log");
    public static final ud4 g = ud4.c("rollouts");

    @Override // p54
    public final void a(Object obj, Object obj2) {
        u13 u13Var = (u13) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.g(b, ((r90) u13Var).a);
        r90 r90Var = (r90) u13Var;
        hx7Var.a(c, r90Var.b);
        hx7Var.a(d, r90Var.c);
        hx7Var.a(e, r90Var.d);
        hx7Var.a(f, r90Var.e);
        hx7Var.a(g, r90Var.f);
    }
}
