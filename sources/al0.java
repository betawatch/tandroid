// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class al0 extends q60 {
    public final WeakReference a;

    public al0(cl0 cl0Var) {
        this.a = new WeakReference(cl0Var);
    }

    @Override // q60
    public final void a(int i, CharSequence charSequence) {
        WeakReference weakReference = this.a;
        if (weakReference.get() == null || ((cl0) weakReference.get()).m || !((cl0) weakReference.get()).l) {
            return;
        }
        cl0 cl0Var = (cl0) weakReference.get();
        hk0 hk0Var = new hk0(i, charSequence);
        sk7 sk7Var = cl0Var.q;
        if (sk7Var == null) {
            sk7Var = new sk7();
            cl0Var.q = sk7Var;
        }
        cl0.f(sk7Var, hk0Var);
    }

    @Override // q60
    public final void b(wk0 wk0Var) {
        WeakReference weakReference = this.a;
        if (weakReference.get() == null || !((cl0) weakReference.get()).l) {
            return;
        }
        int i = -1;
        if (wk0Var.b == -1) {
            xk0 xk0Var = wk0Var.a;
            int c = ((cl0) weakReference.get()).c();
            if ((c & 32767) != 0 && !t1h.b(c)) {
                i = 2;
            }
            wk0Var = new wk0(xk0Var, i);
        }
        cl0 cl0Var = (cl0) weakReference.get();
        sk7 sk7Var = cl0Var.p;
        if (sk7Var == null) {
            sk7Var = new sk7();
            cl0Var.p = sk7Var;
        }
        cl0.f(sk7Var, wk0Var);
    }
}
