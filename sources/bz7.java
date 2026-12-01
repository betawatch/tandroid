// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bz7 extends sb9 {
    public w47 c;
    public Integer d;
    public sb e;
    public boolean f;
    public int h;

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.b() == 0) {
            return false;
        }
        return this.c.D(yc9Var);
    }

    @Override // bc9
    public final int b() {
        w47 w47Var = this.c;
        int K = w47Var.K();
        w47Var.N0 = K;
        return K + 1;
    }

    @Override // bc9
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        if (i > 0) {
            this.c.t(yc9Var, i - 1);
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        if (i != -983904) {
            return this.c.x(viewGroup, i);
        }
        sb sbVar = new sb((byte) 23, viewGroup.getContext(), this);
        this.e = sbVar;
        return new db9(sbVar);
    }
}
