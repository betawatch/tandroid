// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ck5 implements r4a {
    public final /* synthetic */ dk5 a;

    public ck5(dk5 dk5Var) {
        this.a = dk5Var;
    }

    @Override // r4a
    public final wo6 S0() {
        return this.a.x.U1;
    }

    @Override // r4a
    public final boolean T1(int i) {
        return true;
    }

    @Override // r4a
    public final void s(int i) {
        dk5 dk5Var = this.a;
        ek5 ek5Var = dk5Var.x;
        if (i < 0 || i != dk5Var.n || dk5Var.h) {
            return;
        }
        int i2 = dk5Var.f - 1;
        boolean z = ek5Var.p1.getVisibility() == 0;
        dk5Var.f();
        if (dk5Var.f > i2) {
            ek5Var.E0(i2);
        }
        if (dk5Var.d.e() || !ek5Var.j1.Y0()) {
            return;
        }
        ek5Var.p1.e(false, z);
    }

    @Override // r4a
    public final wo6 u1() {
        return null;
    }

    @Override // r4a
    public final void l2(ArrayList arrayList) {
    }
}
