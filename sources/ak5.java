// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ak5 implements p4a {
    public final /* synthetic */ bk5 a;

    public ak5(bk5 bk5Var) {
        this.a = bk5Var;
    }

    @Override // p4a
    public final uo6 S0() {
        return this.a.x.U1;
    }

    @Override // p4a
    public final boolean T1(int i) {
        return true;
    }

    @Override // p4a
    public final void s(int i) {
        bk5 bk5Var = this.a;
        ck5 ck5Var = bk5Var.x;
        if (i < 0 || i != bk5Var.n || bk5Var.h) {
            return;
        }
        int i2 = bk5Var.f - 1;
        boolean z = ck5Var.p1.getVisibility() == 0;
        bk5Var.f();
        if (bk5Var.f > i2) {
            ck5Var.E0(i2);
        }
        if (bk5Var.d.e() || !ck5Var.j1.Y0()) {
            return;
        }
        ck5Var.p1.e(false, z);
    }

    @Override // p4a
    public final uo6 u1() {
        return null;
    }

    @Override // p4a
    public final void l2(ArrayList arrayList) {
    }
}
