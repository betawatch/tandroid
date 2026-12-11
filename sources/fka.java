// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class fka extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final Context getContext() {
        return am.X(LaunchActivity.I1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getCurrentAccount() {
        return this.currentAccount;
    }

    @Override // org.telegram.ui.ActionBar.e, jw5
    public final Activity getParentActivity() {
        Activity X = am.X(a.b);
        return X == null ? LaunchActivity.I1 : X;
    }
}
