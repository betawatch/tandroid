// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class j38 extends fg9 {
    public z77 c;
    public Integer d;
    public wb e;
    public boolean f;
    public int h;

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        if (hh9Var.b() == 0) {
            return false;
        }
        return this.c.D(hh9Var);
    }

    @Override // lg9
    public final int b() {
        z77 z77Var = this.c;
        int K = z77Var.K();
        z77Var.N0 = K;
        return K + 1;
    }

    @Override // lg9
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        if (i > 0) {
            this.c.t(hh9Var, i - 1);
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        if (i != -983904) {
            return this.c.x(viewGroup, i);
        }
        wb wbVar = new wb((byte) 23, viewGroup.getContext(), this);
        this.e = wbVar;
        return new qf9(wbVar);
    }
}
