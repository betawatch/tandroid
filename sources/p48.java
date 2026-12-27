// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ c58 c;
    public final /* synthetic */ View d;

    public /* synthetic */ p48(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, c58 c58Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = c58Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        c58 c58Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.x0(c58Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.n0(c58Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.t0(c58Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.u0(c58Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.n0(c58Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.x0(c58Var, view, true);
                break;
        }
    }

    public /* synthetic */ p48(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, c58 c58Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = c58Var;
        this.d = view;
    }
}
