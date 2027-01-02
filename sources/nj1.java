// default package

import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nj1 implements te, vjf, mia {
    public final /* synthetic */ zj1 a;

    public /* synthetic */ nj1(zj1 zj1Var) {
        this.a = zj1Var;
    }

    @Override // mia
    public final int b() {
        return this.a.U0;
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zj1 zj1Var = this.a;
        fj1 fj1Var = zj1Var.v1;
        int i = zj1Var.r0;
        long j = zj1Var.s0;
        int i2 = ((zef) obj).d;
        if (i2 != 1) {
            if (i2 == 4) {
                zj1Var.p0.presentFragment(new gh1(j));
            }
        } else {
            if (zj1Var.u0 >= rd7.w1(i).r4.l2.f()) {
                zj1Var.m1 = !zj1Var.m1;
                pm.r(fj1Var);
                pm.i3(fj1Var, 1000L);
                zj1Var.a1.j3.O(true);
                return;
            }
            if (zj1Var.t0 != null) {
                u56 u56Var = new u56(30, zj1Var.r0, zj1Var.q0, zj1Var.getContext(), zj1Var.p0);
                u56Var.o1(j);
                u56Var.m1(zj1Var.t0, true);
                rd7.w1(i).I0().W(j, zj1Var.t0, new x0(zj1Var, u56Var, (byte) 18));
            }
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        this.a.p0.presentFragment(new mef(6, null));
    }
}
