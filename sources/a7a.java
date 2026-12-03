// default package

import android.os.Build;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a7a implements a25, z15 {
    public final /* synthetic */ b7a a;

    public /* synthetic */ a7a(b7a b7aVar) {
        this.a = b7aVar;
    }

    @Override // a25
    public final int g() {
        return wtb.v0(wtb.d6, this.a.H0);
    }

    @Override // z15
    public final void o(int i) {
        b7a b7aVar = this.a;
        us3 us3Var = b7aVar.c2;
        if (Build.VERSION.SDK_INT < 31 || us3Var == null) {
            return;
        }
        if (a0e.a(i, 4)) {
            us3Var.h(b7aVar.V0.e());
        }
        us3Var.e(b7aVar.e2, b7aVar.b.getWidth(), b7aVar.b.getHeight());
    }
}
