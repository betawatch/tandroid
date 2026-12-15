// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co0 implements vd, wz7, j45 {
    public final /* synthetic */ vy0 a;

    public /* synthetic */ co0(vy0 vy0Var) {
        this.a = vy0Var;
    }

    @Override // j45
    public final int h() {
        return eyb.u0(eyb.b5, this.a.H0);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        this.a.dismiss();
        u25.a1(false, null);
    }

    @Override // wz7
    public final pdd r1(View view, pdd pddVar) {
        return this.a.V(pddVar);
    }
}
