// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co0 implements vd, yz7, l45 {
    public final /* synthetic */ vy0 a;

    public /* synthetic */ co0(vy0 vy0Var) {
        this.a = vy0Var;
    }

    @Override // l45
    public final int h() {
        return gyb.u0(gyb.b5, this.a.H0);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        this.a.dismiss();
        w25.a1(false, null);
    }

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        return this.a.V(rddVar);
    }
}
