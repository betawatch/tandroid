// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
        sn7 sn7Var = lk0Var.q;
        if (sn7Var == null) {
            sn7Var = new sn7();
            lk0Var.q = sn7Var;
        }
        lk0.f(sn7Var, pj0Var);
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
            if ((c & 32767) != 0 && !dzd.b(c)) {
                i = 2;
            }
            fk0Var = new fk0(gk0Var, i);
        }
        lk0 lk0Var = (lk0) weakReference.get();
        sn7 sn7Var = lk0Var.p;
        if (sn7Var == null) {
            sn7Var = new sn7();
            lk0Var.p = sn7Var;
        }
        lk0.f(sn7Var, fk0Var);
    }
}
