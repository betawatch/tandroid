// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ cy7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ qx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, cy7 cy7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = cy7Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        cy7 cy7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.q0(cy7Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.g0(cy7Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.m0(cy7Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.n0(cy7Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.g0(cy7Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.q0(cy7Var, view, true);
                break;
        }
    }

    public /* synthetic */ qx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, cy7 cy7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = cy7Var;
        this.d = view;
    }
}
