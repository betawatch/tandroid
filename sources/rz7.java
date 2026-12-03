// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rz7 extends kc9 {
    public o57 c;
    public Integer d;
    public tb e;
    public boolean f;
    public int h;

    @Override // kc9
    public final boolean D(od9 od9Var) {
        if (od9Var.b() == 0) {
            return false;
        }
        return this.c.D(od9Var);
    }

    @Override // rc9
    public final int b() {
        o57 o57Var = this.c;
        int K = o57Var.K();
        o57Var.N0 = K;
        return K + 1;
    }

    @Override // rc9
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        if (i > 0) {
            this.c.t(od9Var, i - 1);
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        if (i != -983904) {
            return this.c.x(viewGroup, i);
        }
        tb tbVar = new tb((byte) 23, viewGroup.getContext(), this);
        this.e = tbVar;
        return new vb9(tbVar);
    }
}
