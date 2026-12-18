// default package

import java.io.Serializable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uk1 implements a2b, wd, wvc {
    public final /* synthetic */ rl1 a;

    public /* synthetic */ uk1(rl1 rl1Var) {
        this.a = rl1Var;
    }

    @Override // a2b
    public final int b() {
        return this.a.U0;
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        rl1 rl1Var = this.a;
        vk1 vk1Var = rl1Var.v1;
        int i = rl1Var.r0;
        long j = rl1Var.s0;
        int i2 = ((zqc) obj).d;
        if (i2 != 1) {
            if (i2 == 4) {
                rl1Var.p0.presentFragment(new ti1(j));
            }
        } else {
            if (rl1Var.u0 >= ep7.s1(i).q4.d2.f()) {
                rl1Var.m1 = !rl1Var.m1;
                cm.r(vk1Var);
                cm.g3(vk1Var, 1000L);
                rl1Var.a1.k3.O(true);
                return;
            }
            if (rl1Var.t0 != null) {
                ig6 ig6Var = new ig6(30, rl1Var.r0, rl1Var.q0, rl1Var.getContext(), rl1Var.p0);
                ig6Var.n1(j);
                ig6Var.l1(rl1Var.t0, true);
                ep7.s1(i).G0().b(j, rl1Var.t0, new x0(rl1Var, ig6Var, (byte) 17));
            }
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        this.a.p0.presentFragment(new mqc(6, null));
    }
}
