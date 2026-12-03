// default package

import android.os.Build;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pwa implements z15, a25 {
    public final /* synthetic */ xwa a;

    @Override // a25
    public final int g() {
        return this.a.T0();
    }

    @Override // z15
    public final void o(int i) {
        xwa xwaVar = this.a;
        us3 us3Var = xwaVar.i2;
        if (Build.VERSION.SDK_INT < 31 || us3Var == null) {
            return;
        }
        if (a0e.a(i, 4)) {
            us3Var.h(xwaVar.V0.e());
        }
        us3Var.e(xwaVar.n2, xwaVar.b.getWidth(), xwaVar.b.getHeight());
    }
}
