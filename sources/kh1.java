// default package

import android.os.Bundle;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class kh1 extends cw1 {
    public final /* synthetic */ ly0 Qd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kh1(Bundle bundle, ly0 ly0Var) {
        super(bundle);
        this.Qd = ly0Var;
    }

    @Override // cw1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ly0 ly0Var = this.Qd;
        ly0Var.U(null);
        ly0Var.show();
    }
}
