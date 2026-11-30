// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class f60 implements us7 {
    public static final f60 a = new f60();
    public static final ob4 b = ob4.c(TeXSymbolParser.TYPE_ATTR);
    public static final ob4 c = ob4.c("reason");
    public static final ob4 d = ob4.c("frames");
    public static final ob4 e = ob4.c("causedBy");
    public static final ob4 f = ob4.c("overflowCount");

    @Override // u34
    public final void a(Object obj, Object obj2) {
        vz2 vz2Var = (vz2) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.a(b, ((y80) vz2Var).a);
        y80 y80Var = (y80) vz2Var;
        vs7Var.a(c, y80Var.b);
        vs7Var.a(d, y80Var.c);
        vs7Var.a(e, y80Var.d);
        vs7Var.e(f, y80Var.e);
    }
}
