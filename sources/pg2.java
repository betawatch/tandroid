// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pg2 implements s0c {
    public final /* synthetic */ vg2 a;

    public pg2(vg2 vg2Var) {
        this.a = vg2Var;
    }

    @Override // s0c
    public final void N(boolean z) {
        vg2 vg2Var = this.a;
        gw1 gw1Var = vg2Var.q1;
        vg2Var.C1 = !vg2Var.C1;
        if (vg2Var.B1 != null) {
            vg2Var.E1 = true;
            gw1Var.w7 = true;
            TLRPC.WallPaper wallPaper = vg2Var.E0() ? null : vg2Var.n1.g;
            f24 f24Var = vg2Var.B1.a;
            boolean z2 = f24Var.a;
            ew1 ew1Var = vg2Var.n1;
            if (z2) {
                ew1Var.r(null, wallPaper, z, Boolean.valueOf(vg2Var.C1), false);
            } else {
                ew1Var.r(f24Var, wallPaper, z, Boolean.valueOf(vg2Var.C1), false);
            }
            gw1Var.w7 = false;
        }
    }

    @Override // s0c
    public final boolean a() {
        return this.a.C1;
    }

    @Override // s0c
    public final boolean p() {
        return true;
    }
}
