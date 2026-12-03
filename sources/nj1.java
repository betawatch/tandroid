// default package

import java.io.Serializable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nj1 implements jqa, md, oic {
    public final /* synthetic */ jk1 a;

    public /* synthetic */ nj1(jk1 jk1Var) {
        this.a = jk1Var;
    }

    @Override // jqa
    public final int c() {
        return this.a.R0;
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        jk1 jk1Var = this.a;
        oj1 oj1Var = jk1Var.s1;
        int i = jk1Var.o0;
        long j = jk1Var.p0;
        int i2 = ((cec) obj).d;
        if (i2 != 1) {
            if (i2 == 4) {
                jk1Var.m0.presentFragment(new oh1(j));
            }
        } else {
            if (jk1Var.r0 >= zg7.s1(i).l4.c2.f()) {
                jk1Var.j1 = !jk1Var.j1;
                ol.r(oj1Var);
                ol.e3(oj1Var, 1000L);
                jk1Var.X0.g3.O(true);
                return;
            }
            if (jk1Var.q0 != null) {
                j86 j86Var = new j86(30, jk1Var.o0, jk1Var.n0, jk1Var.getContext(), jk1Var.m0);
                j86Var.n1(j);
                j86Var.l1(jk1Var.q0, true);
                zg7.s1(i).G0().b(j, jk1Var.q0, new y0(jk1Var, j86Var, (byte) 16));
            }
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        this.a.m0.presentFragment(new pdc(6, null));
    }
}
