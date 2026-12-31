// default package

import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class uj1 implements te, wjf, jna {
    public final /* synthetic */ gk1 a;

    public /* synthetic */ uj1(gk1 gk1Var) {
        this.a = gk1Var;
    }

    @Override // jna
    public final int b() {
        return this.a.U0;
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        gk1 gk1Var = this.a;
        mj1 mj1Var = gk1Var.v1;
        int i = gk1Var.r0;
        long j = gk1Var.s0;
        int i2 = ((aff) obj).d;
        if (i2 != 1) {
            if (i2 == 4) {
                gk1Var.p0.presentFragment(new mh1(j));
            }
        } else {
            if (gk1Var.u0 >= gg7.w1(i).r4.l2.f()) {
                gk1Var.m1 = !gk1Var.m1;
                pm.r(mj1Var);
                pm.i3(mj1Var, 1000L);
                gk1Var.a1.j3.O(true);
                return;
            }
            if (gk1Var.t0 != null) {
                z76 z76Var = new z76(30, gk1Var.r0, gk1Var.q0, gk1Var.getContext(), gk1Var.p0);
                z76Var.o1(j);
                z76Var.m1(gk1Var.t0, true);
                gg7.w1(i).I0().G(j, gk1Var.t0, new x0(gk1Var, z76Var, (byte) 18));
            }
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        this.a.p0.presentFragment(new nef(6, null));
    }
}
