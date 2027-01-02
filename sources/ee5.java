// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ee5 implements cr4, te, vu7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe5 b;

    public /* synthetic */ ee5(qe5 qe5Var, byte b) {
        this.a = b;
        this.b = qe5Var;
    }

    @Override // cr4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.g0));
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        qe5 qe5Var = this.b;
        switch (b) {
            case 1:
                qe5Var.A0();
                break;
            default:
                qe5Var.finishFragment();
                break;
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        int i = pm.J0(mbgVar, false).d;
        qe5 qe5Var = this.b;
        qe5Var.q0 = i;
        a10 a10Var = qe5Var.J;
        if (a10Var != null) {
            a10Var.setPadding(0, 0, 0, i);
        }
        qe5Var.t0();
        qe5Var.r0();
        return mbg.b;
    }
}
