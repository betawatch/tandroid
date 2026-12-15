// default package

import android.os.Bundle;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class u9b extends gw1 {
    public final /* synthetic */ boolean Yd;
    public final /* synthetic */ dab Zd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9b(dab dabVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Zd = dabVar;
        this.Yd = z;
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.Yd) {
            return;
        }
        this.Zd.show();
    }
}
