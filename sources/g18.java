// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class g18 extends be9 {
    public g67 c;
    public Integer d;
    public vb e;
    public boolean f;
    public int h;

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.b() == 0) {
            return false;
        }
        return this.c.D(ef9Var);
    }

    @Override // ie9
    public final int b() {
        g67 g67Var = this.c;
        int K = g67Var.K();
        g67Var.N0 = K;
        return K + 1;
    }

    @Override // ie9
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        if (i > 0) {
            this.c.t(ef9Var, i - 1);
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        if (i != -983904) {
            return this.c.x(viewGroup, i);
        }
        vb vbVar = new vb((byte) 23, viewGroup.getContext(), this);
        this.e = vbVar;
        return new md9(vbVar);
    }
}
