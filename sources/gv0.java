// default package

import android.os.Bundle;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gv0 extends gq3 {
    public final /* synthetic */ o M4;
    public final /* synthetic */ iv0 N4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gv0(iv0 iv0Var, Bundle bundle, o oVar) {
        super(bundle);
        this.N4 = iv0Var;
        this.M4 = oVar;
    }

    @Override // gq3
    public final boolean l3() {
        return true;
    }

    @Override // gq3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        iv0 iv0Var = this.N4;
        if (iv0Var.W1) {
            return;
        }
        iv0Var.W1 = true;
        this.M4.a("USER_DECLINED", null);
    }
}
