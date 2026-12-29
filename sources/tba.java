// default package

import android.os.Build;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class tba implements a65, z55 {
    public final /* synthetic */ uba a;

    public /* synthetic */ tba(uba ubaVar) {
        this.a = ubaVar;
    }

    @Override // a65
    public final int k() {
        return yle.u0(yle.X5, this.a.K0);
    }

    @Override // z55
    public final void l(int i) {
        uba ubaVar = this.a;
        ju3 ju3Var = ubaVar.f2;
        if (Build.VERSION.SDK_INT < 31 || ju3Var == null) {
            return;
        }
        if (uvg.a(i, 4)) {
            ju3Var.h(ubaVar.Y0.e());
        }
        ju3Var.e(ubaVar.h2, ubaVar.b.getWidth(), ubaVar.b.getHeight());
    }
}
