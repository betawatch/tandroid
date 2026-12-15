// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co0 implements vd, sz7, g45 {
    public final /* synthetic */ vy0 a;

    public /* synthetic */ co0(vy0 vy0Var) {
        this.a = vy0Var;
    }

    @Override // g45
    public final int h() {
        return vxb.u0(vxb.b5, this.a.H0);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        this.a.dismiss();
        r25.a1(false, null);
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        return this.a.V(eddVar);
    }
}
