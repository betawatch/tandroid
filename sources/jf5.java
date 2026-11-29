// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jf5 implements jy9 {
    public final /* synthetic */ kf5 a;

    public jf5(kf5 kf5Var) {
        this.a = kf5Var;
    }

    @Override // jy9
    public final boolean C1(int i) {
        return true;
    }

    @Override // jy9
    public final zj6 D0() {
        return this.a.x.Y1;
    }

    @Override // jy9
    public final zj6 a1() {
        return null;
    }

    @Override // jy9
    public final void p(int i) {
        kf5 kf5Var = this.a;
        lf5 lf5Var = kf5Var.x;
        if (i < 0 || i != kf5Var.n || kf5Var.h) {
            return;
        }
        int i2 = kf5Var.f - 1;
        boolean z = lf5Var.t1.getVisibility() == 0;
        kf5Var.f();
        if (kf5Var.f > i2) {
            lf5Var.K0(i2);
        }
        if (kf5Var.d.e() || !lf5Var.n1.U0()) {
            return;
        }
        lf5Var.t1.e(false, z);
    }

    @Override // jy9
    public final void X1(ArrayList arrayList) {
    }
}
