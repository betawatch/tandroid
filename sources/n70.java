// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class n70 implements fy7 {
    public static final n70 a = new n70();
    public static final be4 b = be4.c(TeXSymbolParser.TYPE_ATTR);
    public static final be4 c = be4.c("reason");
    public static final be4 d = be4.c("frames");
    public static final be4 e = be4.c("causedBy");
    public static final be4 f = be4.c("overflowCount");

    @Override // v54
    public final void a(Object obj, Object obj2) {
        q13 q13Var = (q13) obj;
        gy7 gy7Var = (gy7) obj2;
        gy7Var.a(b, ((ga0) q13Var).a);
        ga0 ga0Var = (ga0) q13Var;
        gy7Var.a(c, ga0Var.b);
        gy7Var.a(d, ga0Var.c);
        gy7Var.a(e, ga0Var.d);
        gy7Var.e(f, ga0Var.e);
    }
}
