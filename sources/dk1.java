// default package

import java.io.Serializable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class dk1 implements bua, re, sbf {
    public final /* synthetic */ zk1 a;

    public /* synthetic */ dk1(zk1 zk1Var) {
        this.a = zk1Var;
    }

    @Override // bua
    public final int b() {
        return this.a.U0;
    }

    @Override // sbf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zk1 zk1Var = this.a;
        ek1 ek1Var = zk1Var.v1;
        int i = zk1Var.r0;
        long j = zk1Var.s0;
        int i2 = ((v6f) obj).d;
        if (i2 != 1) {
            if (i2 == 4) {
                zk1Var.p0.presentFragment(new bi1(j));
            }
        } else {
            if (zk1Var.u0 >= mk7.w1(i).r4.l2.f()) {
                zk1Var.m1 = !zk1Var.m1;
                nm.r(ek1Var);
                nm.i3(ek1Var, 1000L);
                zk1Var.a1.j3.O(true);
                return;
            }
            if (zk1Var.t0 != null) {
                kb6 kb6Var = new kb6(30, zk1Var.r0, zk1Var.q0, zk1Var.getContext(), zk1Var.p0);
                kb6Var.o1(j);
                kb6Var.m1(zk1Var.t0, true);
                mk7.w1(i).I0().b(j, zk1Var.t0, new x0(zk1Var, kb6Var, (byte) 18));
            }
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        this.a.p0.presentFragment(new i6f(6, null));
    }
}
