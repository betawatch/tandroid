// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h58 extends bh9 {
    public d97 c;
    public Integer d;
    public ub e;
    public boolean f;
    public int h;

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        if (ci9Var.b() == 0) {
            return false;
        }
        return this.c.D(ci9Var);
    }

    @Override // gh9
    public final int b() {
        d97 d97Var = this.c;
        int K = d97Var.K();
        d97Var.Q0 = K;
        return K + 1;
    }

    @Override // gh9
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        if (i > 0) {
            this.c.t(ci9Var, i - 1);
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        if (i != -983904) {
            return this.c.x(viewGroup, i);
        }
        ub ubVar = new ub((byte) 24, viewGroup.getContext(), this);
        this.e = ubVar;
        return new mg9(ubVar);
    }
}
