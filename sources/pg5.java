// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class pg5 implements l0a {
    public final /* synthetic */ qg5 a;

    public pg5(qg5 qg5Var) {
        this.a = qg5Var;
    }

    @Override // l0a
    public final boolean F1(int i) {
        return true;
    }

    @Override // l0a
    public final fl6 G0() {
        return this.a.x.U1;
    }

    @Override // l0a
    public final fl6 e1() {
        return null;
    }

    @Override // l0a
    public final void o(int i) {
        qg5 qg5Var = this.a;
        rg5 rg5Var = qg5Var.x;
        if (i < 0 || i != qg5Var.n || qg5Var.h) {
            return;
        }
        int i2 = qg5Var.f - 1;
        boolean z = rg5Var.p1.getVisibility() == 0;
        qg5Var.f();
        if (qg5Var.f > i2) {
            rg5Var.E0(i2);
        }
        if (qg5Var.d.e() || !rg5Var.j1.W0()) {
            return;
        }
        rg5Var.p1.e(false, z);
    }

    @Override // l0a
    public final void a2(ArrayList arrayList) {
    }
}
