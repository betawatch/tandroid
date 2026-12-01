// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class s4b extends ProfileActivity {
    public final /* synthetic */ boolean b7;
    public final /* synthetic */ c5b c7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4b(c5b c5bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.c7 = c5bVar;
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
