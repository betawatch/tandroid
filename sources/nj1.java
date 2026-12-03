// default package

import java.io.Serializable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nj1 implements iqa, md, nic {
    public final /* synthetic */ jk1 a;

    public /* synthetic */ nj1(jk1 jk1Var) {
        this.a = jk1Var;
    }

    @Override // iqa
    public final int c() {
        return this.a.R0;
    }

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        jk1 jk1Var = this.a;
        oj1 oj1Var = jk1Var.s1;
        int i = jk1Var.o0;
        long j = jk1Var.p0;
        int i2 = ((bec) obj).d;
        if (i2 != 1) {
            if (i2 == 4) {
                jk1Var.m0.presentFragment(new oh1(j));
            }
        } else {
            if (jk1Var.r0 >= yg7.s1(i).l4.d2.f()) {
                jk1Var.j1 = !jk1Var.j1;
                ol.r(oj1Var);
                ol.e3(oj1Var, 1000L);
                jk1Var.X0.g3.O(true);
                return;
            }
            if (jk1Var.q0 != null) {
                i86 i86Var = new i86(30, jk1Var.o0, jk1Var.n0, jk1Var.getContext(), jk1Var.m0);
                i86Var.n1(j);
                i86Var.l1(jk1Var.q0, true);
                yg7.s1(i).G0().b(j, jk1Var.q0, new y0(jk1Var, i86Var, (byte) 16));
            }
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        this.a.m0.presentFragment(new odc(6, null));
    }
}
