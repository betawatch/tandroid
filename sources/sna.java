// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class sna extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final Context getContext() {
        return bm.X(LaunchActivity.L1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getCurrentAccount() {
        return this.currentAccount;
    }

    @Override // org.telegram.ui.ActionBar.e, vx5
    public final Activity getParentActivity() {
        Activity X = bm.X(a.b);
        return X == null ? LaunchActivity.L1 : X;
    }
}
