// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class bua extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final Context getContext() {
        return an.X(LaunchActivity.N1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getCurrentAccount() {
        return this.currentAccount;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        Activity X = an.X(a.b);
        return X == null ? LaunchActivity.N1 : X;
    }
}
