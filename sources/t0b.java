// default package

import android.os.Build;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class t0b implements z55, a65 {
    public final /* synthetic */ a1b a;

    @Override // a65
    public final int k() {
        return this.a.U0();
    }

    @Override // z55
    public final void l(int i) {
        a1b a1bVar = this.a;
        ju3 ju3Var = a1bVar.l2;
        if (Build.VERSION.SDK_INT < 31 || ju3Var == null) {
            return;
        }
        if (uvg.a(i, 4)) {
            ju3Var.h(a1bVar.Y0.e());
        }
        ju3Var.e(a1bVar.q2, a1bVar.b.getWidth(), a1bVar.b.getHeight());
    }
}
