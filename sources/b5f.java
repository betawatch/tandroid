// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class b5f {
    public static final void a(ad1 ad1Var, v03 v03Var, boolean z) {
        Object r = ad1Var.r();
        Throwable f = ad1Var.f(r);
        Object cu9Var = f != null ? new cu9(f) : ad1Var.g(r);
        if (!z) {
            v03Var.resumeWith(cu9Var);
            return;
        }
        v03Var.getClass();
        nu3 nu3Var = (nu3) v03Var;
        w03 w03Var = nu3Var.e;
        Object obj = nu3Var.h;
        i13 context = w03Var.getContext();
        Object c = r3e.c(context, obj);
        wrc c2 = c != r3e.a ? l0f.c(w03Var, context, c) : null;
        try {
            w03Var.resumeWith(cu9Var);
            if (c2 == null || c2.S()) {
                r3e.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                r3e.a(context, c);
            }
            throw th;
        }
    }
}
