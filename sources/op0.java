// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class op0 implements ve, v68, aa5 {
    public final /* synthetic */ d01 a;

    public /* synthetic */ op0(d01 d01Var) {
        this.a = d01Var;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        return this.a.V(h8fVar);
    }

    @Override // aa5
    public final int h() {
        return fqd.u0(fqd.b5, this.a.K0);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        this.a.dismiss();
        a85.c1(false, null);
    }
}
