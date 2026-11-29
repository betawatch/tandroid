// default package

import android.os.Build;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tta implements k05, l05 {
    public final /* synthetic */ bua a;

    @Override // l05
    public final int i() {
        return this.a.Z0();
    }

    @Override // k05
    public final void p(int i) {
        bua buaVar = this.a;
        as3 as3Var = buaVar.m2;
        if (Build.VERSION.SDK_INT < 31 || as3Var == null) {
            return;
        }
        if (nwd.a(i, 4)) {
            as3Var.h(buaVar.X0.e());
        }
        as3Var.e(buaVar.r2, buaVar.b.getWidth(), buaVar.b.getHeight());
    }
}
