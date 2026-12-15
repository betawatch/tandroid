// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class gue {
    public static final void a(jc1 jc1Var, qz2 qz2Var, boolean z) {
        Object r = jc1Var.r();
        Throwable f = jc1Var.f(r);
        Object an9Var = f != null ? new an9(f) : jc1Var.g(r);
        if (!z) {
            qz2Var.resumeWith(an9Var);
            return;
        }
        qz2Var.getClass();
        xr3 xr3Var = (xr3) qz2Var;
        rz2 rz2Var = xr3Var.e;
        Object obj = xr3Var.h;
        d03 context = rz2Var.getContext();
        Object c = etd.c(context, obj);
        djc c2 = c != etd.a ? dpe.c(rz2Var, context, c) : null;
        try {
            rz2Var.resumeWith(an9Var);
            if (c2 == null || c2.S()) {
                etd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                etd.a(context, c);
            }
            throw th;
        }
    }
}
