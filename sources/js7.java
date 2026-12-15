// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class js7 implements hf9, wz7 {
    public final /* synthetic */ nt7 a;

    public /* synthetic */ js7(nt7 nt7Var) {
        this.a = nt7Var;
    }

    @Override // hf9
    public final void e() {
        this.a.f2();
    }

    @Override // wz7
    public final pdd r1(View view, pdd pddVar) {
        vw5 I0 = bm.I0(pddVar, false);
        int i = I0.d;
        nt7 nt7Var = this.a;
        nt7Var.H = i;
        nt7Var.Q = pddVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        nt7Var.a2(false);
        view.post(new ms7(nt7Var, (byte) 2));
        return pdd.b;
    }
}
