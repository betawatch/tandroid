// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jk0 extends s50 {
    public final WeakReference a;

    public jk0(lk0 lk0Var) {
        this.a = new WeakReference(lk0Var);
    }

    @Override // s50
    public final void a(int i, CharSequence charSequence) {
        WeakReference weakReference = this.a;
        if (weakReference.get() == null || ((lk0) weakReference.get()).m || !((lk0) weakReference.get()).l) {
            return;
        }
        lk0 lk0Var = (lk0) weakReference.get();
        pj0 pj0Var = new pj0(i, charSequence);
        do7 do7Var = lk0Var.q;
        if (do7Var == null) {
            do7Var = new do7();
            lk0Var.q = do7Var;
        }
        lk0.f(do7Var, pj0Var);
    }

    @Override // s50
    public final void b(fk0 fk0Var) {
        WeakReference weakReference = this.a;
        if (weakReference.get() == null || !((lk0) weakReference.get()).l) {
            return;
        }
        int i = -1;
        if (fk0Var.b == -1) {
            gk0 gk0Var = fk0Var.a;
            int c = ((lk0) weakReference.get()).c();
            if ((c & 32767) != 0 && !t0e.b(c)) {
                i = 2;
            }
            fk0Var = new fk0(gk0Var, i);
        }
        lk0 lk0Var = (lk0) weakReference.get();
        do7 do7Var = lk0Var.p;
        if (do7Var == null) {
            do7Var = new do7();
            lk0Var.p = do7Var;
        }
        lk0.f(do7Var, fk0Var);
    }
}
