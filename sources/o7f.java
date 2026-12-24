// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class o7f {
    public static final void a(zd1 zd1Var, x13 x13Var, boolean z) {
        Object r = zd1Var.r();
        Throwable f = zd1Var.f(r);
        Object tv9Var = f != null ? new tv9(f) : zd1Var.g(r);
        if (!z) {
            x13Var.resumeWith(tv9Var);
            return;
        }
        x13Var.getClass();
        uv3 uv3Var = (uv3) x13Var;
        y13 y13Var = uv3Var.e;
        Object obj = uv3Var.h;
        k23 context = y13Var.getContext();
        Object c = g6e.c(context, obj);
        euc c2 = c != g6e.a ? z2f.c(y13Var, context, c) : null;
        try {
            y13Var.resumeWith(tv9Var);
            if (c2 == null || c2.S()) {
                g6e.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                g6e.a(context, c);
            }
            throw th;
        }
    }
}
