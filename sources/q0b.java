// default package

import android.os.Build;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q0b implements i45, j45 {
    public final /* synthetic */ y0b a;

    @Override // j45
    public final int h() {
        return this.a.T0();
    }

    @Override // i45
    public final void q(int i) {
        y0b y0bVar = this.a;
        tt3 tt3Var = y0bVar.i2;
        if (Build.VERSION.SDK_INT < 31 || tt3Var == null) {
            return;
        }
        if (l4e.a(i, 4)) {
            tt3Var.h(y0bVar.V0.e());
        }
        tt3Var.e(y0bVar.n2, y0bVar.b.getWidth(), y0bVar.b.getHeight());
    }
}
