// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ v58 c;
    public final /* synthetic */ View d;

    public /* synthetic */ i58(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, v58 v58Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = v58Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        v58 v58Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.x0(v58Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.m0(v58Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.s0(v58Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.t0(v58Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.m0(v58Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.x0(v58Var, view, true);
                break;
        }
    }

    public /* synthetic */ i58(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, v58 v58Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = v58Var;
        this.d = view;
    }
}
