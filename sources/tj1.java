// default package

import java.io.Serializable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class tj1 implements csa, td, kkc {
    public final /* synthetic */ pk1 a;

    public /* synthetic */ tj1(pk1 pk1Var) {
        this.a = pk1Var;
    }

    @Override // csa
    public final int d() {
        return this.a.R0;
    }

    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        pk1 pk1Var = this.a;
        uj1 uj1Var = pk1Var.s1;
        int i = pk1Var.o0;
        long j = pk1Var.p0;
        int i2 = ((yfc) obj).d;
        if (i2 != 1) {
            if (i2 == 4) {
                pk1Var.m0.presentFragment(new uh1(j));
            }
        } else {
            if (pk1Var.r0 >= qh7.s1(i).n4.e2.f()) {
                pk1Var.j1 = !pk1Var.j1;
                ul.r(uj1Var);
                ul.f3(uj1Var, 1000L);
                pk1Var.X0.h3.O(true);
                return;
            }
            if (pk1Var.q0 != null) {
                z86 z86Var = new z86(30, pk1Var.o0, pk1Var.n0, pk1Var.getContext(), pk1Var.m0);
                z86Var.n1(j);
                z86Var.l1(pk1Var.q0, true);
                qh7.s1(i).G0().b(j, pk1Var.q0, new y0(pk1Var, z86Var, (byte) 16));
            }
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        this.a.m0.presentFragment(new lfc(6, null));
    }
}
