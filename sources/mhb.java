// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mhb extends ProfileActivity {
    public final /* synthetic */ boolean x7;
    public final /* synthetic */ whb y7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mhb(whb whbVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.y7 = whbVar;
        this.x7 = z;
    }

    @Override // org.telegram.ui.ProfileActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.x7) {
            return;
        }
        this.y7.show();
    }
}
