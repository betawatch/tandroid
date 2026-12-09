// default package

import android.os.Bundle;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class th1 extends kw1 {
    public final /* synthetic */ vy0 Vd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th1(Bundle bundle, vy0 vy0Var) {
        super(bundle);
        this.Vd = vy0Var;
    }

    @Override // kw1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        vy0 vy0Var = this.Vd;
        vy0Var.U(null);
        vy0Var.show();
    }
}
