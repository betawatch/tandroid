// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ez7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ qz7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ ez7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, qz7 qz7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = qz7Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        qz7 qz7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.x0(qz7Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.n0(qz7Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.t0(qz7Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.u0(qz7Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.n0(qz7Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.x0(qz7Var, view, true);
                break;
        }
    }

    public /* synthetic */ ez7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, qz7 qz7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = qz7Var;
        this.d = view;
    }
}
