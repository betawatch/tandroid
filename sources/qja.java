// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class qja extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final Context getContext() {
        return ul.X(LaunchActivity.H1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getCurrentAccount() {
        return this.currentAccount;
    }

    @Override // org.telegram.ui.ActionBar.e, hv5
    public final Activity getParentActivity() {
        Activity X = ul.X(a.b);
        return X == null ? LaunchActivity.H1 : X;
    }
}
