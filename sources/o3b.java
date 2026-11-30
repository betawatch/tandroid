// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class o3b extends ProfileActivity {
    public final /* synthetic */ boolean b7;
    public final /* synthetic */ y3b c7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3b(y3b y3bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.c7 = y3bVar;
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
