// default package

import android.os.Bundle;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class b8b extends hw1 {
    public final /* synthetic */ boolean Zd;
    public final /* synthetic */ k8b ae;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8b(k8b k8bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.ae = k8bVar;
        this.Zd = z;
    }

    @Override // hw1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.Zd) {
            return;
        }
        this.ae.show();
    }
}
