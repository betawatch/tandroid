// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gg2 implements ryb {
    public final /* synthetic */ mg2 a;

    public gg2(mg2 mg2Var) {
        this.a = mg2Var;
    }

    @Override // ryb
    public final boolean b() {
        return this.a.C1;
    }

    @Override // ryb
    public final boolean t() {
        return true;
    }

    @Override // ryb
    public final void y(boolean z) {
        mg2 mg2Var = this.a;
        hw1 hw1Var = mg2Var.q1;
        mg2Var.C1 = !mg2Var.C1;
        if (mg2Var.B1 != null) {
            mg2Var.E1 = true;
            hw1Var.w7 = true;
            TLRPC.WallPaper wallPaper = mg2Var.E0() ? null : mg2Var.n1.g;
            p14 p14Var = mg2Var.B1.a;
            boolean z2 = p14Var.a;
            fw1 fw1Var = mg2Var.n1;
            if (z2) {
                fw1Var.r(null, wallPaper, z, Boolean.valueOf(mg2Var.C1), false);
            } else {
                fw1Var.r(p14Var, wallPaper, z, Boolean.valueOf(mg2Var.C1), false);
            }
            hw1Var.w7 = false;
        }
    }
}
