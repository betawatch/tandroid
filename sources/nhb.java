// default package

import android.os.Bundle;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class nhb extends zw1 {
    public final /* synthetic */ boolean ce;
    public final /* synthetic */ whb de;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nhb(whb whbVar, Bundle bundle, boolean z) {
        super(bundle);
        this.de = whbVar;
        this.ce = z;
    }

    @Override // zw1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.ce) {
            return;
        }
        this.de.show();
    }
}
