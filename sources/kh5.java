// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class kh5 implements b1a {
    public final /* synthetic */ lh5 a;

    public kh5(lh5 lh5Var) {
        this.a = lh5Var;
    }

    @Override // b1a
    public final boolean C1(int i) {
        return true;
    }

    @Override // b1a
    public final am6 D0() {
        return this.a.x.U1;
    }

    @Override // b1a
    public final am6 a1() {
        return null;
    }

    @Override // b1a
    public final void o(int i) {
        lh5 lh5Var = this.a;
        mh5 mh5Var = lh5Var.x;
        if (i < 0 || i != lh5Var.n || lh5Var.h) {
            return;
        }
        int i2 = lh5Var.f - 1;
        boolean z = mh5Var.p1.getVisibility() == 0;
        lh5Var.f();
        if (lh5Var.f > i2) {
            mh5Var.E0(i2);
        }
        if (lh5Var.d.e() || !mh5Var.j1.W0()) {
            return;
        }
        mh5Var.p1.e(false, z);
    }

    @Override // b1a
    public final void X1(ArrayList arrayList) {
    }
}
