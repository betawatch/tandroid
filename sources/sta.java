// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sta extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final Context getContext() {
        return cm.X(LaunchActivity.L1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getCurrentAccount() {
        return this.currentAccount;
    }

    @Override // org.telegram.ui.ActionBar.e, n26
    public final Activity getParentActivity() {
        Activity X = cm.X(a.b);
        return X == null ? LaunchActivity.L1 : X;
    }
}
