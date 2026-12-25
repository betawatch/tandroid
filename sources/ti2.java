// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ti2 implements q9c {
    public final /* synthetic */ aj2 a;

    public ti2(aj2 aj2Var) {
        this.a = aj2Var;
    }

    @Override // q9c
    public final boolean a() {
        return this.a.F1;
    }

    @Override // q9c
    public final boolean o() {
        return true;
    }

    @Override // q9c
    public final void u(boolean z) {
        aj2 aj2Var = this.a;
        wx1 wx1Var = aj2Var.t1;
        aj2Var.F1 = !aj2Var.F1;
        if (aj2Var.E1 != null) {
            aj2Var.H1 = true;
            wx1Var.A7 = true;
            TLRPC.WallPaper wallPaper = aj2Var.F0() ? null : aj2Var.q1.g;
            f64 f64Var = aj2Var.E1.a;
            boolean z2 = f64Var.a;
            ux1 ux1Var = aj2Var.q1;
            if (z2) {
                ux1Var.s(null, wallPaper, z, Boolean.valueOf(aj2Var.F1), false);
            } else {
                ux1Var.s(f64Var, wallPaper, z, Boolean.valueOf(aj2Var.F1), false);
            }
            wx1Var.A7 = false;
        }
    }
}
