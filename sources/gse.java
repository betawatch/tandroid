// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class gse {
    public static final void a(gc1 gc1Var, gz2 gz2Var, boolean z) {
        Object r = gc1Var.r();
        Throwable f = gc1Var.f(r);
        Object cm9Var = f != null ? new cm9(f) : gc1Var.g(r);
        if (!z) {
            gz2Var.resumeWith(cm9Var);
            return;
        }
        gz2Var.getClass();
        ir3 ir3Var = (ir3) gz2Var;
        hz2 hz2Var = ir3Var.e;
        Object obj = ir3Var.h;
        tz2 context = hz2Var.getContext();
        Object c = jrd.c(context, obj);
        ohc c2 = c != jrd.a ? cne.c(hz2Var, context, c) : null;
        try {
            hz2Var.resumeWith(cm9Var);
            if (c2 == null || c2.S()) {
                jrd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                jrd.a(context, c);
            }
            throw th;
        }
    }
}
