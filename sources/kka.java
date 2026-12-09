// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kka extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final Context getContext() {
        return bm.X(LaunchActivity.H1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getCurrentAccount() {
        return this.currentAccount;
    }

    @Override // org.telegram.ui.ActionBar.e, lw5
    public final Activity getParentActivity() {
        Activity X = bm.X(a.b);
        return X == null ? LaunchActivity.H1 : X;
    }
}
