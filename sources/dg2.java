// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dg2 implements byb {
    public final /* synthetic */ jg2 a;

    public dg2(jg2 jg2Var) {
        this.a = jg2Var;
    }

    @Override // byb
    public final boolean b() {
        return this.a.C1;
    }

    @Override // byb
    public final boolean h() {
        return true;
    }

    @Override // byb
    public final void j(boolean z) {
        jg2 jg2Var = this.a;
        gw1 gw1Var = jg2Var.q1;
        jg2Var.C1 = !jg2Var.C1;
        if (jg2Var.B1 != null) {
            jg2Var.E1 = true;
            gw1Var.w7 = true;
            TLRPC.WallPaper wallPaper = jg2Var.E0() ? null : jg2Var.n1.g;
            m14 m14Var = jg2Var.B1.a;
            boolean z2 = m14Var.a;
            ew1 ew1Var = jg2Var.n1;
            if (z2) {
                ew1Var.r(null, wallPaper, z, Boolean.valueOf(jg2Var.C1), false);
            } else {
                ew1Var.r(m14Var, wallPaper, z, Boolean.valueOf(jg2Var.C1), false);
            }
            gw1Var.w7 = false;
        }
    }
}
