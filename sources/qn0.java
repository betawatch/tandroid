// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn0 implements md, lw7, b25 {
    public final /* synthetic */ ky0 a;

    public /* synthetic */ qn0(ky0 ky0Var) {
        this.a = ky0Var;
    }

    @Override // b25
    public final int g() {
        return xtb.v0(xtb.h5, this.a.H0);
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        this.a.dismiss();
        k05.a1(false, null);
    }

    @Override // lw7
    public final e9d p0(View view, e9d e9dVar) {
        return this.a.V(e9dVar);
    }
}
