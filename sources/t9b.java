// default package

import android.os.Bundle;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class t9b extends yv1 {
    public final /* synthetic */ boolean je;
    public final /* synthetic */ cab ke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9b(cab cabVar, Bundle bundle, boolean z) {
        super(bundle);
        this.ke = cabVar;
        this.je = z;
    }

    @Override // yv1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.je) {
            return;
        }
        this.ke.show();
    }
}
