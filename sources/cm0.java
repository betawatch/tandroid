// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cm0 extends m70 {
    public final WeakReference a;

    public cm0(em0 em0Var) {
        this.a = new WeakReference(em0Var);
    }

    @Override // m70
    public final void a(int i, CharSequence charSequence) {
        WeakReference weakReference = this.a;
        if (weakReference.get() == null || ((em0) weakReference.get()).m || !((em0) weakReference.get()).l) {
            return;
        }
        em0 em0Var = (em0) weakReference.get();
        il0 il0Var = new il0(i, charSequence);
        xw7 xw7Var = em0Var.q;
        if (xw7Var == null) {
            xw7Var = new xw7();
            em0Var.q = xw7Var;
        }
        em0.f(xw7Var, il0Var);
    }

    @Override // m70
    public final void b(yl0 yl0Var) {
        WeakReference weakReference = this.a;
        if (weakReference.get() == null || !((em0) weakReference.get()).l) {
            return;
        }
        int i = -1;
        if (yl0Var.b == -1) {
            zl0 zl0Var = yl0Var.a;
            int c = ((em0) weakReference.get()).c();
            if ((c & 32767) != 0 && !nyf.b(c)) {
                i = 2;
            }
            yl0Var = new yl0(zl0Var, i);
        }
        em0 em0Var = (em0) weakReference.get();
        xw7 xw7Var = em0Var.p;
        if (xw7Var == null) {
            xw7Var = new xw7();
            em0Var.p = xw7Var;
        }
        em0.f(xw7Var, yl0Var);
    }
}
