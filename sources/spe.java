// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class spe {
    public static final void a(vb1 vb1Var, wy2 wy2Var, boolean z) {
        Object r = vb1Var.r();
        Throwable f = vb1Var.f(r);
        Object qj9Var = f != null ? new qj9(f) : vb1Var.g(r);
        if (!z) {
            wy2Var.resumeWith(qj9Var);
            return;
        }
        wy2Var.getClass();
        zq3 zq3Var = (zq3) wy2Var;
        xy2 xy2Var = zq3Var.e;
        Object obj = zq3Var.h;
        jz2 context = xy2Var.getContext();
        Object c = wod.c(context, obj);
        xec c2 = c != wod.a ? oke.c(xy2Var, context, c) : null;
        try {
            xy2Var.resumeWith(qj9Var);
            if (c2 == null || c2.S()) {
                wod.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                wod.a(context, c);
            }
            throw th;
        }
    }
}
