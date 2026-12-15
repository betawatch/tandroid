// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class g38 extends dg9 {
    public x77 c;
    public Integer d;
    public wb e;
    public boolean f;
    public int h;

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.b() == 0) {
            return false;
        }
        return this.c.D(fh9Var);
    }

    @Override // jg9
    public final int b() {
        x77 x77Var = this.c;
        int K = x77Var.K();
        x77Var.N0 = K;
        return K + 1;
    }

    @Override // jg9
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        if (i > 0) {
            this.c.t(fh9Var, i - 1);
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        if (i != -983904) {
            return this.c.x(viewGroup, i);
        }
        wb wbVar = new wb((byte) 23, viewGroup.getContext(), this);
        this.e = wbVar;
        return new of9(wbVar);
    }
}
