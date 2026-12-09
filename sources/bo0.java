// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo0 implements vd, gz7, v35 {
    public final /* synthetic */ vy0 a;

    public /* synthetic */ bo0(vy0 vy0Var) {
        this.a = vy0Var;
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        return this.a.V(sbdVar);
    }

    @Override // v35
    public final int g() {
        return nwb.w0(nwb.h5, this.a.H0);
    }

    @Override // vd
    public final void m(de deVar, int i) {
        this.a.dismiss();
        d25.a1(false, null);
    }
}
