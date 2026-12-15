// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class kue {
    public static final void a(jc1 jc1Var, qz2 qz2Var, boolean z) {
        Object r = jc1Var.r();
        Throwable f = jc1Var.f(r);
        Object dn9Var = f != null ? new dn9(f) : jc1Var.g(r);
        if (!z) {
            qz2Var.resumeWith(dn9Var);
            return;
        }
        qz2Var.getClass();
        yr3 yr3Var = (yr3) qz2Var;
        rz2 rz2Var = yr3Var.e;
        Object obj = yr3Var.h;
        d03 context = rz2Var.getContext();
        Object c = itd.c(context, obj);
        hjc c2 = c != itd.a ? hpe.c(rz2Var, context, c) : null;
        try {
            rz2Var.resumeWith(dn9Var);
            if (c2 == null || c2.S()) {
                itd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                itd.a(context, c);
            }
            throw th;
        }
    }
}
