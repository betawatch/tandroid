// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class b38 extends zf9 {
    public t77 c;
    public Integer d;
    public wb e;
    public boolean f;
    public int h;

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.b() == 0) {
            return false;
        }
        return this.c.D(bh9Var);
    }

    @Override // fg9
    public final int b() {
        t77 t77Var = this.c;
        int K = t77Var.K();
        t77Var.N0 = K;
        return K + 1;
    }

    @Override // fg9
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        if (i > 0) {
            this.c.t(bh9Var, i - 1);
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        if (i != -983904) {
            return this.c.x(viewGroup, i);
        }
        wb wbVar = new wb((byte) 23, viewGroup.getContext(), this);
        this.e = wbVar;
        return new kf9(wbVar);
    }
}
