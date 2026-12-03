// default package

import android.os.Build;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qwa implements b25, c25 {
    public final /* synthetic */ ywa a;

    @Override // c25
    public final int g() {
        return this.a.T0();
    }

    @Override // b25
    public final void o(int i) {
        ywa ywaVar = this.a;
        vs3 vs3Var = ywaVar.i2;
        if (Build.VERSION.SDK_INT < 31 || vs3Var == null) {
            return;
        }
        if (a0e.a(i, 4)) {
            vs3Var.h(ywaVar.V0.e());
        }
        vs3Var.e(ywaVar.n2, ywaVar.b.getWidth(), ywaVar.b.getHeight());
    }
}
