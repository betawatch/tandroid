// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class li2 implements ssd {
    public final /* synthetic */ si2 a;

    public li2(si2 si2Var) {
        this.a = si2Var;
    }

    @Override // ssd
    public final void M0(boolean z) {
        si2 si2Var = this.a;
        qx1 qx1Var = si2Var.t1;
        si2Var.F1 = !si2Var.F1;
        if (si2Var.E1 != null) {
            si2Var.H1 = true;
            qx1Var.B7 = true;
            TLRPC.WallPaper wallPaper = si2Var.F0() ? null : si2Var.q1.g;
            a64 a64Var = si2Var.E1.a;
            boolean z2 = a64Var.a;
            ox1 ox1Var = si2Var.q1;
            if (z2) {
                ox1Var.s(null, wallPaper, z, Boolean.valueOf(si2Var.F1), false);
            } else {
                ox1Var.s(a64Var, wallPaper, z, Boolean.valueOf(si2Var.F1), false);
            }
            qx1Var.B7 = false;
        }
    }

    @Override // ssd
    public final boolean a() {
        return this.a.F1;
    }

    @Override // ssd
    public final boolean c0() {
        return true;
    }
}
