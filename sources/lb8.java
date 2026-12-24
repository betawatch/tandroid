// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lb8 extends to9 {
    public cf7 c;
    public Integer d;
    public wb e;
    public boolean f;
    public int h;

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.b() == 0) {
            return false;
        }
        return this.c.D(vp9Var);
    }

    @Override // zo9
    public final int b() {
        cf7 cf7Var = this.c;
        int K = cf7Var.K();
        cf7Var.Q0 = K;
        return K + 1;
    }

    @Override // zo9
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        if (i > 0) {
            this.c.t(vp9Var, i - 1);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        if (i != -983904) {
            return this.c.x(viewGroup, i);
        }
        wb wbVar = new wb((byte) 23, viewGroup.getContext(), this);
        this.e = wbVar;
        return new eo9(wbVar);
    }
}
