// default package

import java.io.Serializable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj1 implements spa, ed, qhc {
    public final /* synthetic */ wj1 a;

    public /* synthetic */ aj1(wj1 wj1Var) {
        this.a = wj1Var;
    }

    @Override // spa
    public final int b() {
        return this.a.R0;
    }

    @Override // qhc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        wj1 wj1Var = this.a;
        bj1 bj1Var = wj1Var.s1;
        int i = wj1Var.o0;
        long j = wj1Var.p0;
        int i2 = ((fdc) obj).d;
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
                p76 p76Var = new p76(30, wj1Var.o0, wj1Var.n0, wj1Var.getContext(), wj1Var.m0);
                p76Var.n1(j);
                p76Var.l1(wj1Var.q0, true);
                fg7.s1(i).G0().b(j, wj1Var.q0, new y0(wj1Var, p76Var, (byte) 16));
            }
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        this.a.m0.presentFragment(new scc(6, null));
    }
}
