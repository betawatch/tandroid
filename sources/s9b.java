// default package

import android.os.Bundle;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class s9b extends gw1 {
    public final /* synthetic */ boolean Yd;
    public final /* synthetic */ bab Zd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s9b(bab babVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Zd = babVar;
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
