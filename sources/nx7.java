// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ zx7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ nx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, zx7 zx7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = zx7Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        zx7 zx7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.q0(zx7Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.g0(zx7Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.m0(zx7Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.n0(zx7Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.g0(zx7Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.q0(zx7Var, view, true);
                break;
        }
    }

    public /* synthetic */ nx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, zx7 zx7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = zx7Var;
        this.d = view;
    }
}
