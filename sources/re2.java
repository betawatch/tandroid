// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class re2 implements xsb {
    public final /* synthetic */ xe2 a;

    public re2(xe2 xe2Var) {
        this.a = xe2Var;
    }

    @Override // xsb
    public final boolean a() {
        return this.a.G1;
    }

    @Override // xsb
    public final boolean s() {
        return true;
    }

    @Override // xsb
    public final void w(boolean z) {
        xe2 xe2Var = this.a;
        cv1 cv1Var = xe2Var.u1;
        xe2Var.G1 = !xe2Var.G1;
        if (xe2Var.F1 != null) {
            xe2Var.I1 = true;
            cv1Var.w7 = true;
            TLRPC.WallPaper wallPaper = xe2Var.K0() ? null : xe2Var.r1.g;
            nz3 nz3Var = xe2Var.F1.a;
            boolean z2 = nz3Var.a;
            av1 av1Var = xe2Var.r1;
            if (z2) {
                av1Var.q(null, wallPaper, z, Boolean.valueOf(xe2Var.G1), false);
            } else {
                av1Var.q(nz3Var, wallPaper, z, Boolean.valueOf(xe2Var.G1), false);
            }
            cv1Var.w7 = false;
        }
    }
}
