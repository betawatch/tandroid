// default package

import android.os.Build;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k6a implements h15, g15 {
    public final /* synthetic */ l6a a;

    public /* synthetic */ k6a(l6a l6aVar) {
        this.a = l6aVar;
    }

    @Override // h15
    public final int g() {
        return ctb.v0(ctb.d6, this.a.H0);
    }

    @Override // g15
    public final void o(int i) {
        l6a l6aVar = this.a;
        bs3 bs3Var = l6aVar.c2;
        if (Build.VERSION.SDK_INT < 31 || bs3Var == null) {
            return;
        }
        if (azd.a(i, 4)) {
            bs3Var.h(l6aVar.V0.e());
        }
        bs3Var.e(l6aVar.e2, l6aVar.b.getWidth(), l6aVar.b.getHeight());
    }
}
