// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class lh5 implements b1a {
    public final /* synthetic */ mh5 a;

    public lh5(mh5 mh5Var) {
        this.a = mh5Var;
    }

    @Override // b1a
    public final boolean C1(int i) {
        return true;
    }

    @Override // b1a
    public final bm6 D0() {
        return this.a.x.U1;
    }

    @Override // b1a
    public final bm6 a1() {
        return null;
    }

    @Override // b1a
    public final void o(int i) {
        mh5 mh5Var = this.a;
        nh5 nh5Var = mh5Var.x;
        if (i < 0 || i != mh5Var.n || mh5Var.h) {
            return;
        }
        int i2 = mh5Var.f - 1;
        boolean z = nh5Var.p1.getVisibility() == 0;
        mh5Var.f();
        if (mh5Var.f > i2) {
            nh5Var.E0(i2);
        }
        if (mh5Var.d.e() || !nh5Var.j1.W0()) {
            return;
        }
        nh5Var.p1.e(false, z);
    }

    @Override // b1a
    public final void X1(ArrayList arrayList) {
    }
}
