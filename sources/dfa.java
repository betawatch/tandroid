// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dfa extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final Context getContext() {
        return hm.W(LaunchActivity.H1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getCurrentAccount() {
        return this.currentAccount;
    }

    @Override // org.telegram.ui.ActionBar.e, ts5
    public final Activity getParentActivity() {
        Activity W = hm.W(a.b);
        return W == null ? LaunchActivity.H1 : W;
    }
}
