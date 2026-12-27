// default package

import android.os.Build;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b9b implements z95, aa5 {
    public final /* synthetic */ j9b a;

    @Override // aa5
    public final int h() {
        return this.a.U0();
    }

    @Override // z95
    public final void r(int i) {
        j9b j9bVar = this.a;
        jx3 jx3Var = j9bVar.l2;
        if (Build.VERSION.SDK_INT < 31 || jx3Var == null) {
            return;
        }
        if (wzf.a(i, 4)) {
            jx3Var.h(j9bVar.Y0.e());
        }
        jx3Var.e(j9bVar.q2, j9bVar.b.getWidth(), j9bVar.b.getHeight());
    }
}
