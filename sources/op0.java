// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class op0 implements ve, s78, ba5 {
    public final /* synthetic */ d01 a;

    public /* synthetic */ op0(d01 d01Var) {
        this.a = d01Var;
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        return this.a.V(w9fVar);
    }

    @Override // ba5
    public final int c() {
        return ord.u0(ord.b5, this.a.K0);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        this.a.dismiss();
        b85.c1(false, null);
    }
}
