// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ls7 implements jf9, yz7 {
    public final /* synthetic */ pt7 a;

    public /* synthetic */ ls7(pt7 pt7Var) {
        this.a = pt7Var;
    }

    @Override // jf9
    public final void e() {
        this.a.f2();
    }

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        xw5 I0 = bm.I0(rddVar, false);
        int i = I0.d;
        pt7 pt7Var = this.a;
        pt7Var.H = i;
        pt7Var.Q = rddVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        pt7Var.a2(false);
        view.post(new os7(pt7Var, (byte) 2));
        return rdd.b;
    }
}
