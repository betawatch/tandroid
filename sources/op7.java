// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class op7 implements va9, lx7 {
    public final /* synthetic */ rq7 a;

    public /* synthetic */ op7(rq7 rq7Var) {
        this.a = rq7Var;
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        ut5 J0 = pm.J0(qbgVar, false);
        int i = J0.d;
        rq7 rq7Var = this.a;
        rq7Var.K = i;
        rq7Var.T = qbgVar.a.f(8).d;
        view.setPadding(J0.a, view.getPaddingTop(), J0.c, 0);
        rq7Var.h2(false);
        view.post(new rp7(rq7Var, (byte) 2));
        return qbg.b;
    }

    @Override // va9
    public final void b() {
        this.a.m2();
    }
}
