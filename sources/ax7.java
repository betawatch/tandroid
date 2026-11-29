// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ax7 extends t99 {
    public p37 c;
    public Integer d;
    public tb e;
    public boolean f;
    public int h;

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.b() == 0) {
            return false;
        }
        return this.c.D(xa9Var);
    }

    @Override // aa9
    public final int b() {
        p37 p37Var = this.c;
        int K = p37Var.K();
        p37Var.N0 = K;
        return K + 1;
    }

    @Override // aa9
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        if (i > 0) {
            this.c.t(xa9Var, i - 1);
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        if (i != -983904) {
            return this.c.x(viewGroup, i);
        }
        tb tbVar = new tb((byte) 22, viewGroup.getContext(), this);
        this.e = tbVar;
        return new e99(tbVar);
    }
}
