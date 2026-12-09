// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class t70 implements sy7 {
    public static final t70 a = new t70();
    public static final ce4 b = ce4.c("timestamp");
    public static final ce4 c = ce4.c(TeXSymbolParser.TYPE_ATTR);
    public static final ce4 d = ce4.c("app");
    public static final ce4 e = ce4.c("device");
    public static final ce4 f = ce4.c("log");
    public static final ce4 g = ce4.c("rollouts");

    @Override // x54
    public final void a(Object obj, Object obj2) {
        e23 e23Var = (e23) obj;
        ty7 ty7Var = (ty7) obj2;
        ty7Var.g(b, ((ba0) e23Var).a);
        ba0 ba0Var = (ba0) e23Var;
        ty7Var.a(c, ba0Var.b);
        ty7Var.a(d, ba0Var.c);
        ty7Var.a(e, ba0Var.d);
        ty7Var.a(f, ba0Var.e);
        ty7Var.a(g, ba0Var.f);
    }
}
