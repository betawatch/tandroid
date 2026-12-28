// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class h80 implements mz7 {
    public static final h80 a = new h80();
    public static final kf4 b = kf4.c(TeXSymbolParser.TYPE_ATTR);
    public static final kf4 c = kf4.c("reason");
    public static final kf4 d = kf4.c("frames");
    public static final kf4 e = kf4.c("causedBy");
    public static final kf4 f = kf4.c("overflowCount");

    @Override // r64
    public final void a(Object obj, Object obj2) {
        h13 h13Var = (h13) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.a(b, ((ab0) h13Var).a);
        ab0 ab0Var = (ab0) h13Var;
        nz7Var.a(c, ab0Var.b);
        nz7Var.a(d, ab0Var.c);
        nz7Var.a(e, ab0Var.d);
        nz7Var.e(f, ab0Var.e);
    }
}
