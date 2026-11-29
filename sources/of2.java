// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class of2 implements ktb {
    public final /* synthetic */ uf2 a;

    public of2(uf2 uf2Var) {
        this.a = uf2Var;
    }

    @Override // ktb
    public final boolean a() {
        return this.a.G1;
    }

    @Override // ktb
    public final boolean s() {
        return true;
    }

    @Override // ktb
    public final void w(boolean z) {
        uf2 uf2Var = this.a;
        zv1 zv1Var = uf2Var.u1;
        uf2Var.G1 = !uf2Var.G1;
        if (uf2Var.F1 != null) {
            uf2Var.I1 = true;
            zv1Var.w7 = true;
            TLRPC.WallPaper wallPaper = uf2Var.K0() ? null : uf2Var.r1.g;
            j04 j04Var = uf2Var.F1.a;
            boolean z2 = j04Var.a;
            xv1 xv1Var = uf2Var.r1;
            if (z2) {
                xv1Var.q(null, wallPaper, z, Boolean.valueOf(uf2Var.G1), false);
            } else {
                xv1Var.q(j04Var, wallPaper, z, Boolean.valueOf(uf2Var.G1), false);
            }
            zv1Var.w7 = false;
        }
    }
}
