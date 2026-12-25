// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp0 implements we, a78, fa5 {
    public final /* synthetic */ h01 a;

    public /* synthetic */ rp0(h01 h01Var) {
        this.a = h01Var;
    }

    @Override // fa5
    public final int i() {
        return d7c.u0(d7c.b5, this.a.K0);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        this.a.dismiss();
        e85.c1(false, null);
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        return this.a.V(ipdVar);
    }
}
