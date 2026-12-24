// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class mxe {
    public static final void a(gc1 gc1Var, nz2 nz2Var, boolean z) {
        Object r = gc1Var.r();
        Throwable f = gc1Var.f(r);
        Object ap9Var = f != null ? new ap9(f) : gc1Var.g(r);
        if (!z) {
            nz2Var.resumeWith(ap9Var);
            return;
        }
        nz2Var.getClass();
        bs3 bs3Var = (bs3) nz2Var;
        oz2 oz2Var = bs3Var.e;
        Object obj = bs3Var.h;
        a03 context = oz2Var.getContext();
        Object c = qwd.c(context, obj);
        vlc c2 = c != qwd.a ? ese.c(oz2Var, context, c) : null;
        try {
            oz2Var.resumeWith(ap9Var);
            if (c2 == null || c2.S()) {
                qwd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                qwd.a(context, c);
            }
            throw th;
        }
    }
}
