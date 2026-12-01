// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lf2 implements kvb {
    public final /* synthetic */ rf2 a;

    public lf2(rf2 rf2Var) {
        this.a = rf2Var;
    }

    @Override // kvb
    public final boolean A() {
        return true;
    }

    @Override // kvb
    public final void K(boolean z) {
        rf2 rf2Var = this.a;
        ov1 ov1Var = rf2Var.q1;
        rf2Var.C1 = !rf2Var.C1;
        if (rf2Var.B1 != null) {
            rf2Var.E1 = true;
            ov1Var.w7 = true;
            TLRPC.WallPaper wallPaper = rf2Var.E0() ? null : rf2Var.n1.g;
            n04 n04Var = rf2Var.B1.a;
            boolean z2 = n04Var.a;
            mv1 mv1Var = rf2Var.n1;
            if (z2) {
                mv1Var.q(null, wallPaper, z, Boolean.valueOf(rf2Var.C1), false);
            } else {
                mv1Var.q(n04Var, wallPaper, z, Boolean.valueOf(rf2Var.C1), false);
            }
            ov1Var.w7 = false;
        }
    }

    @Override // kvb
    public final boolean b() {
        return this.a.C1;
    }
}
