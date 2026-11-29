// default package

import android.os.Build;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j4a implements l05, k05 {
    public final /* synthetic */ k4a a;

    public /* synthetic */ j4a(k4a k4aVar) {
        this.a = k4aVar;
    }

    @Override // l05
    public final int i() {
        return brb.v0(brb.d6, this.a.J0);
    }

    @Override // k05
    public final void p(int i) {
        k4a k4aVar = this.a;
        as3 as3Var = k4aVar.g2;
        if (Build.VERSION.SDK_INT < 31 || as3Var == null) {
            return;
        }
        if (nwd.a(i, 4)) {
            as3Var.h(k4aVar.X0.e());
        }
        as3Var.e(k4aVar.i2, k4aVar.b.getWidth(), k4aVar.b.getHeight());
    }
}
