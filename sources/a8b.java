// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class a8b extends ProfileActivity {
    public final /* synthetic */ boolean u7;
    public final /* synthetic */ k8b v7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8b(k8b k8bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.v7 = k8bVar;
        this.u7 = z;
    }

    @Override // org.telegram.ui.ProfileActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.u7) {
            return;
        }
        this.v7.show();
    }
}
