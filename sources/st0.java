// default package

import android.os.Bundle;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class st0 extends bm3 {
    public final /* synthetic */ p J4;
    public final /* synthetic */ ut0 K4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st0(ut0 ut0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.K4 = ut0Var;
        this.J4 = pVar;
    }

    @Override // bm3
    public final boolean d3() {
        return true;
    }

    @Override // bm3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ut0 ut0Var = this.K4;
        if (ut0Var.T1) {
            return;
        }
        ut0Var.T1 = true;
        this.J4.a("USER_DECLINED", null);
    }
}
