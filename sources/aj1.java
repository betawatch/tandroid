// default package

import java.io.Serializable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj1 implements tpa, ed, thc {
    public final /* synthetic */ wj1 a;

    public /* synthetic */ aj1(wj1 wj1Var) {
        this.a = wj1Var;
    }

    @Override // tpa
    public final int c() {
        return this.a.R0;
    }

    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        wj1 wj1Var = this.a;
        bj1 bj1Var = wj1Var.s1;
        int i = wj1Var.o0;
        long j = wj1Var.p0;
        int i2 = ((hdc) obj).d;
        if (i2 != 1) {
            if (i2 == 4) {
                wj1Var.m0.presentFragment(new bh1(j));
            }
        } else {
            if (wj1Var.r0 >= fg7.s1(i).l4.c2.f()) {
                wj1Var.j1 = !wj1Var.j1;
                gl.r(bj1Var);
                gl.e3(bj1Var, 1000L);
                wj1Var.X0.g3.O(true);
                return;
            }
            if (wj1Var.q0 != null) {
                o76 o76Var = new o76(30, wj1Var.o0, wj1Var.n0, wj1Var.getContext(), wj1Var.m0);
                o76Var.n1(j);
                o76Var.l1(wj1Var.q0, true);
                fg7.s1(i).G0().b(j, wj1Var.q0, new y0(wj1Var, o76Var, (byte) 16));
            }
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        this.a.m0.presentFragment(new ucc(6, null));
    }
}
