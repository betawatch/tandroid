// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class th5 implements i2a {
    public final /* synthetic */ uh5 a;

    public th5(uh5 uh5Var) {
        this.a = uh5Var;
    }

    @Override // i2a
    public final boolean D1(int i) {
        return true;
    }

    @Override // i2a
    public final lm6 E0() {
        return this.a.x.U1;
    }

    @Override // i2a
    public final lm6 c1() {
        return null;
    }

    @Override // i2a
    public final void o(int i) {
        uh5 uh5Var = this.a;
        vh5 vh5Var = uh5Var.x;
        if (i < 0 || i != uh5Var.n || uh5Var.h) {
            return;
        }
        int i2 = uh5Var.f - 1;
        boolean z = vh5Var.p1.getVisibility() == 0;
        uh5Var.f();
        if (uh5Var.f > i2) {
            vh5Var.E0(i2);
        }
        if (uh5Var.d.e() || !vh5Var.j1.W0()) {
            return;
        }
        vh5Var.p1.e(false, z);
    }

    @Override // i2a
    public final void Y1(ArrayList arrayList) {
    }
}
