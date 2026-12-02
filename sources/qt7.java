// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ du7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ qt7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, du7 du7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = du7Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        du7 du7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.p0(du7Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.f0(du7Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.l0(du7Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.m0(du7Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.f0(du7Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.p0(du7Var, view, true);
                break;
        }
    }

    public /* synthetic */ qt7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, du7 du7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = du7Var;
        this.d = view;
    }
}
