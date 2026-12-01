// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en0 implements ed, uv7, h15 {
    public final /* synthetic */ yx0 a;

    public /* synthetic */ en0(yx0 yx0Var) {
        this.a = yx0Var;
    }

    @Override // h15
    public final int g() {
        return ctb.v0(ctb.h5, this.a.H0);
    }

    @Override // uv7
    public final e8d q0(View view, e8d e8dVar) {
        return this.a.V(e8dVar);
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        this.a.dismiss();
        qz4.a1(false, null);
    }
}
