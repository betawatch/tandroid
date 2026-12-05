// default package

import android.os.Bundle;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class b7b extends bw1 {
    public final /* synthetic */ boolean Vd;
    public final /* synthetic */ k7b Wd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7b(k7b k7bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Wd = k7bVar;
        this.Vd = z;
    }

    @Override // bw1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.Vd) {
            return;
        }
        this.Wd.show();
    }
}
