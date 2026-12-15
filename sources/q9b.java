// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class q9b extends ProfileActivity {
    public final /* synthetic */ boolean u7;
    public final /* synthetic */ aab v7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9b(aab aabVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.v7 = aabVar;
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
