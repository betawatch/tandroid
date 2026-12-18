// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ g48 c;
    public final /* synthetic */ View d;

    public /* synthetic */ u38(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, g48 g48Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = g48Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        g48 g48Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.w0(g48Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.m0(g48Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.s0(g48Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.t0(g48Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.m0(g48Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.w0(g48Var, view, true);
                break;
        }
    }

    public /* synthetic */ u38(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, g48 g48Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = g48Var;
        this.d = view;
    }
}
