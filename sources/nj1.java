// default package

import java.io.Serializable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nj1 implements pra, nd, dkc {
    public final /* synthetic */ jk1 a;

    public /* synthetic */ nj1(jk1 jk1Var) {
        this.a = jk1Var;
    }

    @Override // pra
    public final int c() {
        return this.a.R0;
    }

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        jk1 jk1Var = this.a;
        oj1 oj1Var = jk1Var.s1;
        int i = jk1Var.o0;
        long j = jk1Var.p0;
        int i2 = ((rfc) obj).d;
        if (i2 != 1) {
            if (i2 == 4) {
                jk1Var.m0.presentFragment(new oh1(j));
            }
        } else {
            if (jk1Var.r0 >= kh7.s1(i).n4.e2.f()) {
                jk1Var.j1 = !jk1Var.j1;
                pl.r(oj1Var);
                pl.f3(oj1Var, 1000L);
                jk1Var.X0.g3.O(true);
                return;
            }
            if (jk1Var.q0 != null) {
                u86 u86Var = new u86(30, jk1Var.o0, jk1Var.n0, jk1Var.getContext(), jk1Var.m0);
                u86Var.n1(j);
                u86Var.l1(jk1Var.q0, true);
                kh7.s1(i).G0().b(j, jk1Var.q0, new y0(jk1Var, u86Var, (byte) 16));
            }
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        this.a.m0.presentFragment(new efc(6, null));
    }
}
