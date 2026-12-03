// default package

import android.os.Bundle;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class it0 extends sl3 {
    public final /* synthetic */ p J4;
    public final /* synthetic */ kt0 K4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it0(kt0 kt0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.K4 = kt0Var;
        this.J4 = pVar;
    }

    @Override // sl3
    public final boolean e3() {
        return true;
    }

    @Override // sl3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        kt0 kt0Var = this.K4;
        if (kt0Var.T1) {
            return;
        }
        kt0Var.T1 = true;
        this.J4.a("USER_DECLINED", null);
    }
}
