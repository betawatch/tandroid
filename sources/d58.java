// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ q58 c;
    public final /* synthetic */ View d;

    public /* synthetic */ d58(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, q58 q58Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = q58Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        q58 q58Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.x0(q58Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.n0(q58Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.t0(q58Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.u0(q58Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.n0(q58Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.x0(q58Var, view, true);
                break;
        }
    }

    public /* synthetic */ d58(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, q58 q58Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = q58Var;
        this.d = view;
    }
}
