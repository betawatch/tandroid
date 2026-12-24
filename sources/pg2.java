// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class pg2 implements c3c {
    public final /* synthetic */ vg2 a;

    public pg2(vg2 vg2Var) {
        this.a = vg2Var;
    }

    @Override // c3c
    public final boolean a() {
        return this.a.C1;
    }

    @Override // c3c
    public final boolean i() {
        return true;
    }

    @Override // c3c
    public final void n(boolean z) {
        vg2 vg2Var = this.a;
        zv1 zv1Var = vg2Var.q1;
        vg2Var.C1 = !vg2Var.C1;
        if (vg2Var.B1 != null) {
            vg2Var.E1 = true;
            zv1Var.x7 = true;
            TLRPC.WallPaper wallPaper = vg2Var.F0() ? null : vg2Var.n1.g;
            e24 e24Var = vg2Var.B1.a;
            boolean z2 = e24Var.a;
            xv1 xv1Var = vg2Var.n1;
            if (z2) {
                xv1Var.q(null, wallPaper, z, Boolean.valueOf(vg2Var.C1), false);
            } else {
                xv1Var.q(e24Var, wallPaper, z, Boolean.valueOf(vg2Var.C1), false);
            }
            zv1Var.x7 = false;
        }
    }
}
