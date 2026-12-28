// default package

import android.os.Bundle;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bu0 extends zm3 {
    public final /* synthetic */ p M4;
    public final /* synthetic */ du0 N4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu0(du0 du0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.N4 = du0Var;
        this.M4 = pVar;
    }

    @Override // zm3
    public final boolean l3() {
        return true;
    }

    @Override // zm3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        du0 du0Var = this.N4;
        if (du0Var.W1) {
            return;
        }
        du0Var.W1 = true;
        this.M4.a("USER_DECLINED", null);
    }
}
