// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag5 implements ws4, te, lx7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg5 b;

    public /* synthetic */ ag5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        int i = pm.J0(qbgVar, false).d;
        mg5 mg5Var = this.b;
        mg5Var.q0 = i;
        b10 b10Var = mg5Var.J;
        if (b10Var != null) {
            b10Var.setPadding(0, 0, 0, i);
        }
        mg5Var.s0();
        mg5Var.q0();
        return qbg.b;
    }

    @Override // ws4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.g0));
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        mg5 mg5Var = this.b;
        switch (b) {
            case 1:
                mg5Var.z0();
                break;
            default:
                mg5Var.finishFragment();
                break;
        }
    }
}
