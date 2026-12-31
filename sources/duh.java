// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class duh {
    public static final void a(xb1 xb1Var, hx2 hx2Var, boolean z) {
        Object r = xb1Var.r();
        Throwable f = xb1Var.f(r);
        Object oi9Var = f != null ? new oi9(f) : xb1Var.g(r);
        if (!z) {
            hx2Var.resumeWith(oi9Var);
            return;
        }
        hx2Var.getClass();
        yq3 yq3Var = (yq3) hx2Var;
        ix2 ix2Var = yq3Var.e;
        Object obj = yq3Var.h;
        ux2 context = ix2Var.getContext();
        Object c = hrg.c(context, obj);
        wff c2 = c != hrg.a ? sqh.c(ix2Var, context, c) : null;
        try {
            ix2Var.resumeWith(oi9Var);
            if (c2 == null || c2.S()) {
                hrg.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                hrg.a(context, c);
            }
            throw th;
        }
    }
}
