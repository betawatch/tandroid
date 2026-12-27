// default package

import android.os.Bundle;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class fj1 extends qx1 {
    public final /* synthetic */ d01 je;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj1(Bundle bundle, d01 d01Var) {
        super(bundle);
        this.je = d01Var;
    }

    @Override // qx1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        d01 d01Var = this.je;
        d01Var.U(null);
        d01Var.show();
    }
}
