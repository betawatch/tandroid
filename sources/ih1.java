// default package

import android.os.Bundle;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ih1 extends zv1 {
    public final /* synthetic */ my0 Md;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ih1(Bundle bundle, my0 my0Var) {
        super(bundle);
        this.Md = my0Var;
    }

    @Override // zv1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        my0 my0Var = this.Md;
        my0Var.Y(null);
        my0Var.show();
    }
}
