// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hb8 extends no9 {
    public ue7 c;
    public Integer d;
    public wb e;
    public boolean f;
    public int h;

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.b() == 0) {
            return false;
        }
        return this.c.D(pp9Var);
    }

    @Override // to9
    public final int b() {
        ue7 ue7Var = this.c;
        int K = ue7Var.K();
        ue7Var.Q0 = K;
        return K + 1;
    }

    @Override // to9
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        if (i > 0) {
            this.c.t(pp9Var, i - 1);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        if (i != -983904) {
            return this.c.x(viewGroup, i);
        }
        wb wbVar = new wb((byte) 23, viewGroup.getContext(), this);
        this.e = wbVar;
        return new yn9(wbVar);
    }
}
