// default package

import java.io.Serializable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mj1 implements nna, fe, pfc {
    public final /* synthetic */ jk1 a;

    public /* synthetic */ mj1(jk1 jk1Var) {
        this.a = jk1Var;
    }

    @Override // nna
    public final int b() {
        return this.a.R0;
    }

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        jk1 jk1Var = this.a;
        nj1 nj1Var = jk1Var.s1;
        int i = jk1Var.o0;
        long j = jk1Var.p0;
        int i2 = ((ebc) obj).d;
        if (i2 != 1) {
            if (i2 == 4) {
                jk1Var.m0.presentFragment(new nh1(j));
            }
        } else {
            if (jk1Var.r0 >= ye7.t1(i).m4.b2.f()) {
                jk1Var.j1 = !jk1Var.j1;
                hm.r(nj1Var);
                hm.d3(nj1Var, 1000L);
                jk1Var.X0.g3.O(true);
                return;
            }
            if (jk1Var.q0 != null) {
                j66 j66Var = new j66(30, jk1Var.o0, jk1Var.n0, jk1Var.getContext(), jk1Var.m0);
                j66Var.t1(j);
                j66Var.r1(jk1Var.q0, true);
                ye7.t1(i).H0().b(j, jk1Var.q0, new y0(jk1Var, j66Var, (byte) 17));
            }
        }
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        this.a.m0.presentFragment(new rac(6, null));
    }
}
