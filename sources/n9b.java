// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class n9b extends ProfileActivity {
    public final /* synthetic */ boolean u7;
    public final /* synthetic */ x9b v7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9b(x9b x9bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.v7 = x9bVar;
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
