// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class a7b extends ProfileActivity {
    public final /* synthetic */ boolean c7;
    public final /* synthetic */ k7b d7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7b(k7b k7bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.d7 = k7bVar;
        this.c7 = z;
    }

    @Override // org.telegram.ui.ProfileActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.c7) {
            return;
        }
        this.d7.show();
    }
}
