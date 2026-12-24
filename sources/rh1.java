// default package

import android.os.Bundle;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class rh1 extends zv1 {
    public final /* synthetic */ ry0 be;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh1(Bundle bundle, ry0 ry0Var) {
        super(bundle);
        this.be = ry0Var;
    }

    @Override // zv1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ry0 ry0Var = this.be;
        ry0Var.U(null);
        ry0Var.show();
    }
}
