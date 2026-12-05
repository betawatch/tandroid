// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ dw7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ rv7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, dw7 dw7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = dw7Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        dw7 dw7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.p0(dw7Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.f0(dw7Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.l0(dw7Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.m0(dw7Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.f0(dw7Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.p0(dw7Var, view, true);
                break;
        }
    }

    public /* synthetic */ rv7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, dw7 dw7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = dw7Var;
        this.d = view;
    }
}
