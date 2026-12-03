// default package

import android.os.Bundle;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class it0 extends sl3 {
    public final /* synthetic */ p I4;
    public final /* synthetic */ kt0 J4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it0(kt0 kt0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.J4 = kt0Var;
        this.I4 = pVar;
    }

    @Override // sl3
    public final boolean e3() {
        return true;
    }

    @Override // sl3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        kt0 kt0Var = this.J4;
        if (kt0Var.T1) {
            return;
        }
        kt0Var.T1 = true;
        this.I4.a("USER_DECLINED", null);
    }
}
