// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hg2 implements vyb {
    public final /* synthetic */ ng2 a;

    public hg2(ng2 ng2Var) {
        this.a = ng2Var;
    }

    @Override // vyb
    public final void C(boolean z) {
        ng2 ng2Var = this.a;
        kw1 kw1Var = ng2Var.q1;
        ng2Var.C1 = !ng2Var.C1;
        if (ng2Var.B1 != null) {
            ng2Var.E1 = true;
            kw1Var.w7 = true;
            TLRPC.WallPaper wallPaper = ng2Var.E0() ? null : ng2Var.n1.g;
            r14 r14Var = ng2Var.B1.a;
            boolean z2 = r14Var.a;
            iw1 iw1Var = ng2Var.n1;
            if (z2) {
                iw1Var.r(null, wallPaper, z, Boolean.valueOf(ng2Var.C1), false);
            } else {
                iw1Var.r(r14Var, wallPaper, z, Boolean.valueOf(ng2Var.C1), false);
            }
            kw1Var.w7 = false;
        }
    }

    @Override // vyb
    public final boolean b() {
        return this.a.C1;
    }

    @Override // vyb
    public final boolean s() {
        return true;
    }
}
