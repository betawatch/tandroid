// default package

import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class aab implements aa5, ba5 {
    public final /* synthetic */ iab a;

    @Override // ba5
    public final int c() {
        return this.a.U0();
    }

    @Override // aa5
    public final void r(int i) {
        iab iabVar = this.a;
        kx3 kx3Var = iabVar.l2;
        if (Build.VERSION.SDK_INT < 31 || kx3Var == null) {
            return;
        }
        if (e1g.a(i, 4)) {
            kx3Var.h(iabVar.Y0.e());
        }
        kx3Var.e(iabVar.q2, iabVar.b.getWidth(), iabVar.b.getHeight());
    }
}
