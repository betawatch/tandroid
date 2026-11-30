// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm0 implements fd, qu7, k05 {
    public final /* synthetic */ nx0 a;

    public /* synthetic */ tm0(nx0 nx0Var) {
        this.a = nx0Var;
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        return this.a.Z(a7dVar);
    }

    @Override // k05
    public final int g() {
        return xrb.v0(xrb.h5, this.a.J0);
    }

    @Override // fd
    public final void u(id idVar, int i) {
        this.a.dismiss();
        ty4.g1(false, null);
    }
}
