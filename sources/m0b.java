// default package

import android.os.Build;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m0b implements f45, g45 {
    public final /* synthetic */ u0b a;

    @Override // g45
    public final int h() {
        return this.a.T0();
    }

    @Override // f45
    public final void q(int i) {
        u0b u0bVar = this.a;
        qt3 qt3Var = u0bVar.i2;
        if (Build.VERSION.SDK_INT < 31 || qt3Var == null) {
            return;
        }
        if (z3e.a(i, 4)) {
            qt3Var.h(u0bVar.V0.e());
        }
        qt3Var.e(u0bVar.n2, u0bVar.b.getWidth(), u0bVar.b.getHeight());
    }
}
