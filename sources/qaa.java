// default package

import android.os.Build;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qaa implements j45, i45 {
    public final /* synthetic */ raa a;

    public /* synthetic */ qaa(raa raaVar) {
        this.a = raaVar;
    }

    @Override // j45
    public final int h() {
        return eyb.u0(eyb.X5, this.a.H0);
    }

    @Override // i45
    public final void q(int i) {
        raa raaVar = this.a;
        tt3 tt3Var = raaVar.c2;
        if (Build.VERSION.SDK_INT < 31 || tt3Var == null) {
            return;
        }
        if (l4e.a(i, 4)) {
            tt3Var.h(raaVar.V0.e());
        }
        tt3Var.e(raaVar.e2, raaVar.b.getWidth(), raaVar.b.getHeight());
    }
}
