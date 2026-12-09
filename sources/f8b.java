// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class f8b extends ProfileActivity {
    public final /* synthetic */ boolean u7;
    public final /* synthetic */ p8b v7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8b(p8b p8bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.v7 = p8bVar;
        this.u7 = z;
    }

    @Override // org.telegram.ui.ProfileActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.u7) {
            return;
        }
        this.v7.show();
    }
}
