// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;

    public /* synthetic */ rt7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (!(view instanceof bqb)) {
                    notificationsCustomSettingsActivity.p0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList.size()) {
                        ((xt7) arrayList.get(i)).h = notificationsCustomSettingsActivity.f0();
                    }
                    ((bqb) view).b(notificationsCustomSettingsActivity.f0(), ve6.M0(2131748735, "LedColor"), true);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.J;
                if (!(view instanceof trb)) {
                    notificationsCustomSettingsActivity.p0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((xt7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.g0();
                    }
                    trb trbVar = (trb) view;
                    trbVar.c(ve6.M0(2131746817, "PopupNotification"), notificationsCustomSettingsActivity.g0(), true, trbVar.h);
                    break;
                }
                break;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                if (!(view instanceof trb)) {
                    notificationsCustomSettingsActivity.p0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((xt7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.h0();
                    }
                    trb trbVar2 = (trb) view;
                    trbVar2.c(ve6.M0(2131747625, "NotificationsImportance"), notificationsCustomSettingsActivity.h0(), true, trbVar2.h);
                    break;
                }
                break;
        }
    }
}
