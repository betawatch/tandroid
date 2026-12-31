// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo0 implements te, lx7, g35 {
    public final /* synthetic */ sy0 a;

    public /* synthetic */ mo0(sy0 sy0Var) {
        this.a = sy0Var;
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        return this.a.V(qbgVar);
    }

    @Override // g35
    public final int h() {
        return ave.u0(ave.b5, this.a.K0);
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        this.a.dismiss();
        i15.c1(false, null);
    }
}
