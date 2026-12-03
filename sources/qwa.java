// default package

import android.os.Build;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qwa implements a25, b25 {
    public final /* synthetic */ ywa a;

    @Override // b25
    public final int g() {
        return this.a.T0();
    }

    @Override // a25
    public final void o(int i) {
        ywa ywaVar = this.a;
        us3 us3Var = ywaVar.i2;
        if (Build.VERSION.SDK_INT < 31 || us3Var == null) {
            return;
        }
        if (b0e.a(i, 4)) {
            us3Var.h(ywaVar.V0.e());
        }
        us3Var.e(ywaVar.n2, ywaVar.b.getWidth(), ywaVar.b.getHeight());
    }
}
