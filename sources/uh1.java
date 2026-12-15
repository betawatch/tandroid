// default package

import android.os.Bundle;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
