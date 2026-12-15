// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        dq7 dq7Var = wk0Var.q;
        if (dq7Var == null) {
            dq7Var = new dq7();
            wk0Var.q = dq7Var;
        }
        wk0.f(dq7Var, ak0Var);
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
            if ((c & 32767) != 0 && !n3e.b(c)) {
                i = 2;
            }
            qk0Var = new qk0(rk0Var, i);
        }
        wk0 wk0Var = (wk0) weakReference.get();
        dq7 dq7Var = wk0Var.p;
        if (dq7Var == null) {
            dq7Var = new dq7();
            wk0Var.p = dq7Var;
        }
        wk0.f(dq7Var, qk0Var);
    }
}
