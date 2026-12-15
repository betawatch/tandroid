// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class o70 implements fz7 {
    public static final o70 a = new o70();
    public static final re4 b = re4.c(TeXSymbolParser.TYPE_ATTR);
    public static final re4 c = re4.c("reason");
    public static final re4 d = re4.c("frames");
    public static final re4 e = re4.c("causedBy");
    public static final re4 f = re4.c("overflowCount");

    @Override // l64
    public final void a(Object obj, Object obj2) {
        c23 c23Var = (c23) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.a(b, ((ha0) c23Var).a);
        ha0 ha0Var = (ha0) c23Var;
        gz7Var.a(c, ha0Var.b);
        gz7Var.a(d, ha0Var.c);
        gz7Var.a(e, ha0Var.d);
        gz7Var.e(f, ha0Var.e);
    }
}
