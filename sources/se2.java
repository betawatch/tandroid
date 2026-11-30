// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class se2 implements fub {
    public final /* synthetic */ ye2 a;

    public se2(ye2 ye2Var) {
        this.a = ye2Var;
    }

    @Override // fub
    public final boolean a() {
        return this.a.G1;
    }

    @Override // fub
    public final boolean s() {
        return true;
    }

    @Override // fub
    public final void w(boolean z) {
        ye2 ye2Var = this.a;
        cv1 cv1Var = ye2Var.u1;
        ye2Var.G1 = !ye2Var.G1;
        if (ye2Var.F1 != null) {
            ye2Var.I1 = true;
            cv1Var.w7 = true;
            TLRPC.WallPaper wallPaper = ye2Var.K0() ? null : ye2Var.r1.g;
            qz3 qz3Var = ye2Var.F1.a;
            boolean z2 = qz3Var.a;
            av1 av1Var = ye2Var.r1;
            if (z2) {
                av1Var.q(null, wallPaper, z, Boolean.valueOf(ye2Var.G1), false);
            } else {
                av1Var.q(qz3Var, wallPaper, z, Boolean.valueOf(ye2Var.G1), false);
            }
            cv1Var.w7 = false;
        }
    }
}
