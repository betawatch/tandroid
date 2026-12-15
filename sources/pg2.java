// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pg2 implements h0c {
    public final /* synthetic */ vg2 a;

    public pg2(vg2 vg2Var) {
        this.a = vg2Var;
    }

    @Override // h0c
    public final void N(boolean z) {
        vg2 vg2Var = this.a;
        gw1 gw1Var = vg2Var.q1;
        vg2Var.C1 = !vg2Var.C1;
        if (vg2Var.B1 != null) {
            vg2Var.E1 = true;
            gw1Var.w7 = true;
            TLRPC.WallPaper wallPaper = vg2Var.E0() ? null : vg2Var.n1.g;
            c24 c24Var = vg2Var.B1.a;
            boolean z2 = c24Var.a;
            ew1 ew1Var = vg2Var.n1;
            if (z2) {
                ew1Var.r(null, wallPaper, z, Boolean.valueOf(vg2Var.C1), false);
            } else {
                ew1Var.r(c24Var, wallPaper, z, Boolean.valueOf(vg2Var.C1), false);
            }
            gw1Var.w7 = false;
        }
    }

    @Override // h0c
    public final boolean a() {
        return this.a.C1;
    }

    @Override // h0c
    public final boolean p() {
        return true;
    }
}
