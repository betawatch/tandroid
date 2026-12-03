// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class tpe {
    public static final void a(vb1 vb1Var, wy2 wy2Var, boolean z) {
        Object r = vb1Var.r();
        Throwable f = vb1Var.f(r);
        Object rj9Var = f != null ? new rj9(f) : vb1Var.g(r);
        if (!z) {
            wy2Var.resumeWith(rj9Var);
            return;
        }
        wy2Var.getClass();
        zq3 zq3Var = (zq3) wy2Var;
        xy2 xy2Var = zq3Var.e;
        Object obj = zq3Var.h;
        jz2 context = xy2Var.getContext();
        Object c = xod.c(context, obj);
        yec c2 = c != xod.a ? pke.c(xy2Var, context, c) : null;
        try {
            xy2Var.resumeWith(rj9Var);
            if (c2 == null || c2.S()) {
                xod.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                xod.a(context, c);
            }
            throw th;
        }
    }
}
