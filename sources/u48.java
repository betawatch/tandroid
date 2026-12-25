// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class u48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ h58 c;
    public final /* synthetic */ View d;

    public /* synthetic */ u48(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, h58 h58Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = h58Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        h58 h58Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.x0(h58Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.m0(h58Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.s0(h58Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.t0(h58Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.m0(h58Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.x0(h58Var, view, true);
                break;
        }
    }

    public /* synthetic */ u48(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, h58 h58Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = h58Var;
        this.d = view;
    }
}
