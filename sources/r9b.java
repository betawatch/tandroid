// default package

import android.os.Bundle;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class r9b extends gw1 {
    public final /* synthetic */ boolean Yd;
    public final /* synthetic */ aab Zd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r9b(aab aabVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Zd = aabVar;
        this.Yd = z;
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.Yd) {
            return;
        }
        this.Zd.show();
    }
}
