// default package

import android.os.Bundle;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ot0 extends om3 {
    public final /* synthetic */ p J4;
    public final /* synthetic */ qt0 K4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ot0(qt0 qt0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.K4 = qt0Var;
        this.J4 = pVar;
    }

    @Override // om3
    public final boolean e3() {
        return true;
    }

    @Override // om3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        qt0 qt0Var = this.K4;
        if (qt0Var.T1) {
            return;
        }
        qt0Var.T1 = true;
        this.J4.a("USER_DECLINED", null);
    }
}
