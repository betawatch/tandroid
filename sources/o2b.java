// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class o2b extends ProfileActivity {
    public final /* synthetic */ boolean g7;
    public final /* synthetic */ y2b h7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2b(y2b y2bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.h7 = y2bVar;
        this.g7 = z;
    }

    @Override // org.telegram.ui.ProfileActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.g7) {
            return;
        }
        this.h7.show();
    }
}
