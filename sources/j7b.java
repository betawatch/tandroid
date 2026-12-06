// default package

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class j7b extends ProfileActivity {
    public final /* synthetic */ boolean u7;
    public final /* synthetic */ t7b v7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7b(t7b t7bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.v7 = t7bVar;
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
