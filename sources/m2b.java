// default package

import android.os.Build;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m2b implements t45, u45 {
    public final /* synthetic */ u2b a;

    @Override // u45
    public final int i() {
        return this.a.U0();
    }

    @Override // t45
    public final void o(int i) {
        u2b u2bVar = this.a;
        wt3 wt3Var = u2bVar.i2;
        if (Build.VERSION.SDK_INT < 31 || wt3Var == null) {
            return;
        }
        if (q7e.a(i, 4)) {
            wt3Var.h(u2bVar.V0.e());
        }
        wt3Var.e(u2bVar.n2, u2bVar.b.getWidth(), u2bVar.b.getHeight());
    }
}
