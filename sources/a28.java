// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class a28 extends xe9 {
    public y67 c;
    public Integer d;
    public vb e;
    public boolean f;
    public int h;

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.b() == 0) {
            return false;
        }
        return this.c.D(zf9Var);
    }

    @Override // df9
    public final int b() {
        y67 y67Var = this.c;
        int K = y67Var.K();
        y67Var.N0 = K;
        return K + 1;
    }

    @Override // df9
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        if (i > 0) {
            this.c.t(zf9Var, i - 1);
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        if (i != -983904) {
            return this.c.x(viewGroup, i);
        }
        vb vbVar = new vb((byte) 23, viewGroup.getContext(), this);
        this.e = vbVar;
        return new ie9(vbVar);
    }
}
