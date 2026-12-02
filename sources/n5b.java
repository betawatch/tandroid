// default package

import android.os.Bundle;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
