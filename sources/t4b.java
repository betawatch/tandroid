// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class t4b extends ProfileActivity {
    public final /* synthetic */ boolean b7;
    public final /* synthetic */ d5b c7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4b(d5b d5bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.c7 = d5bVar;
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
