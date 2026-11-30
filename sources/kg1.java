// default package

import android.os.Bundle;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class kg1 extends cv1 {
    public final /* synthetic */ nx0 Kd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg1(Bundle bundle, nx0 nx0Var) {
        super(bundle);
        this.Kd = nx0Var;
    }

    @Override // cv1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nx0 nx0Var = this.Kd;
        nx0Var.X(null);
        nx0Var.show();
    }
}
