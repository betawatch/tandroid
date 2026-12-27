// default package

import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uja implements ba5, aa5 {
    public final /* synthetic */ vja a;

    public /* synthetic */ uja(vja vjaVar) {
        this.a = vjaVar;
    }

    @Override // ba5
    public final int c() {
        return ord.u0(ord.X5, this.a.K0);
    }

    @Override // aa5
    public final void r(int i) {
        vja vjaVar = this.a;
        kx3 kx3Var = vjaVar.f2;
        if (Build.VERSION.SDK_INT < 31 || kx3Var == null) {
            return;
        }
        if (e1g.a(i, 4)) {
            kx3Var.h(vjaVar.Y0.e());
        }
        kx3Var.e(vjaVar.h2, vjaVar.b.getWidth(), vjaVar.b.getHeight());
    }
}
