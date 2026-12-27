// default package

import java.io.Serializable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nl1 implements g3b, ve, ohe {
    public final /* synthetic */ jm1 a;

    public /* synthetic */ nl1(jm1 jm1Var) {
        this.a = jm1Var;
    }

    @Override // g3b
    public final int b() {
        return this.a.U0;
    }

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        jm1 jm1Var = this.a;
        ol1 ol1Var = jm1Var.v1;
        int i = jm1Var.r0;
        long j = jm1Var.s0;
        int i2 = ((lce) obj).d;
        if (i2 != 1) {
            if (i2 == 4) {
                jm1Var.p0.presentFragment(new lj1(j));
            }
        } else {
            if (jm1Var.u0 >= kq7.w1(i).r4.k2.f()) {
                jm1Var.m1 = !jm1Var.m1;
                an.r(ol1Var);
                an.i3(ol1Var, 1000L);
                jm1Var.a1.j3.O(true);
                return;
            }
            if (jm1Var.t0 != null) {
                kh6 kh6Var = new kh6(30, jm1Var.r0, jm1Var.q0, jm1Var.getContext(), jm1Var.p0);
                kh6Var.o1(j);
                kh6Var.m1(jm1Var.t0, true);
                kq7.w1(i).I0().b(j, jm1Var.t0, new x0(jm1Var, kh6Var, (byte) 18));
            }
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        this.a.p0.presentFragment(new ybe(6, null));
    }
}
