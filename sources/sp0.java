// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sp0 implements we, x78, ha5 {
    public final /* synthetic */ i01 a;

    public /* synthetic */ sp0(i01 i01Var) {
        this.a = i01Var;
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        return this.a.V(rqdVar);
    }

    @Override // ha5
    public final int i() {
        return l8c.u0(l8c.b5, this.a.K0);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        this.a.dismiss();
        g85.c1(false, null);
    }
}
