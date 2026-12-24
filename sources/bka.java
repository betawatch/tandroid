// default package

import android.os.Build;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bka implements ha5, ga5 {
    public final /* synthetic */ cka a;

    public /* synthetic */ bka(cka ckaVar) {
        this.a = ckaVar;
    }

    @Override // ha5
    public final int i() {
        return l8c.u0(l8c.X5, this.a.K0);
    }

    @Override // ga5
    public final void l(int i) {
        cka ckaVar = this.a;
        qx3 qx3Var = ckaVar.f2;
        if (Build.VERSION.SDK_INT < 31 || qx3Var == null) {
            return;
        }
        if (the.a(i, 4)) {
            qx3Var.h(ckaVar.Y0.e());
        }
        qx3Var.e(ckaVar.h2, ckaVar.b.getWidth(), ckaVar.b.getHeight());
    }
}
