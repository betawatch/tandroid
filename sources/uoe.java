// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class uoe {
    public static final void a(jb1 jb1Var, dy2 dy2Var, boolean z) {
        Object r = jb1Var.r();
        Throwable f = jb1Var.f(r);
        Object bj9Var = f != null ? new bj9(f) : jb1Var.g(r);
        if (!z) {
            dy2Var.resumeWith(bj9Var);
            return;
        }
        dy2Var.getClass();
        eq3 eq3Var = (eq3) dy2Var;
        ey2 ey2Var = eq3Var.e;
        Object obj = eq3Var.h;
        qy2 context = ey2Var.getContext();
        Object c = xnd.c(context, obj);
        dec c2 = c != xnd.a ? qje.c(ey2Var, context, c) : null;
        try {
            ey2Var.resumeWith(bj9Var);
            if (c2 == null || c2.S()) {
                xnd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                xnd.a(context, c);
            }
            throw th;
        }
    }
}
