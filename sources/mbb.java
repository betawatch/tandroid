// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class mbb extends ProfileActivity {
    public final /* synthetic */ boolean i7;
    public final /* synthetic */ wbb j7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mbb(wbb wbbVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.j7 = wbbVar;
        this.i7 = z;
    }

    @Override // org.telegram.ui.ProfileActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.i7) {
            return;
        }
        this.j7.show();
    }
}
