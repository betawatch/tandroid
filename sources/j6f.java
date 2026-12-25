// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class j6f {
    public static final void a(xd1 xd1Var, v13 v13Var, boolean z) {
        Object r = xd1Var.r();
        Throwable f = xd1Var.f(r);
        Object tu9Var = f != null ? new tu9(f) : xd1Var.g(r);
        if (!z) {
            v13Var.resumeWith(tu9Var);
            return;
        }
        v13Var.getClass();
        sv3 sv3Var = (sv3) v13Var;
        w13 w13Var = sv3Var.e;
        Object obj = sv3Var.h;
        i23 context = w13Var.getContext();
        Object c = y4e.c(context, obj);
        vsc c2 = c != y4e.a ? w1f.c(w13Var, context, c) : null;
        try {
            w13Var.resumeWith(tu9Var);
            if (c2 == null || c2.S()) {
                y4e.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                y4e.a(context, c);
            }
            throw th;
        }
    }
}
