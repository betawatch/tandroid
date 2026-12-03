// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ su7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ fu7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, su7 su7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = su7Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        su7 su7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.p0(su7Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.f0(su7Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.l0(su7Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.m0(su7Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.f0(su7Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.p0(su7Var, view, true);
                break;
        }
    }

    public /* synthetic */ fu7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, su7 su7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = su7Var;
        this.d = view;
    }
}
