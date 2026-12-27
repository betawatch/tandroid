// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class eib extends ProfileActivity {
    public final /* synthetic */ boolean q7;
    public final /* synthetic */ oib r7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eib(oib oibVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.r7 = oibVar;
        this.q7 = z;
    }

    @Override // org.telegram.ui.ProfileActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.q7) {
            return;
        }
        this.r7.show();
    }
}
