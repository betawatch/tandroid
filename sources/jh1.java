// default package

import android.os.Bundle;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jh1 extends bw1 {
    public final /* synthetic */ ly0 Vd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh1(Bundle bundle, ly0 ly0Var) {
        super(bundle);
        this.Vd = ly0Var;
    }

    @Override // bw1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ly0 ly0Var = this.Vd;
        ly0Var.U(null);
        ly0Var.show();
    }
}
