// default package

import android.os.Bundle;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class jh1 extends bw1 {
    public final /* synthetic */ ky0 Nd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh1(Bundle bundle, ky0 ky0Var) {
        super(bundle);
        this.Nd = ky0Var;
    }

    @Override // bw1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ky0 ky0Var = this.Nd;
        ky0Var.U(null);
        ky0Var.show();
    }
}
