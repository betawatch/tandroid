// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l28 extends gf9 {
    public k77 c;
    public Integer d;
    public wb e;
    public boolean f;
    public int h;

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.b() == 0) {
            return false;
        }
        return this.c.D(ig9Var);
    }

    @Override // mf9
    public final int b() {
        k77 k77Var = this.c;
        int K = k77Var.K();
        k77Var.N0 = K;
        return K + 1;
    }

    @Override // mf9
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        if (i > 0) {
            this.c.t(ig9Var, i - 1);
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        if (i != -983904) {
            return this.c.x(viewGroup, i);
        }
        wb wbVar = new wb((byte) 23, viewGroup.getContext(), this);
        this.e = wbVar;
        return new re9(wbVar);
    }
}
