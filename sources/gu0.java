// default package

import android.os.Bundle;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gu0 extends bp3 {
    public final /* synthetic */ o M4;
    public final /* synthetic */ iu0 N4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu0(iu0 iu0Var, Bundle bundle, o oVar) {
        super(bundle);
        this.N4 = iu0Var;
        this.M4 = oVar;
    }

    @Override // bp3
    public final boolean l3() {
        return true;
    }

    @Override // bp3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        iu0 iu0Var = this.N4;
        if (iu0Var.W1) {
            return;
        }
        iu0Var.W1 = true;
        this.M4.a("USER_DECLINED", null);
    }
}
