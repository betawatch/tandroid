// default package

import android.os.Bundle;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class mib extends wx1 {
    public final /* synthetic */ boolean ie;
    public final /* synthetic */ vib je;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mib(vib vibVar, Bundle bundle, boolean z) {
        super(bundle);
        this.je = vibVar;
        this.ie = z;
    }

    @Override // wx1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.ie) {
            return;
        }
        this.je.show();
    }
}
