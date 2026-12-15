// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ola extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final Context getContext() {
        return bm.X(LaunchActivity.I1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getCurrentAccount() {
        return this.currentAccount;
    }

    @Override // org.telegram.ui.ActionBar.e, fx5
    public final Activity getParentActivity() {
        Activity X = bm.X(a.b);
        return X == null ? LaunchActivity.I1 : X;
    }
}
