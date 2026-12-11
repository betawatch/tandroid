// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qw7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ cx7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ qw7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, cx7 cx7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = cx7Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        cx7 cx7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.q0(cx7Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.g0(cx7Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.m0(cx7Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.n0(cx7Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.g0(cx7Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.q0(cx7Var, view, true);
                break;
        }
    }

    public /* synthetic */ qw7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, cx7 cx7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = cx7Var;
        this.d = view;
    }
}
