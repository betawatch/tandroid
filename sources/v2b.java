// default package

import android.os.Bundle;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class v2b extends wu1 {
    public final /* synthetic */ boolean je;
    public final /* synthetic */ e3b ke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2b(e3b e3bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.ke = e3bVar;
        this.je = z;
    }

    @Override // wu1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.je) {
            return;
        }
        this.ke.show();
    }
}
