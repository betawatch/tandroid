// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fs7 implements df9, sz7 {
    public final /* synthetic */ jt7 a;

    public /* synthetic */ fs7(jt7 jt7Var) {
        this.a = jt7Var;
    }

    @Override // df9
    public final void e() {
        this.a.f2();
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        sw5 I0 = bm.I0(eddVar, false);
        int i = I0.d;
        jt7 jt7Var = this.a;
        jt7Var.H = i;
        jt7Var.Q = eddVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        jt7Var.a2(false);
        view.post(new is7(jt7Var, (byte) 2));
        return edd.b;
    }
}
