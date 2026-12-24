// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class nk5 implements l6a {
    public final /* synthetic */ ok5 a;

    public nk5(ok5 ok5Var) {
        this.a = ok5Var;
    }

    @Override // l6a
    public final boolean M1(int i) {
        return true;
    }

    @Override // l6a
    public final kp6 N0() {
        return this.a.x.U1;
    }

    @Override // l6a
    public final kp6 m1() {
        return null;
    }

    @Override // l6a
    public final void q(int i) {
        ok5 ok5Var = this.a;
        pk5 pk5Var = ok5Var.x;
        if (i < 0 || i != ok5Var.n || ok5Var.h) {
            return;
        }
        int i2 = ok5Var.f - 1;
        boolean z = pk5Var.p1.getVisibility() == 0;
        ok5Var.f();
        if (ok5Var.f > i2) {
            pk5Var.F0(i2);
        }
        if (ok5Var.d.e() || !pk5Var.j1.Z0()) {
            return;
        }
        pk5Var.p1.e(false, z);
    }

    @Override // l6a
    public final void k2(ArrayList arrayList) {
    }
}
