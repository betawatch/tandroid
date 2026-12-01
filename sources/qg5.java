// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qg5 implements k0a {
    public final /* synthetic */ rg5 a;

    public qg5(rg5 rg5Var) {
        this.a = rg5Var;
    }

    @Override // k0a
    public final boolean F1(int i) {
        return true;
    }

    @Override // k0a
    public final gl6 G0() {
        return this.a.x.U1;
    }

    @Override // k0a
    public final gl6 e1() {
        return null;
    }

    @Override // k0a
    public final void o(int i) {
        rg5 rg5Var = this.a;
        sg5 sg5Var = rg5Var.x;
        if (i < 0 || i != rg5Var.n || rg5Var.h) {
            return;
        }
        int i2 = rg5Var.f - 1;
        boolean z = sg5Var.p1.getVisibility() == 0;
        rg5Var.f();
        if (rg5Var.f > i2) {
            sg5Var.E0(i2);
        }
        if (rg5Var.d.e() || !sg5Var.j1.W0()) {
            return;
        }
        sg5Var.p1.e(false, z);
    }

    @Override // k0a
    public final void a2(ArrayList arrayList) {
    }
}
