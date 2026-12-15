// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co0 implements vd, vz7, i45 {
    public final /* synthetic */ vy0 a;

    public /* synthetic */ co0(vy0 vy0Var) {
        this.a = vy0Var;
    }

    @Override // i45
    public final int h() {
        return cyb.u0(cyb.b5, this.a.H0);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        this.a.dismiss();
        t25.a1(false, null);
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        return this.a.V(nddVar);
    }
}
