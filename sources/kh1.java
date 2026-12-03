// default package

import android.os.Bundle;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
