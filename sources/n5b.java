// default package

import android.os.Bundle;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class n5b extends cw1 {
    public final /* synthetic */ boolean Qd;
    public final /* synthetic */ w5b Rd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5b(w5b w5bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Rd = w5bVar;
        this.Qd = z;
    }

    @Override // cw1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.Qd) {
            return;
        }
        this.Rd.show();
    }
}
