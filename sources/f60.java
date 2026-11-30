// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class f60 implements cu7 {
    public static final f60 a = new f60();
    public static final ub4 b = ub4.c(TeXSymbolParser.TYPE_ATTR);
    public static final ub4 c = ub4.c("reason");
    public static final ub4 d = ub4.c("frames");
    public static final ub4 e = ub4.c("causedBy");
    public static final ub4 f = ub4.c("overflowCount");

    @Override // x34
    public final void a(Object obj, Object obj2) {
        wz2 wz2Var = (wz2) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, ((y80) wz2Var).a);
        y80 y80Var = (y80) wz2Var;
        du7Var.a(c, y80Var.b);
        du7Var.a(d, y80Var.c);
        du7Var.a(e, y80Var.d);
        du7Var.e(f, y80Var.e);
    }
}
