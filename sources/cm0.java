// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
        lx7 lx7Var = em0Var.q;
        if (lx7Var == null) {
            lx7Var = new lx7();
            em0Var.q = lx7Var;
        }
        em0.f(lx7Var, il0Var);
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
            if ((c & 32767) != 0 && !b0g.b(c)) {
                i = 2;
            }
            yl0Var = new yl0(zl0Var, i);
        }
        em0 em0Var = (em0) weakReference.get();
        lx7 lx7Var = em0Var.p;
        if (lx7Var == null) {
            lx7Var = new lx7();
            em0Var.p = lx7Var;
        }
        em0.f(lx7Var, yl0Var);
    }
}
