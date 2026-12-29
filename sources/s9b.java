// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class s9b extends ProfileActivity {
    public final /* synthetic */ boolean q7;
    public final /* synthetic */ cab r7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s9b(cab cabVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.r7 = cabVar;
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
