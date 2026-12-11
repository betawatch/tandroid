// default package

import android.os.Build;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cza implements u35, v35 {
    public final /* synthetic */ kza a;

    @Override // v35
    public final int f() {
        return this.a.T0();
    }

    @Override // u35
    public final void o(int i) {
        kza kzaVar = this.a;
        ct3 ct3Var = kzaVar.i2;
        if (Build.VERSION.SDK_INT < 31 || ct3Var == null) {
            return;
        }
        if (h2e.a(i, 4)) {
            ct3Var.h(kzaVar.V0.e());
        }
        ct3Var.e(kzaVar.n2, kzaVar.b.getWidth(), kzaVar.b.getHeight());
    }
}
