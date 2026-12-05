// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn0 implements nd, ux7, k25 {
    public final /* synthetic */ ly0 a;

    public /* synthetic */ rn0(ly0 ly0Var) {
        this.a = ly0Var;
    }

    @Override // ux7
    public final tad A0(View view, tad tadVar) {
        return this.a.V(tadVar);
    }

    @Override // k25
    public final int g() {
        return lvb.v0(lvb.h5, this.a.H0);
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        this.a.dismiss();
        t05.a1(false, null);
    }
}
