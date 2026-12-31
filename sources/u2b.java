// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class u2b extends ProfileActivity {
    public final /* synthetic */ boolean q7;
    public final /* synthetic */ e3b r7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2b(e3b e3bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.r7 = e3bVar;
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
