// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class lz7 implements ym9, a78 {
    public final /* synthetic */ o08 a;

    public /* synthetic */ lz7(o08 o08Var) {
        this.a = o08Var;
    }

    @Override // ym9
    public final void e() {
        this.a.m2();
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        x26 J0 = cn.J0(ipdVar, false);
        int i = J0.d;
        o08 o08Var = this.a;
        o08Var.K = i;
        o08Var.T = ipdVar.a.f(8).d;
        view.setPadding(J0.a, view.getPaddingTop(), J0.c, 0);
        o08Var.h2(false);
        view.post(new oz7(o08Var, (byte) 2));
        return ipd.b;
    }
}
