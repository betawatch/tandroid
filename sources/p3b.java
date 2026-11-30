// default package

import android.os.Bundle;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p3b extends cv1 {
    public final /* synthetic */ boolean Nd;
    public final /* synthetic */ y3b Od;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3b(y3b y3bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Od = y3bVar;
        this.Nd = z;
    }

    @Override // cv1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.Nd) {
            return;
        }
        this.Od.show();
    }
}
