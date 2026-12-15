// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class r9b extends ProfileActivity {
    public final /* synthetic */ boolean u7;
    public final /* synthetic */ bab v7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r9b(bab babVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.v7 = babVar;
        this.u7 = z;
    }

    @Override // org.telegram.ui.ProfileActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.u7) {
            return;
        }
        this.v7.show();
    }
}
