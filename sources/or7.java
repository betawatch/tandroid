// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class or7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ bs7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ or7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, bs7 bs7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = bs7Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        bs7 bs7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.p0(bs7Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.f0(bs7Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.l0(bs7Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.m0(bs7Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.f0(bs7Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.p0(bs7Var, view, true);
                break;
        }
    }

    public /* synthetic */ or7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, bs7 bs7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = bs7Var;
        this.d = view;
    }
}
