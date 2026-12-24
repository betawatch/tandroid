// default package

import android.os.Build;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hab implements ga5, ha5 {
    public final /* synthetic */ pab a;

    @Override // ha5
    public final int i() {
        return this.a.U0();
    }

    @Override // ga5
    public final void l(int i) {
        pab pabVar = this.a;
        qx3 qx3Var = pabVar.l2;
        if (Build.VERSION.SDK_INT < 31 || qx3Var == null) {
            return;
        }
        if (the.a(i, 4)) {
            qx3Var.h(pabVar.Y0.e());
        }
        qx3Var.e(pabVar.q2, pabVar.b.getWidth(), pabVar.b.getHeight());
    }
}
