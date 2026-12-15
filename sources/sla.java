// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sla extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final Context getContext() {
        return bm.X(LaunchActivity.I1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getCurrentAccount() {
        return this.currentAccount;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        Activity X = bm.X(a.b);
        return X == null ? LaunchActivity.I1 : X;
    }
}
