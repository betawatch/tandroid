// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class uk0 extends d60 {
    public final WeakReference a;

    public uk0(wk0 wk0Var) {
        this.a = new WeakReference(wk0Var);
    }

    @Override // d60
    public final void a(int i, CharSequence charSequence) {
        WeakReference weakReference = this.a;
        if (weakReference.get() == null || ((wk0) weakReference.get()).m || !((wk0) weakReference.get()).l) {
            return;
        }
        wk0 wk0Var = (wk0) weakReference.get();
        ak0 ak0Var = new ak0(i, charSequence);
        cq7 cq7Var = wk0Var.q;
        if (cq7Var == null) {
            cq7Var = new cq7();
            wk0Var.q = cq7Var;
        }
        wk0.f(cq7Var, ak0Var);
    }

    @Override // d60
    public final void b(qk0 qk0Var) {
        WeakReference weakReference = this.a;
        if (weakReference.get() == null || !((wk0) weakReference.get()).l) {
            return;
        }
        int i = -1;
        if (qk0Var.b == -1) {
            rk0 rk0Var = qk0Var.a;
            int c = ((wk0) weakReference.get()).c();
            if ((c & 32767) != 0 && !l3e.b(c)) {
                i = 2;
            }
            qk0Var = new qk0(rk0Var, i);
        }
        wk0 wk0Var = (wk0) weakReference.get();
        cq7 cq7Var = wk0Var.p;
        if (cq7Var == null) {
            cq7Var = new cq7();
            wk0Var.p = cq7Var;
        }
        wk0.f(cq7Var, qk0Var);
    }
}
