// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class fme {
    public static final void a(xb1 xb1Var, fy2 fy2Var, boolean z) {
        Object r = xb1Var.r();
        Throwable f = xb1Var.f(r);
        Object ah9Var = f != null ? new ah9(f) : xb1Var.g(r);
        if (!z) {
            fy2Var.resumeWith(ah9Var);
            return;
        }
        fy2Var.getClass();
        fq3 fq3Var = (fq3) fy2Var;
        gy2 gy2Var = fq3Var.e;
        Object obj = fq3Var.h;
        sy2 context = gy2Var.getContext();
        Object c = lld.c(context, obj);
        acc c2 = c != lld.a ? wge.c(gy2Var, context, c) : null;
        try {
            gy2Var.resumeWith(ah9Var);
            if (c2 == null || c2.S()) {
                lld.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                lld.a(context, c);
            }
            throw th;
        }
    }
}
