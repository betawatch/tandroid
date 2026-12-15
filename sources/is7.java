// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class is7 implements gf9, vz7 {
    public final /* synthetic */ mt7 a;

    public /* synthetic */ is7(mt7 mt7Var) {
        this.a = mt7Var;
    }

    @Override // gf9
    public final void e() {
        this.a.f2();
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        uw5 I0 = bm.I0(nddVar, false);
        int i = I0.d;
        mt7 mt7Var = this.a;
        mt7Var.H = i;
        mt7Var.Q = nddVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        mt7Var.a2(false);
        view.post(new ls7(mt7Var, (byte) 2));
        return ndd.b;
    }
}
