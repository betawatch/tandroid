// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ px7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ dx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, px7 px7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = px7Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        px7 px7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.p0(px7Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.f0(px7Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.l0(px7Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.m0(px7Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.f0(px7Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.p0(px7Var, view, true);
                break;
        }
    }

    public /* synthetic */ dx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, px7 px7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = px7Var;
        this.d = view;
    }
}
