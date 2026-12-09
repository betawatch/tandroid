// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class n70 implements sy7 {
    public static final n70 a = new n70();
    public static final ce4 b = ce4.c(TeXSymbolParser.TYPE_ATTR);
    public static final ce4 c = ce4.c("reason");
    public static final ce4 d = ce4.c("frames");
    public static final ce4 e = ce4.c("causedBy");
    public static final ce4 f = ce4.c("overflowCount");

    @Override // x54
    public final void a(Object obj, Object obj2) {
        s13 s13Var = (s13) obj;
        ty7 ty7Var = (ty7) obj2;
        ty7Var.a(b, ((ga0) s13Var).a);
        ga0 ga0Var = (ga0) s13Var;
        ty7Var.a(c, ga0Var.b);
        ty7Var.a(d, ga0Var.c);
        ty7Var.a(e, ga0Var.d);
        ty7Var.e(f, ga0Var.e);
    }
}
