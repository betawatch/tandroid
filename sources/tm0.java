// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm0 implements ed, it7, pz4 {
    public final /* synthetic */ nx0 a;

    public /* synthetic */ tm0(nx0 nx0Var) {
        this.a = nx0Var;
    }

    @Override // it7
    public final i5d S(View view, i5d i5dVar) {
        return this.a.Y(i5dVar);
    }

    @Override // pz4
    public final int h() {
        return pqb.v0(pqb.h5, this.a.J0);
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        this.a.dismiss();
        yx4.g1(false, null);
    }
}
