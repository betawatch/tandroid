// default package

import android.os.Build;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iza implements u35, v35 {
    public final /* synthetic */ qza a;

    @Override // v35
    public final int g() {
        return this.a.T0();
    }

    @Override // u35
    public final void p(int i) {
        qza qzaVar = this.a;
        et3 et3Var = qzaVar.i2;
        if (Build.VERSION.SDK_INT < 31 || et3Var == null) {
            return;
        }
        if (o2e.a(i, 4)) {
            et3Var.h(qzaVar.V0.e());
        }
        et3Var.e(qzaVar.n2, qzaVar.b.getWidth(), qzaVar.b.getHeight());
    }
}
