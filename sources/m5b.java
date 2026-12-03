// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
