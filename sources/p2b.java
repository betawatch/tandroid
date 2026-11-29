// default package

import android.os.Bundle;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class p2b extends zv1 {
    public final /* synthetic */ boolean Md;
    public final /* synthetic */ y2b Nd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2b(y2b y2bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Nd = y2bVar;
        this.Md = z;
    }

    @Override // zv1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.Md) {
            return;
        }
        this.Nd.show();
    }
}
