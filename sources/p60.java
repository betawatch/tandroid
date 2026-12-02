// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class p60 implements hv7 {
    public static final p60 a = new p60();
    public static final pc4 b = pc4.c(TeXSymbolParser.TYPE_ATTR);
    public static final pc4 c = pc4.c("reason");
    public static final pc4 d = pc4.c("frames");
    public static final pc4 e = pc4.c("causedBy");
    public static final pc4 f = pc4.c("overflowCount");

    @Override // t44
    public final void a(Object obj, Object obj2) {
        p03 p03Var = (p03) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.a(b, ((i90) p03Var).a);
        i90 i90Var = (i90) p03Var;
        iv7Var.a(c, i90Var.b);
        iv7Var.a(d, i90Var.c);
        iv7Var.a(e, i90Var.d);
        iv7Var.e(f, i90Var.e);
    }
}
