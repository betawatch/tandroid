// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class m5b extends ProfileActivity {
    public final /* synthetic */ boolean b7;
    public final /* synthetic */ w5b c7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5b(w5b w5bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.c7 = w5bVar;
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
