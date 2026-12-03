// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class l5b extends ProfileActivity {
    public final /* synthetic */ boolean b7;
    public final /* synthetic */ v5b c7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5b(v5b v5bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.c7 = v5bVar;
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
