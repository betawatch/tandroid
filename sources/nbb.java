// default package

import android.os.Bundle;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class nbb extends zv1 {
    public final /* synthetic */ boolean be;
    public final /* synthetic */ wbb ce;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nbb(wbb wbbVar, Bundle bundle, boolean z) {
        super(bundle);
        this.ce = wbbVar;
        this.be = z;
    }

    @Override // zv1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.be) {
            return;
        }
        this.ce.show();
    }
}
