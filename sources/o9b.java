// default package

import android.os.Bundle;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class o9b extends gw1 {
    public final /* synthetic */ boolean Yd;
    public final /* synthetic */ x9b Zd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o9b(x9b x9bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Zd = x9bVar;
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
