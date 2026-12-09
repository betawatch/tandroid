// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class tk0 extends c60 {
    public final WeakReference a;

    public tk0(vk0 vk0Var) {
        this.a = new WeakReference(vk0Var);
    }

    @Override // c60
    public final void a(int i, CharSequence charSequence) {
        WeakReference weakReference = this.a;
        if (weakReference.get() == null || ((vk0) weakReference.get()).m || !((vk0) weakReference.get()).l) {
            return;
        }
        vk0 vk0Var = (vk0) weakReference.get();
        zj0 zj0Var = new zj0(i, charSequence);
        qp7 qp7Var = vk0Var.q;
        if (qp7Var == null) {
            qp7Var = new qp7();
            vk0Var.q = qp7Var;
        }
        vk0.f(qp7Var, zj0Var);
    }

    @Override // c60
    public final void b(pk0 pk0Var) {
        WeakReference weakReference = this.a;
        if (weakReference.get() == null || !((vk0) weakReference.get()).l) {
            return;
        }
        int i = -1;
        if (pk0Var.b == -1) {
            qk0 qk0Var = pk0Var.a;
            int c = ((vk0) weakReference.get()).c();
            if ((c & 32767) != 0 && !q1e.b(c)) {
                i = 2;
            }
            pk0Var = new pk0(qk0Var, i);
        }
        vk0 vk0Var = (vk0) weakReference.get();
        qp7 qp7Var = vk0Var.p;
        if (qp7Var == null) {
            qp7Var = new qp7();
            vk0Var.p = qp7Var;
        }
        vk0.f(qp7Var, pk0Var);
    }
}
