// default package

import android.os.Bundle;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class uh1 extends gw1 {
    public final /* synthetic */ vy0 Yd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh1(Bundle bundle, vy0 vy0Var) {
        super(bundle);
        this.Yd = vy0Var;
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        vy0 vy0Var = this.Yd;
        vy0Var.U(null);
        vy0Var.show();
    }
}
