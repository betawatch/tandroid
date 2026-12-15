// default package

import android.os.Build;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s0b implements k45, l45 {
    public final /* synthetic */ a1b a;

    @Override // l45
    public final int h() {
        return this.a.T0();
    }

    @Override // k45
    public final void q(int i) {
        a1b a1bVar = this.a;
        tt3 tt3Var = a1bVar.i2;
        if (Build.VERSION.SDK_INT < 31 || tt3Var == null) {
            return;
        }
        if (n4e.a(i, 4)) {
            tt3Var.h(a1bVar.V0.e());
        }
        tt3Var.e(a1bVar.n2, a1bVar.b.getWidth(), a1bVar.b.getHeight());
    }
}
