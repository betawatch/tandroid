// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class m5b extends ProfileActivity {
    public final /* synthetic */ boolean c7;
    public final /* synthetic */ w5b d7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5b(w5b w5bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.d7 = w5bVar;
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
