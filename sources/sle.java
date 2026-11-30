// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class sle {
    public static final void a(xa1 xa1Var, ix2 ix2Var, boolean z) {
        Object r = xa1Var.r();
        Throwable f = xa1Var.f(r);
        Object qg9Var = f != null ? new qg9(f) : xa1Var.g(r);
        if (!z) {
            ix2Var.resumeWith(qg9Var);
            return;
        }
        ix2Var.getClass();
        ip3 ip3Var = (ip3) ix2Var;
        jx2 jx2Var = ip3Var.e;
        Object obj = ip3Var.h;
        vx2 context = jx2Var.getContext();
        Object c = ukd.c(context, obj);
        pbc c2 = c != ukd.a ? d7e.c(jx2Var, context, c) : null;
        try {
            jx2Var.resumeWith(qg9Var);
            if (c2 == null || c2.S()) {
                ukd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                ukd.a(context, c);
            }
            throw th;
        }
    }
}
