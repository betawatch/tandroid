// default package

import android.os.Bundle;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
