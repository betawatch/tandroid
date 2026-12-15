// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class o70 implements cz7 {
    public static final o70 a = new o70();
    public static final pe4 b = pe4.c(TeXSymbolParser.TYPE_ATTR);
    public static final pe4 c = pe4.c("reason");
    public static final pe4 d = pe4.c("frames");
    public static final pe4 e = pe4.c("causedBy");
    public static final pe4 f = pe4.c("overflowCount");

    @Override // j64
    public final void a(Object obj, Object obj2) {
        c23 c23Var = (c23) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.a(b, ((ha0) c23Var).a);
        ha0 ha0Var = (ha0) c23Var;
        dz7Var.a(c, ha0Var.b);
        dz7Var.a(d, ha0Var.c);
        dz7Var.a(e, ha0Var.d);
        dz7Var.e(f, ha0Var.e);
    }
}
