// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class iue {
    public static final void a(jc1 jc1Var, qz2 qz2Var, boolean z) {
        Object r = jc1Var.r();
        Throwable f = jc1Var.f(r);
        Object bn9Var = f != null ? new bn9(f) : jc1Var.g(r);
        if (!z) {
            qz2Var.resumeWith(bn9Var);
            return;
        }
        qz2Var.getClass();
        yr3 yr3Var = (yr3) qz2Var;
        rz2 rz2Var = yr3Var.e;
        Object obj = yr3Var.h;
        d03 context = rz2Var.getContext();
        Object c = gtd.c(context, obj);
        fjc c2 = c != gtd.a ? fpe.c(rz2Var, context, c) : null;
        try {
            rz2Var.resumeWith(bn9Var);
            if (c2 == null || c2.S()) {
                gtd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                gtd.a(context, c);
            }
            throw th;
        }
    }
}
