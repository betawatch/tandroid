// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class cz7 extends tb9 {
    public v47 c;
    public Integer d;
    public sb e;
    public boolean f;
    public int h;

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        if (zc9Var.b() == 0) {
            return false;
        }
        return this.c.D(zc9Var);
    }

    @Override // cc9
    public final int b() {
        v47 v47Var = this.c;
        int K = v47Var.K();
        v47Var.N0 = K;
        return K + 1;
    }

    @Override // cc9
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        if (i > 0) {
            this.c.t(zc9Var, i - 1);
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        if (i != -983904) {
            return this.c.x(viewGroup, i);
        }
        sb sbVar = new sb((byte) 23, viewGroup.getContext(), this);
        this.e = sbVar;
        return new eb9(sbVar);
    }
}
