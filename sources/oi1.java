// default package

import java.io.Serializable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi1 implements loa, fd, lgc {
    public final /* synthetic */ kj1 a;

    public /* synthetic */ oi1(kj1 kj1Var) {
        this.a = kj1Var;
    }

    @Override // loa
    public final int c() {
        return this.a.R0;
    }

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        kj1 kj1Var = this.a;
        pi1 pi1Var = kj1Var.s1;
        int i = kj1Var.o0;
        long j = kj1Var.p0;
        int i2 = ((acc) obj).d;
        if (i2 != 1) {
            if (i2 == 4) {
                kj1Var.m0.presentFragment(new pg1(j));
            }
        } else {
            if (kj1Var.r0 >= ef7.s1(i).l4.c2.f()) {
                kj1Var.j1 = !kj1Var.j1;
                hl.r(pi1Var);
                hl.e3(pi1Var, 1000L);
                kj1Var.X0.g3.O(true);
                return;
            }
            if (kj1Var.q0 != null) {
                s66 s66Var = new s66(30, kj1Var.o0, kj1Var.n0, kj1Var.getContext(), kj1Var.m0);
                s66Var.t1(j);
                s66Var.r1(kj1Var.q0, true);
                ef7.s1(i).G0().b(j, kj1Var.q0, new y0(kj1Var, s66Var, (byte) 16));
            }
        }
    }

    @Override // fd
    public final void u(id idVar, int i) {
        this.a.m0.presentFragment(new nbc(6, null));
    }
}
