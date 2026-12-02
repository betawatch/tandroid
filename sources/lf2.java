// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class lf2 implements mvb {
    public final /* synthetic */ rf2 a;

    public lf2(rf2 rf2Var) {
        this.a = rf2Var;
    }

    @Override // mvb
    public final boolean A() {
        return true;
    }

    @Override // mvb
    public final void K(boolean z) {
        rf2 rf2Var = this.a;
        ov1 ov1Var = rf2Var.q1;
        rf2Var.C1 = !rf2Var.C1;
        if (rf2Var.B1 != null) {
            rf2Var.E1 = true;
            ov1Var.w7 = true;
            TLRPC.WallPaper wallPaper = rf2Var.E0() ? null : rf2Var.n1.g;
            m04 m04Var = rf2Var.B1.a;
            boolean z2 = m04Var.a;
            mv1 mv1Var = rf2Var.n1;
            if (z2) {
                mv1Var.q(null, wallPaper, z, Boolean.valueOf(rf2Var.C1), false);
            } else {
                mv1Var.q(m04Var, wallPaper, z, Boolean.valueOf(rf2Var.C1), false);
            }
            ov1Var.w7 = false;
        }
    }

    @Override // mvb
    public final boolean b() {
        return this.a.C1;
    }
}
