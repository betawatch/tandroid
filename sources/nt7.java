// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nt7 implements eh9, l18 {
    public final /* synthetic */ su7 a;

    public /* synthetic */ nt7(su7 su7Var) {
        this.a = su7Var;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        hx5 J0 = bm.J0(bhdVar, false);
        int i = J0.d;
        su7 su7Var = this.a;
        su7Var.H = i;
        su7Var.Q = bhdVar.a.f(8).d;
        view.setPadding(J0.a, view.getPaddingTop(), J0.c, 0);
        su7Var.a2(false);
        view.post(new qt7(su7Var, (byte) 2));
        return bhd.b;
    }

    @Override // eh9
    public final void d() {
        this.a.f2();
    }
}
