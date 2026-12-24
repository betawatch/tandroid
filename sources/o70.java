// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class o70 implements m08 {
    public static final o70 a = new o70();
    public static final pe4 b = pe4.c(TeXSymbolParser.TYPE_ATTR);
    public static final pe4 c = pe4.c("reason");
    public static final pe4 d = pe4.c("frames");
    public static final pe4 e = pe4.c("causedBy");
    public static final pe4 f = pe4.c("overflowCount");

    @Override // k64
    public final void a(Object obj, Object obj2) {
        a23 a23Var = (a23) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, ((ha0) a23Var).a);
        ha0 ha0Var = (ha0) a23Var;
        n08Var.a(c, ha0Var.b);
        n08Var.a(d, ha0Var.c);
        n08Var.a(e, ha0Var.d);
        n08Var.e(f, ha0Var.e);
    }
}
