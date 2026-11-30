// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class i2b extends ProfileActivity {
    public final /* synthetic */ boolean b7;
    public final /* synthetic */ s2b c7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2b(s2b s2bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.c7 = s2bVar;
        this.b7 = z;
    }

    @Override // org.telegram.ui.ProfileActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.b7) {
            return;
        }
        this.c7.show();
    }
}
