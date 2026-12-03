// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class spe {
    public static final void a(wb1 wb1Var, xy2 xy2Var, boolean z) {
        Object r = wb1Var.r();
        Throwable f = wb1Var.f(r);
        Object rj9Var = f != null ? new rj9(f) : wb1Var.g(r);
        if (!z) {
            xy2Var.resumeWith(rj9Var);
            return;
        }
        xy2Var.getClass();
        ar3 ar3Var = (ar3) xy2Var;
        yy2 yy2Var = ar3Var.e;
        Object obj = ar3Var.h;
        kz2 context = yy2Var.getContext();
        Object c = wod.c(context, obj);
        yec c2 = c != wod.a ? oke.c(yy2Var, context, c) : null;
        try {
            yy2Var.resumeWith(rj9Var);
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
