// default package

import android.os.Bundle;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class gj1 extends rx1 {
    public final /* synthetic */ d01 je;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj1(Bundle bundle, d01 d01Var) {
        super(bundle);
        this.je = d01Var;
    }

    @Override // rx1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        d01 d01Var = this.je;
        d01Var.U(null);
        d01Var.show();
    }
}
