// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
