// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class so0 implements re, t18, a65 {
    public final /* synthetic */ dz0 a;

    public /* synthetic */ so0(dz0 dz0Var) {
        this.a = dz0Var;
    }

    @Override // a65
    public final int k() {
        return yle.u0(yle.b5, this.a.K0);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        this.a.dismiss();
        a45.c1(false, null);
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        return this.a.W(b4gVar);
    }
}
