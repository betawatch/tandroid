// default package

import android.os.Build;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l6a implements g15, f15 {
    public final /* synthetic */ m6a a;

    public /* synthetic */ l6a(m6a m6aVar) {
        this.a = m6aVar;
    }

    @Override // g15
    public final int g() {
        return etb.v0(etb.d6, this.a.H0);
    }

    @Override // f15
    public final void o(int i) {
        m6a m6aVar = this.a;
        as3 as3Var = m6aVar.c2;
        if (Build.VERSION.SDK_INT < 31 || as3Var == null) {
            return;
        }
        if (bzd.a(i, 4)) {
            as3Var.h(m6aVar.V0.e());
        }
        as3Var.e(m6aVar.e2, m6aVar.b.getWidth(), m6aVar.b.getHeight());
    }
}
