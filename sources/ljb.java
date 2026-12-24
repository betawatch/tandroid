// default package

import android.os.Bundle;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ljb extends yx1 {
    public final /* synthetic */ boolean ie;
    public final /* synthetic */ ujb je;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ljb(ujb ujbVar, Bundle bundle, boolean z) {
        super(bundle);
        this.je = ujbVar;
        this.ie = z;
    }

    @Override // yx1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.ie) {
            return;
        }
        this.je.show();
    }
}
