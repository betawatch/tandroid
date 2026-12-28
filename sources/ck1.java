// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ck1 implements isa, re, b8f {
    public final /* synthetic */ yk1 a;

    public /* synthetic */ ck1(yk1 yk1Var) {
        this.a = yk1Var;
    }

    @Override // isa
    public final int b() {
        return this.a.U0;
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        yk1 yk1Var = this.a;
        dk1 dk1Var = yk1Var.v1;
        int i = yk1Var.r0;
        long j = yk1Var.s0;
        int i2 = ((d3f) obj).d;
        if (i2 != 1) {
            if (i2 == 4) {
                yk1Var.p0.presentFragment(new ai1(j));
            }
        } else {
            if (yk1Var.u0 >= gj7.w1(i).r4.j2.f()) {
                yk1Var.m1 = !yk1Var.m1;
                nm.r(dk1Var);
                nm.i3(dk1Var, 1000L);
                yk1Var.a1.j3.O(true);
                return;
            }
            if (yk1Var.t0 != null) {
                gb6 gb6Var = new gb6(30, yk1Var.r0, yk1Var.q0, yk1Var.getContext(), yk1Var.p0);
                gb6Var.o1(j);
                gb6Var.m1(yk1Var.t0, true);
                gj7.w1(i).I0().b(j, yk1Var.t0, new x0(yk1Var, gb6Var, (byte) 18));
            }
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        this.a.p0.presentFragment(new q2f(6, null));
    }
}
