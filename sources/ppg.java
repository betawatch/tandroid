// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ppg {
    public static final void a(sd1 sd1Var, o13 o13Var, boolean z) {
        Object r = sd1Var.r();
        Throwable f = sd1Var.f(r);
        Object pu9Var = f != null ? new pu9(f) : sd1Var.g(r);
        if (!z) {
            o13Var.resumeWith(pu9Var);
            return;
        }
        o13Var.getClass();
        nv3 nv3Var = (nv3) o13Var;
        p13 p13Var = nv3Var.e;
        Object obj = nv3Var.h;
        b23 context = p13Var.getContext();
        Object c = bof.c(context, obj);
        wbe c2 = c != bof.a ? hlg.c(p13Var, context, c) : null;
        try {
            p13Var.resumeWith(pu9Var);
            if (c2 == null || c2.S()) {
                bof.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                bof.a(context, c);
            }
            throw th;
        }
    }
}
