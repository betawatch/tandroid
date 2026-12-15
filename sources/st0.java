// default package

import android.os.Bundle;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class st0 extends om3 {
    public final /* synthetic */ p J4;
    public final /* synthetic */ ut0 K4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st0(ut0 ut0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.K4 = ut0Var;
        this.J4 = pVar;
    }

    @Override // om3
    public final boolean e3() {
        return true;
    }

    @Override // om3, org.telegram.ui.ActionBar.e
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
