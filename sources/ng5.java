// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng5 implements xt4, td, by7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah5 b;

    public /* synthetic */ ng5(ah5 ah5Var, byte b) {
        this.a = b;
        this.b = ah5Var;
    }

    @Override // xt4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.d0));
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        ah5 ah5Var = this.b;
        switch (b) {
            case 1:
                ah5Var.s0();
                break;
            default:
                ah5Var.finishFragment();
                break;
        }
    }

    @Override // by7
    public final zad w0(View view, zad zadVar) {
        int i = ul.I0(zadVar, false).d;
        ah5 ah5Var = this.b;
        ah5Var.n0 = i;
        g91 g91Var = ah5Var.G;
        if (g91Var != null) {
            g91Var.setPadding(0, 0, 0, i);
        }
        ah5Var.l0();
        ah5Var.j0();
        return zad.b;
    }
}
