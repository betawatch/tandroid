// default package

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ tu7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ gu7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, tu7 tu7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = tu7Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        tu7 tu7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.p0(tu7Var, view, false);
                break;
            case 1:
                notificationsCustomSettingsActivity.f0(tu7Var, view);
                break;
            case 2:
                notificationsCustomSettingsActivity.l0(tu7Var, view);
                break;
            case 3:
                notificationsCustomSettingsActivity.m0(tu7Var, view);
                break;
            case 4:
                notificationsCustomSettingsActivity.f0(tu7Var, view);
                break;
            default:
                notificationsCustomSettingsActivity.p0(tu7Var, view, true);
                break;
        }
    }

    public /* synthetic */ gu7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, tu7 tu7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = tu7Var;
        this.d = view;
    }
}
