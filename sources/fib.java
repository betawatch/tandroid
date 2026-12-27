// default package

import android.os.Bundle;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class fib extends qx1 {
    public final /* synthetic */ boolean je;
    public final /* synthetic */ oib ke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fib(oib oibVar, Bundle bundle, boolean z) {
        super(bundle);
        this.ke = oibVar;
        this.je = z;
    }

    @Override // qx1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.je) {
            return;
        }
        this.ke.show();
    }
}
