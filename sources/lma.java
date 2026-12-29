// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lma extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final Context getContext() {
        return nm.X(LaunchActivity.N1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getCurrentAccount() {
        return this.currentAccount;
    }

    @Override // org.telegram.ui.ActionBar.e, zx5
    public final Activity getParentActivity() {
        Activity X = nm.X(a.b);
        return X == null ? LaunchActivity.N1 : X;
    }
}
