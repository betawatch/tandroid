// default package

import android.os.Bundle;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
