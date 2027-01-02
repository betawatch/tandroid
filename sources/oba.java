// default package

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oba extends e {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oba(Bundle bundle, byte b) {
        super(bundle);
        this.a = b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Context getContext() {
        switch (this.a) {
        }
        return pm.X(LaunchActivity.N1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getCurrentAccount() {
        switch (this.a) {
        }
        return this.currentAccount;
    }

    @Override // org.telegram.ui.ActionBar.e, qs5
    public final Activity getParentActivity() {
        switch (this.a) {
            case 0:
                Activity X = pm.X(a.b);
                if (X == null) {
                    break;
                }
                break;
            default:
                Activity X2 = pm.X(a.b);
                if (X2 == null) {
                    break;
                }
                break;
        }
        return LaunchActivity.N1;
    }
}
