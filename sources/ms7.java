// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ms7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ ys7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ ms7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, ys7 ys7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = ys7Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        ys7 ys7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.o0(ys7Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.e0(ys7Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.k0(ys7Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.l0(ys7Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.e0(ys7Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.o0(ys7Var, view, true);
                break;
        }
    }

    public /* synthetic */ ms7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, ys7 ys7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = ys7Var;
        this.d = view;
    }
}
