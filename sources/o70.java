// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class o70 implements iz7 {
    public static final o70 a = new o70();
    public static final se4 b = se4.c(TeXSymbolParser.TYPE_ATTR);
    public static final se4 c = se4.c("reason");
    public static final se4 d = se4.c("frames");
    public static final se4 e = se4.c("causedBy");
    public static final se4 f = se4.c("overflowCount");

    @Override // m64
    public final void a(Object obj, Object obj2) {
        c23 c23Var = (c23) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.a(b, ((ha0) c23Var).a);
        ha0 ha0Var = (ha0) c23Var;
        jz7Var.a(c, ha0Var.b);
        jz7Var.a(d, ha0Var.c);
        jz7Var.a(e, ha0Var.d);
        jz7Var.e(f, ha0Var.e);
    }
}
