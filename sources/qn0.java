// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn0 implements md, kw7, a25 {
    public final /* synthetic */ ky0 a;

    public /* synthetic */ qn0(ky0 ky0Var) {
        this.a = ky0Var;
    }

    @Override // a25
    public final int g() {
        return wtb.v0(wtb.h5, this.a.H0);
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        this.a.dismiss();
        j05.a1(false, null);
    }

    @Override // kw7
    public final d9d p0(View view, d9d d9dVar) {
        return this.a.V(d9dVar);
    }
}
