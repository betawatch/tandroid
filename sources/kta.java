// default package

import android.os.Build;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kta implements oz4, pz4 {
    public final /* synthetic */ sta a;

    @Override // pz4
    public final int h() {
        return this.a.Z0();
    }

    @Override // oz4
    public final void q(int i) {
        sta staVar = this.a;
        dr3 dr3Var = staVar.m2;
        if (Build.VERSION.SDK_INT < 31 || dr3Var == null) {
            return;
        }
        if (svd.a(i, 4)) {
            dr3Var.h(staVar.X0.e());
        }
        dr3Var.e(staVar.r2, staVar.b.getWidth(), staVar.b.getHeight());
    }
}
