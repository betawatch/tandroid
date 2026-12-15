// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ fy7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ tx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, fy7 fy7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = fy7Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        fy7 fy7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.q0(fy7Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.g0(fy7Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.m0(fy7Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.n0(fy7Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.g0(fy7Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.q0(fy7Var, view, true);
                break;
        }
    }

    public /* synthetic */ tx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, fy7 fy7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = fy7Var;
        this.d = view;
    }
}
