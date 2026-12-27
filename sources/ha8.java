// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ha8 extends on9 {
    public ge7 c;
    public Integer d;
    public wb e;
    public boolean f;
    public int h;

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        if (qo9Var.b() == 0) {
            return false;
        }
        return this.c.D(qo9Var);
    }

    @Override // un9
    public final int b() {
        ge7 ge7Var = this.c;
        int K = ge7Var.K();
        ge7Var.Q0 = K;
        return K + 1;
    }

    @Override // un9
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        if (i > 0) {
            this.c.t(qo9Var, i - 1);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        if (i != -983904) {
            return this.c.x(viewGroup, i);
        }
        wb wbVar = new wb((byte) 23, viewGroup.getContext(), this);
        this.e = wbVar;
        return new zm9(wbVar);
    }
}
