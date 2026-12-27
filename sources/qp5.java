// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qp5 implements oca {
    public final /* synthetic */ rp5 a;

    public qp5(rp5 rp5Var) {
        this.a = rp5Var;
    }

    @Override // oca
    public final dv6 F() {
        return this.a.x.X1;
    }

    @Override // oca
    public final dv6 H() {
        return null;
    }

    @Override // oca
    public final boolean J(int i) {
        return true;
    }

    @Override // oca
    public final void k(int i) {
        rp5 rp5Var = this.a;
        sp5 sp5Var = rp5Var.x;
        if (i < 0 || i != rp5Var.n || rp5Var.h) {
            return;
        }
        int i2 = rp5Var.f - 1;
        boolean z = sp5Var.s1.getVisibility() == 0;
        rp5Var.f();
        if (rp5Var.f > i2) {
            sp5Var.F0(i2);
        }
        if (rp5Var.d.e() || !sp5Var.m1.Z0()) {
            return;
        }
        sp5Var.s1.e(false, z);
    }

    @Override // oca
    public final void L(ArrayList arrayList) {
    }
}
