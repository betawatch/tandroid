// default package

import android.os.Bundle;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bv0 extends yp3 {
    public final /* synthetic */ o M4;
    public final /* synthetic */ dv0 N4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv0(dv0 dv0Var, Bundle bundle, o oVar) {
        super(bundle);
        this.N4 = dv0Var;
        this.M4 = oVar;
    }

    @Override // yp3
    public final boolean l3() {
        return true;
    }

    @Override // yp3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv0 dv0Var = this.N4;
        if (dv0Var.W1) {
            return;
        }
        dv0Var.W1 = true;
        this.M4.a("USER_DECLINED", null);
    }
}
