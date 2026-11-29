// default package

import android.os.Bundle;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kt0 extends bl3 {
    public final /* synthetic */ p I4;
    public final /* synthetic */ mt0 J4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt0(mt0 mt0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.J4 = mt0Var;
        this.I4 = pVar;
    }

    @Override // bl3
    public final boolean e3() {
        return true;
    }

    @Override // bl3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        mt0 mt0Var = this.J4;
        if (mt0Var.X1) {
            return;
        }
        mt0Var.X1 = true;
        this.I4.a("USER_DECLINED", null);
    }
}
