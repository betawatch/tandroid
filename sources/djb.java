// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class djb extends ProfileActivity {
    public final /* synthetic */ boolean q7;
    public final /* synthetic */ njb r7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public djb(njb njbVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.r7 = njbVar;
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
