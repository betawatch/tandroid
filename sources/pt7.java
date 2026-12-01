// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ cu7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ pt7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, cu7 cu7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = cu7Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        cu7 cu7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.o0(cu7Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.e0(cu7Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.k0(cu7Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.l0(cu7Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.e0(cu7Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.o0(cu7Var, view, true);
                break;
        }
    }

    public /* synthetic */ pt7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, cu7 cu7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = cu7Var;
        this.d = view;
    }
}
