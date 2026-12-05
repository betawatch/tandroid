// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class ire {
    public static final void a(wb1 wb1Var, wy2 wy2Var, boolean z) {
        Object r = wb1Var.r();
        Throwable f = wb1Var.f(r);
        Object xk9Var = f != null ? new xk9(f) : wb1Var.g(r);
        if (!z) {
            wy2Var.resumeWith(xk9Var);
            return;
        }
        wy2Var.getClass();
        ar3 ar3Var = (ar3) wy2Var;
        xy2 xy2Var = ar3Var.e;
        Object obj = ar3Var.h;
        jz2 context = xy2Var.getContext();
        Object c = mqd.c(context, obj);
        ngc c2 = c != mqd.a ? dme.c(xy2Var, context, c) : null;
        try {
            xy2Var.resumeWith(xk9Var);
            if (c2 == null || c2.S()) {
                mqd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                mqd.a(context, c);
            }
            throw th;
        }
    }
}
