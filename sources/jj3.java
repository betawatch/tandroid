// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jj3 implements qk, w8b {
    public final /* synthetic */ dk3 a;

    public /* synthetic */ jj3(dk3 dk3Var) {
        this.a = dk3Var;
    }

    @Override // w8b
    public final a9b a(long j) {
        xi3 xi3Var = this.a.I0;
        return a9b.c(xi3Var != null ? xi3Var.e(j) : null);
    }

    @Override // w8b
    public final void b(long j, po9 po9Var) {
        dk3 dk3Var = this.a;
        if (dk3Var.I0 == null) {
            po9Var.run();
            return;
        }
        dk3Var.Z4(false, true);
        dk3Var.U = true;
        dk3Var.fragmentView.invalidate();
        if (j == 0 || j == dk3Var.getUserConfig().e()) {
            dk3Var.I0.W.g1(0, 0);
        } else {
            dk3Var.I0.k(j);
        }
        dk3Var.i0[0].a.getViewTreeObserver().addOnPreDrawListener(new y(this, po9Var, (byte) 2));
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        dk3 dk3Var = this.a;
        ArrayList arrayList = dk3Var.N2;
        dk3Var.P2 = i;
        dk3Var.Q2 = i2;
        dk3Var.R2 = false;
        if (dk3Var.H2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(gg7.a(((Long) dk3Var.N2.get(i3)).longValue(), 0L));
        }
        dk3Var.H2.s(dk3Var, arrayList2, dk3Var.G1.getFieldText(), false, z, i, i2, null);
    }
}
