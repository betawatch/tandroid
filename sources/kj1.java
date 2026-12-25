// default package

import android.os.Bundle;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class kj1 extends wx1 {
    public final /* synthetic */ h01 ie;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj1(Bundle bundle, h01 h01Var) {
        super(bundle);
        this.ie = h01Var;
    }

    @Override // wx1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        h01 h01Var = this.ie;
        h01Var.U(null);
        h01Var.show();
    }
}
