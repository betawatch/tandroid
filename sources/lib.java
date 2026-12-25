// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class lib extends ProfileActivity {
    public final /* synthetic */ boolean q7;
    public final /* synthetic */ vib r7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lib(vib vibVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.r7 = vibVar;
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
