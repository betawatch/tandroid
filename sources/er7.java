// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class er7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ qr7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ er7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, qr7 qr7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = qr7Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        qr7 qr7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.n0(qr7Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.d0(qr7Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.j0(qr7Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.k0(qr7Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.d0(qr7Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.n0(qr7Var, view, true);
                break;
        }
    }

    public /* synthetic */ er7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, qr7 qr7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = qr7Var;
        this.d = view;
    }
}
