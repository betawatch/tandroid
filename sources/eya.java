// default package

import android.os.Build;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eya implements j25, k25 {
    public final /* synthetic */ mya a;

    @Override // k25
    public final int g() {
        return this.a.T0();
    }

    @Override // j25
    public final void o(int i) {
        mya myaVar = this.a;
        ws3 ws3Var = myaVar.i2;
        if (Build.VERSION.SDK_INT < 31 || ws3Var == null) {
            return;
        }
        if (q1e.a(i, 4)) {
            ws3Var.h(myaVar.V0.e());
        }
        ws3Var.e(myaVar.n2, myaVar.b.getWidth(), myaVar.b.getHeight());
    }
}
