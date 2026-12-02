// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class sz7 extends lc9 {
    public p57 c;
    public Integer d;
    public tb e;
    public boolean f;
    public int h;

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.b() == 0) {
            return false;
        }
        return this.c.D(pd9Var);
    }

    @Override // sc9
    public final int b() {
        p57 p57Var = this.c;
        int K = p57Var.K();
        p57Var.N0 = K;
        return K + 1;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        if (i > 0) {
            this.c.t(pd9Var, i - 1);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        if (i != -983904) {
            return this.c.x(viewGroup, i);
        }
        tb tbVar = new tb((byte) 23, viewGroup.getContext(), this);
        this.e = tbVar;
        return new wb9(tbVar);
    }
}
