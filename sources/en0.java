// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en0 implements ed, vv7, g15 {
    public final /* synthetic */ yx0 a;

    public /* synthetic */ en0(yx0 yx0Var) {
        this.a = yx0Var;
    }

    @Override // g15
    public final int g() {
        return etb.v0(etb.h5, this.a.H0);
    }

    @Override // vv7
    public final f8d q0(View view, f8d f8dVar) {
        return this.a.V(f8dVar);
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        this.a.dismiss();
        pz4.a1(false, null);
    }
}
