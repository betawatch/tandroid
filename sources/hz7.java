// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz7 implements tm9, v68 {
    public final /* synthetic */ k08 a;

    public /* synthetic */ hz7(k08 k08Var) {
        this.a = k08Var;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        r26 J0 = an.J0(h8fVar, false);
        int i = J0.d;
        k08 k08Var = this.a;
        k08Var.K = i;
        k08Var.T = h8fVar.a.f(8).d;
        view.setPadding(J0.a, view.getPaddingTop(), J0.c, 0);
        k08Var.h2(false);
        view.post(new kz7(k08Var, (byte) 2));
        return h8f.b;
    }

    @Override // tm9
    public final void f() {
        this.a.m2();
    }
}
