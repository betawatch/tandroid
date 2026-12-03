// default package

import android.os.Bundle;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class m5b extends bw1 {
    public final /* synthetic */ boolean Nd;
    public final /* synthetic */ v5b Od;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5b(v5b v5bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Od = v5bVar;
        this.Nd = z;
    }

    @Override // bw1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.Nd) {
            return;
        }
        this.Od.show();
    }
}
