// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hy7 extends z79 {
    public u27 c;
    public Integer d;
    public wb e;
    public boolean f;
    public int h;

    @Override // z79
    public final boolean D(z89 z89Var) {
        if (z89Var.b() == 0) {
            return false;
        }
        return this.c.D(z89Var);
    }

    @Override // d89
    public final int b() {
        u27 u27Var = this.c;
        int K = u27Var.K();
        u27Var.Q0 = K;
        return K + 1;
    }

    @Override // d89
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        if (i > 0) {
            this.c.t(z89Var, i - 1);
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        if (i != -983904) {
            return this.c.x(viewGroup, i);
        }
        wb wbVar = new wb((byte) 25, viewGroup.getContext(), this);
        this.e = wbVar;
        return new k79(wbVar);
    }
}
