// default package

import android.os.Build;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j8a implements k25, j25 {
    public final /* synthetic */ k8a a;

    public /* synthetic */ j8a(k8a k8aVar) {
        this.a = k8aVar;
    }

    @Override // k25
    public final int g() {
        return lvb.v0(lvb.d6, this.a.H0);
    }

    @Override // j25
    public final void o(int i) {
        k8a k8aVar = this.a;
        ws3 ws3Var = k8aVar.c2;
        if (Build.VERSION.SDK_INT < 31 || ws3Var == null) {
            return;
        }
        if (q1e.a(i, 4)) {
            ws3Var.h(k8aVar.V0.e());
        }
        ws3Var.e(k8aVar.e2, k8aVar.b.getWidth(), k8aVar.b.getHeight());
    }
}
