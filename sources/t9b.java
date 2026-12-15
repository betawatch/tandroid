// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class t9b extends ProfileActivity {
    public final /* synthetic */ boolean u7;
    public final /* synthetic */ dab v7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9b(dab dabVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.v7 = dabVar;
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
