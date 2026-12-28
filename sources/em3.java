// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class em3 implements ok, ojb {
    public final /* synthetic */ zm3 a;

    public /* synthetic */ em3(zm3 zm3Var) {
        this.a = zm3Var;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        zm3 zm3Var = this.a;
        ArrayList arrayList = zm3Var.N2;
        zm3Var.P2 = i;
        zm3Var.Q2 = i2;
        zm3Var.R2 = false;
        if (zm3Var.H2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(wl7.a(((Long) zm3Var.N2.get(i3)).longValue(), 0L));
        }
        zm3Var.H2.t(zm3Var, arrayList2, zm3Var.G1.getFieldText(), false, z, i, i2, null);
    }

    @Override // ojb
    public final sjb a(long j) {
        ql3 ql3Var = this.a.I0;
        return sjb.c(ql3Var != null ? ql3Var.e(j) : null);
    }

    @Override // ojb
    public final void b(long j, vx9 vx9Var) {
        zm3 zm3Var = this.a;
        if (zm3Var.I0 == null) {
            vx9Var.run();
            return;
        }
        zm3Var.Z4(false, true);
        zm3Var.U = true;
        zm3Var.fragmentView.invalidate();
        if (j == 0 || j == zm3Var.getUserConfig().e()) {
            zm3Var.I0.W.g1(0, 0);
        } else {
            zm3Var.I0.k(j);
        }
        zm3Var.i0[0].a.getViewTreeObserver().addOnPreDrawListener(new y(this, vx9Var, (byte) 2));
    }
}
