// default package

import android.os.Bundle;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ejb extends rx1 {
    public final /* synthetic */ boolean je;
    public final /* synthetic */ njb ke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ejb(njb njbVar, Bundle bundle, boolean z) {
        super(bundle);
        this.ke = njbVar;
        this.je = z;
    }

    @Override // rx1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.je) {
            return;
        }
        this.ke.show();
    }
}
