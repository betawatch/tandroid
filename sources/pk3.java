// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pk3 implements qk, feb {
    public final /* synthetic */ jl3 a;

    public /* synthetic */ pk3(jl3 jl3Var) {
        this.a = jl3Var;
    }

    @Override // qk
    public final void B(int i, int i2, boolean z) {
        jl3 jl3Var = this.a;
        ArrayList arrayList = jl3Var.N2;
        jl3Var.P2 = i;
        jl3Var.Q2 = i2;
        jl3Var.R2 = false;
        if (jl3Var.H2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(vi7.a(((Long) jl3Var.N2.get(i3)).longValue(), 0L));
        }
        jl3Var.H2.t(jl3Var, arrayList2, jl3Var.G1.getFieldText(), false, z, i, i2, null);
    }

    @Override // feb
    public final jeb a(long j) {
        bk3 bk3Var = this.a.I0;
        return jeb.c(bk3Var != null ? bk3Var.e(j) : null);
    }

    @Override // feb
    public final void b(long j, ys9 ys9Var) {
        jl3 jl3Var = this.a;
        if (jl3Var.I0 == null) {
            ys9Var.run();
            return;
        }
        jl3Var.Z4(false, true);
        jl3Var.U = true;
        jl3Var.fragmentView.invalidate();
        if (j == 0 || j == jl3Var.getUserConfig().e()) {
            jl3Var.I0.W.g1(0, 0);
        } else {
            jl3Var.I0.k(j);
        }
        jl3Var.i0[0].a.getViewTreeObserver().addOnPreDrawListener(new y(this, ys9Var, (byte) 2));
    }
}
