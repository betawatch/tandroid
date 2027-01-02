// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class js7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ vs7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ js7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, vs7 vs7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = vs7Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        vs7 vs7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.x0(vs7Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.l0(vs7Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.t0(vs7Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.u0(vs7Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.l0(vs7Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.x0(vs7Var, view, true);
                break;
        }
    }

    public /* synthetic */ js7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, vs7 vs7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = vs7Var;
        this.d = view;
    }
}
