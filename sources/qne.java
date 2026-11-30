// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class qne {
    public static final void a(xa1 xa1Var, kx2 kx2Var, boolean z) {
        Object r = xa1Var.r();
        Throwable f = xa1Var.f(r);
        Object xh9Var = f != null ? new xh9(f) : xa1Var.g(r);
        if (!z) {
            kx2Var.resumeWith(xh9Var);
            return;
        }
        kx2Var.getClass();
        lp3 lp3Var = (lp3) kx2Var;
        lx2 lx2Var = lp3Var.e;
        Object obj = lp3Var.h;
        xx2 context = lx2Var.getContext();
        Object c = smd.c(context, obj);
        wcc c2 = c != smd.a ? iie.c(lx2Var, context, c) : null;
        try {
            lx2Var.resumeWith(xh9Var);
            if (c2 == null || c2.S()) {
                smd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                smd.a(context, c);
            }
            throw th;
        }
    }
}
