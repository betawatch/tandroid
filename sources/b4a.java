// default package

import android.os.Build;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b4a implements pz4, oz4 {
    public final /* synthetic */ c4a a;

    public /* synthetic */ b4a(c4a c4aVar) {
        this.a = c4aVar;
    }

    @Override // pz4
    public final int h() {
        return pqb.v0(pqb.d6, this.a.J0);
    }

    @Override // oz4
    public final void q(int i) {
        c4a c4aVar = this.a;
        dr3 dr3Var = c4aVar.g2;
        if (Build.VERSION.SDK_INT < 31 || dr3Var == null) {
            return;
        }
        if (svd.a(i, 4)) {
            dr3Var.h(c4aVar.X0.e());
        }
        dr3Var.e(c4aVar.i2, c4aVar.b.getWidth(), c4aVar.b.getHeight());
    }
}
