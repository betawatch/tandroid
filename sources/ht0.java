// default package

import android.os.Bundle;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ht0 extends rl3 {
    public final /* synthetic */ p I4;
    public final /* synthetic */ jt0 J4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht0(jt0 jt0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.J4 = jt0Var;
        this.I4 = pVar;
    }

    @Override // rl3
    public final boolean e3() {
        return true;
    }

    @Override // rl3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jt0 jt0Var = this.J4;
        if (jt0Var.T1) {
            return;
        }
        jt0Var.T1 = true;
        this.I4.a("USER_DECLINED", null);
    }
}
