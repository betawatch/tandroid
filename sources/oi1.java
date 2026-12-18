// default package

import android.os.Bundle;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class oi1 extends zw1 {
    public final /* synthetic */ jz0 ce;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi1(Bundle bundle, jz0 jz0Var) {
        super(bundle);
        this.ce = jz0Var;
    }

    @Override // zw1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jz0 jz0Var = this.ce;
        jz0Var.T(null);
        jz0Var.show();
    }
}
