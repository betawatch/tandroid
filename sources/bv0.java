// default package

import android.os.Bundle;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bv0 extends zp3 {
    public final /* synthetic */ o M4;
    public final /* synthetic */ dv0 N4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv0(dv0 dv0Var, Bundle bundle, o oVar) {
        super(bundle);
        this.N4 = dv0Var;
        this.M4 = oVar;
    }

    @Override // zp3
    public final boolean l3() {
        return true;
    }

    @Override // zp3, org.telegram.ui.ActionBar.e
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
