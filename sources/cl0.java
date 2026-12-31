// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cl0 extends r60 {
    public final WeakReference a;

    public cl0(el0 el0Var) {
        this.a = new WeakReference(el0Var);
    }

    @Override // r60
    public final void a(int i, CharSequence charSequence) {
        WeakReference weakReference = this.a;
        if (weakReference.get() == null || ((el0) weakReference.get()).m || !((el0) weakReference.get()).l) {
            return;
        }
        el0 el0Var = (el0) weakReference.get();
        ik0 ik0Var = new ik0(i, charSequence);
        hn7 hn7Var = el0Var.q;
        if (hn7Var == null) {
            hn7Var = new hn7();
            el0Var.q = hn7Var;
        }
        el0.f(hn7Var, ik0Var);
    }

    @Override // r60
    public final void b(yk0 yk0Var) {
        WeakReference weakReference = this.a;
        if (weakReference.get() == null || !((el0) weakReference.get()).l) {
            return;
        }
        int i = -1;
        if (yk0Var.b == -1) {
            zk0 zk0Var = yk0Var.a;
            int c = ((el0) weakReference.get()).c();
            if ((c & 32767) != 0 && !a2h.b(c)) {
                i = 2;
            }
            yk0Var = new yk0(zk0Var, i);
        }
        el0 el0Var = (el0) weakReference.get();
        hn7 hn7Var = el0Var.p;
        if (hn7Var == null) {
            hn7Var = new hn7();
            el0Var.p = hn7Var;
        }
        el0.f(hn7Var, yk0Var);
    }
}
