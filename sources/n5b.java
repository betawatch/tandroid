// default package

import android.os.Bundle;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class n5b extends bw1 {
    public final /* synthetic */ boolean Nd;
    public final /* synthetic */ w5b Od;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5b(w5b w5bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Od = w5bVar;
        this.Nd = z;
    }

    @Override // bw1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.Nd) {
            return;
        }
        this.Od.show();
    }
}
