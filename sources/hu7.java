// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;

    public /* synthetic */ hu7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (!(view instanceof vqb)) {
                    notificationsCustomSettingsActivity.q0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList.size()) {
                        ((nu7) arrayList.get(i)).h = notificationsCustomSettingsActivity.g0();
                    }
                    ((vqb) view).b(notificationsCustomSettingsActivity.g0(), of6.M0(2131748732, "LedColor"), true);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.J;
                if (!(view instanceof nsb)) {
                    notificationsCustomSettingsActivity.q0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((nu7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.h0();
                    }
                    nsb nsbVar = (nsb) view;
                    nsbVar.c(of6.M0(2131746812, "PopupNotification"), notificationsCustomSettingsActivity.h0(), true, nsbVar.h);
                    break;
                }
                break;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                if (!(view instanceof nsb)) {
                    notificationsCustomSettingsActivity.q0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((nu7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.i0();
                    }
                    nsb nsbVar2 = (nsb) view;
                    nsbVar2.c(of6.M0(2131747620, "NotificationsImportance"), notificationsCustomSettingsActivity.i0(), true, nsbVar2.h);
                    break;
                }
                break;
        }
    }
}
