// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;

    public /* synthetic */ fx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (!(view instanceof mtb)) {
                    notificationsCustomSettingsActivity.q0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList.size()) {
                        ((kx7) arrayList.get(i)).h = notificationsCustomSettingsActivity.g0();
                    }
                    ((mtb) view).b(notificationsCustomSettingsActivity.g0(), kh6.M0(2131748724, "LedColor"), true);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.J;
                if (!(view instanceof evb)) {
                    notificationsCustomSettingsActivity.q0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((kx7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.h0();
                    }
                    evb evbVar = (evb) view;
                    evbVar.c(kh6.M0(2131746764, "PopupNotification"), notificationsCustomSettingsActivity.h0(), true, evbVar.h);
                    break;
                }
                break;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                if (!(view instanceof evb)) {
                    notificationsCustomSettingsActivity.q0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((kx7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.i0();
                    }
                    evb evbVar2 = (evb) view;
                    evbVar2.c(kh6.M0(2131747572, "NotificationsImportance"), notificationsCustomSettingsActivity.i0(), true, evbVar2.h);
                    break;
                }
                break;
        }
    }
}
