// default package

import java.io.Serializable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tl1 implements o3b, we, iyc {
    public final /* synthetic */ pm1 a;

    public /* synthetic */ tl1(pm1 pm1Var) {
        this.a = pm1Var;
    }

    @Override // o3b
    public final int b() {
        return this.a.U0;
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        pm1 pm1Var = this.a;
        ul1 ul1Var = pm1Var.v1;
        int i = pm1Var.r0;
        long j = pm1Var.s0;
        int i2 = ((htc) obj).d;
        if (i2 != 1) {
            if (i2 == 4) {
                pm1Var.p0.presentFragment(new rj1(j));
            }
        } else {
            if (pm1Var.u0 >= pq7.v1(i).r4.i2.f()) {
                pm1Var.m1 = !pm1Var.m1;
                cn.r(ul1Var);
                cn.h3(ul1Var, 1000L);
                pm1Var.a1.j3.O(true);
                return;
            }
            if (pm1Var.t0 != null) {
                rh6 rh6Var = new rh6(30, pm1Var.r0, pm1Var.q0, pm1Var.getContext(), pm1Var.p0);
                rh6Var.o1(j);
                rh6Var.m1(pm1Var.t0, true);
                pq7.v1(i).H0().b(j, pm1Var.t0, new x0(pm1Var, rh6Var, (byte) 18));
            }
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        this.a.p0.presentFragment(new usc(6, null));
    }
}
