// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ dy7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ rx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, dy7 dy7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = dy7Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        dy7 dy7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.q0(dy7Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.g0(dy7Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.m0(dy7Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.n0(dy7Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.g0(dy7Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.q0(dy7Var, view, true);
                break;
        }
    }

    public /* synthetic */ rx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, dy7 dy7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = dy7Var;
        this.d = view;
    }
}
