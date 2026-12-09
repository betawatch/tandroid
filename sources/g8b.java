// default package

import android.os.Bundle;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class g8b extends kw1 {
    public final /* synthetic */ boolean Vd;
    public final /* synthetic */ p8b Wd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g8b(p8b p8bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Wd = p8bVar;
        this.Vd = z;
    }

    @Override // kw1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.Vd) {
            return;
        }
        this.Wd.show();
    }
}
