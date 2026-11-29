// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;

    public /* synthetic */ qr7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = view;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        View view = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = notificationsCustomSettingsActivity.J;
                if (!(view instanceof znb)) {
                    notificationsCustomSettingsActivity.q0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList.size()) {
                        ((wr7) arrayList.get(i)).h = notificationsCustomSettingsActivity.g0();
                    }
                    ((znb) view).b(notificationsCustomSettingsActivity.g0(), nd6.M0(2131748711, "LedColor"), true);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.J;
                if (!(view instanceof rpb)) {
                    notificationsCustomSettingsActivity.q0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((wr7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.h0();
                    }
                    rpb rpbVar = (rpb) view;
                    rpbVar.c(nd6.M0(2131746793, "PopupNotification"), notificationsCustomSettingsActivity.h0(), true, rpbVar.h);
                    break;
                }
                break;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                if (!(view instanceof rpb)) {
                    notificationsCustomSettingsActivity.q0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((wr7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.i0();
                    }
                    rpb rpbVar2 = (rpb) view;
                    rpbVar2.c(nd6.M0(2131747601, "NotificationsImportance"), notificationsCustomSettingsActivity.i0(), true, rpbVar2.h);
                    break;
                }
                break;
        }
    }
}
