// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class f38 extends cg9 {
    public w77 c;
    public Integer d;
    public wb e;
    public boolean f;
    public int h;

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.b() == 0) {
            return false;
        }
        return this.c.D(eh9Var);
    }

    @Override // ig9
    public final int b() {
        w77 w77Var = this.c;
        int K = w77Var.K();
        w77Var.N0 = K;
        return K + 1;
    }

    @Override // ig9
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        if (i > 0) {
            this.c.t(eh9Var, i - 1);
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        if (i != -983904) {
            return this.c.x(viewGroup, i);
        }
        wb wbVar = new wb((byte) 23, viewGroup.getContext(), this);
        this.e = wbVar;
        return new nf9(wbVar);
    }
}
