// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class kjb extends ProfileActivity {
    public final /* synthetic */ boolean q7;
    public final /* synthetic */ ujb r7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kjb(ujb ujbVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.r7 = ujbVar;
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
