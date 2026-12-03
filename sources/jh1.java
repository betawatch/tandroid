// default package

import android.os.Bundle;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
