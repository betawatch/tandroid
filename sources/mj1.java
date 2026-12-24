// default package

import android.os.Bundle;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class mj1 extends yx1 {
    public final /* synthetic */ i01 ie;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj1(Bundle bundle, i01 i01Var) {
        super(bundle);
        this.ie = i01Var;
    }

    @Override // yx1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        i01 i01Var = this.ie;
        i01Var.U(null);
        i01Var.show();
    }
}
