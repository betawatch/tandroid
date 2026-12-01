// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class toe {
    public static final void a(jb1 jb1Var, dy2 dy2Var, boolean z) {
        Object r = jb1Var.r();
        Throwable f = jb1Var.f(r);
        Object bj9Var = f != null ? new bj9(f) : jb1Var.g(r);
        if (!z) {
            dy2Var.resumeWith(bj9Var);
            return;
        }
        dy2Var.getClass();
        fq3 fq3Var = (fq3) dy2Var;
        ey2 ey2Var = fq3Var.e;
        Object obj = fq3Var.h;
        qy2 context = ey2Var.getContext();
        Object c = wnd.c(context, obj);
        bec c2 = c != wnd.a ? pje.c(ey2Var, context, c) : null;
        try {
            ey2Var.resumeWith(bj9Var);
            if (c2 == null || c2.S()) {
                wnd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                wnd.a(context, c);
            }
            throw th;
        }
    }
}
