// default package

import android.os.Bundle;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fv0 extends eq3 {
    public final /* synthetic */ o M4;
    public final /* synthetic */ hv0 N4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv0(hv0 hv0Var, Bundle bundle, o oVar) {
        super(bundle);
        this.N4 = hv0Var;
        this.M4 = oVar;
    }

    @Override // eq3
    public final boolean l3() {
        return true;
    }

    @Override // eq3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        hv0 hv0Var = this.N4;
        if (hv0Var.W1) {
            return;
        }
        hv0Var.W1 = true;
        this.M4.a("USER_DECLINED", null);
    }
}
