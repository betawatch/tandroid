// default package

import android.os.Bundle;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
