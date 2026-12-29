// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class olh {
    public static final void a(mc1 mc1Var, wy2 wy2Var, boolean z) {
        Object r = mc1Var.r();
        Throwable f = mc1Var.f(r);
        Object bo9Var = f != null ? new bo9(f) : mc1Var.g(r);
        if (!z) {
            wy2Var.resumeWith(bo9Var);
            return;
        }
        wy2Var.getClass();
        os3 os3Var = (os3) wy2Var;
        xy2 xy2Var = os3Var.e;
        Object obj = os3Var.h;
        jz2 context = xy2Var.getContext();
        Object c = ojg.c(context, obj);
        r7f c2 = c != ojg.a ? qhh.c(xy2Var, context, c) : null;
        try {
            xy2Var.resumeWith(bo9Var);
            if (c2 == null || c2.S()) {
                ojg.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                ojg.a(context, c);
            }
            throw th;
        }
    }
}
