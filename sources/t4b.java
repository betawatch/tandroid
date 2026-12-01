// default package

import android.os.Bundle;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class t4b extends ov1 {
    public final /* synthetic */ boolean Nd;
    public final /* synthetic */ c5b Od;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4b(c5b c5bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Od = c5bVar;
        this.Nd = z;
    }

    @Override // ov1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.Nd) {
            return;
        }
        this.Od.show();
    }
}
