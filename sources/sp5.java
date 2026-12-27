// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sp5 implements nda {
    public final /* synthetic */ tp5 a;

    public sp5(tp5 tp5Var) {
        this.a = tp5Var;
    }

    @Override // nda
    public final fv6 F() {
        return this.a.x.X1;
    }

    @Override // nda
    public final fv6 H() {
        return null;
    }

    @Override // nda
    public final boolean J(int i) {
        return true;
    }

    @Override // nda
    public final void k(int i) {
        tp5 tp5Var = this.a;
        up5 up5Var = tp5Var.x;
        if (i < 0 || i != tp5Var.n || tp5Var.h) {
            return;
        }
        int i2 = tp5Var.f - 1;
        boolean z = up5Var.s1.getVisibility() == 0;
        tp5Var.f();
        if (tp5Var.f > i2) {
            up5Var.F0(i2);
        }
        if (tp5Var.d.e() || !up5Var.m1.Z0()) {
            return;
        }
        up5Var.s1.e(false, z);
    }

    @Override // nda
    public final void L(ArrayList arrayList) {
    }
}
