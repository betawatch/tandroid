// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iq7 implements xc9, ux7 {
    public final /* synthetic */ lr7 a;

    public /* synthetic */ iq7(lr7 lr7Var) {
        this.a = lr7Var;
    }

    @Override // ux7
    public final tad A0(View view, tad tadVar) {
        nu5 I0 = pl.I0(tadVar, false);
        int i = I0.d;
        lr7 lr7Var = this.a;
        lr7Var.H = i;
        lr7Var.Q = tadVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        lr7Var.U1(false);
        view.post(new lq7(lr7Var, (byte) 2));
        return tad.b;
    }

    @Override // xc9
    public final void e() {
        this.a.Z1();
    }
}
