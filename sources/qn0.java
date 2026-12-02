// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
