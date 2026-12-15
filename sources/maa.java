// default package

import android.os.Build;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class maa implements g45, f45 {
    public final /* synthetic */ naa a;

    public /* synthetic */ maa(naa naaVar) {
        this.a = naaVar;
    }

    @Override // g45
    public final int h() {
        return vxb.u0(vxb.X5, this.a.H0);
    }

    @Override // f45
    public final void q(int i) {
        naa naaVar = this.a;
        qt3 qt3Var = naaVar.c2;
        if (Build.VERSION.SDK_INT < 31 || qt3Var == null) {
            return;
        }
        if (z3e.a(i, 4)) {
            qt3Var.h(naaVar.V0.e());
        }
        qt3Var.e(naaVar.e2, naaVar.b.getWidth(), naaVar.b.getHeight());
    }
}
