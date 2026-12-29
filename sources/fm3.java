// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fm3 implements ok, jlb {
    public final /* synthetic */ an3 a;

    public /* synthetic */ fm3(an3 an3Var) {
        this.a = an3Var;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        an3 an3Var = this.a;
        ArrayList arrayList = an3Var.N2;
        an3Var.P2 = i;
        an3Var.Q2 = i2;
        an3Var.R2 = false;
        if (an3Var.H2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(bn7.a(((Long) an3Var.N2.get(i3)).longValue(), 0L));
        }
        an3Var.H2.t(an3Var, arrayList2, an3Var.G1.getFieldText(), false, z, i, i2, null);
    }

    @Override // jlb
    public final nlb a(long j) {
        rl3 rl3Var = this.a.I0;
        return nlb.c(rl3Var != null ? rl3Var.e(j) : null);
    }

    @Override // jlb
    public final void b(long j, xy9 xy9Var) {
        an3 an3Var = this.a;
        if (an3Var.I0 == null) {
            xy9Var.run();
            return;
        }
        an3Var.Z4(false, true);
        an3Var.U = true;
        an3Var.fragmentView.invalidate();
        if (j == 0 || j == an3Var.getUserConfig().e()) {
            an3Var.I0.W.g1(0, 0);
        } else {
            an3Var.I0.k(j);
        }
        an3Var.i0[0].a.getViewTreeObserver().addOnPreDrawListener(new y(this, xy9Var, (byte) 2));
    }
}
