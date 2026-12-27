// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ml1 implements h2b, ve, cge {
    public final /* synthetic */ im1 a;

    public /* synthetic */ ml1(im1 im1Var) {
        this.a = im1Var;
    }

    @Override // h2b
    public final int b() {
        return this.a.U0;
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        im1 im1Var = this.a;
        nl1 nl1Var = im1Var.v1;
        int i = im1Var.r0;
        long j = im1Var.s0;
        int i2 = ((zae) obj).d;
        if (i2 != 1) {
            if (i2 == 4) {
                im1Var.p0.presentFragment(new kj1(j));
            }
        } else {
            if (im1Var.u0 >= wp7.w1(i).r4.j2.f()) {
                im1Var.m1 = !im1Var.m1;
                an.r(nl1Var);
                an.i3(nl1Var, 1000L);
                im1Var.a1.j3.O(true);
                return;
            }
            if (im1Var.t0 != null) {
                ih6 ih6Var = new ih6(30, im1Var.r0, im1Var.q0, im1Var.getContext(), im1Var.p0);
                ih6Var.o1(j);
                ih6Var.m1(im1Var.t0, true);
                wp7.w1(i).I0().b(j, im1Var.t0, new x0(im1Var, ih6Var, (byte) 18));
            }
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        this.a.p0.presentFragment(new mae(6, null));
    }
}
