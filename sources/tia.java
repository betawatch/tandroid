// default package

import android.os.Build;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tia implements aa5, z95 {
    public final /* synthetic */ uia a;

    public /* synthetic */ tia(uia uiaVar) {
        this.a = uiaVar;
    }

    @Override // aa5
    public final int h() {
        return fqd.u0(fqd.X5, this.a.K0);
    }

    @Override // z95
    public final void r(int i) {
        uia uiaVar = this.a;
        jx3 jx3Var = uiaVar.f2;
        if (Build.VERSION.SDK_INT < 31 || jx3Var == null) {
            return;
        }
        if (wzf.a(i, 4)) {
            jx3Var.h(uiaVar.Y0.e());
        }
        jx3Var.e(uiaVar.h2, uiaVar.b.getWidth(), uiaVar.b.getHeight());
    }
}
