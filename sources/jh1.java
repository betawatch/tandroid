// default package

import android.os.Bundle;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jh1 extends bw1 {
    public final /* synthetic */ ky0 Nd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh1(Bundle bundle, ky0 ky0Var) {
        super(bundle);
        this.Nd = ky0Var;
    }

    @Override // bw1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ky0 ky0Var = this.Nd;
        ky0Var.U(null);
        ky0Var.show();
    }
}
