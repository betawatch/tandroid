// default package

import android.os.Bundle;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class u4b extends ov1 {
    public final /* synthetic */ boolean Nd;
    public final /* synthetic */ d5b Od;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4b(d5b d5bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Od = d5bVar;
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
