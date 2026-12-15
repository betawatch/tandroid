// default package

import android.os.Build;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class saa implements l45, k45 {
    public final /* synthetic */ taa a;

    public /* synthetic */ saa(taa taaVar) {
        this.a = taaVar;
    }

    @Override // l45
    public final int h() {
        return gyb.u0(gyb.X5, this.a.H0);
    }

    @Override // k45
    public final void q(int i) {
        taa taaVar = this.a;
        tt3 tt3Var = taaVar.c2;
        if (Build.VERSION.SDK_INT < 31 || tt3Var == null) {
            return;
        }
        if (n4e.a(i, 4)) {
            tt3Var.h(taaVar.V0.e());
        }
        tt3Var.e(taaVar.e2, taaVar.b.getWidth(), taaVar.b.getHeight());
    }
}
