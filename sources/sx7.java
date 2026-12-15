// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;

    public /* synthetic */ sx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (!(view instanceof cvb)) {
                    notificationsCustomSettingsActivity.r0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList.size()) {
                        ((xx7) arrayList.get(i)).h = notificationsCustomSettingsActivity.h0();
                    }
                    ((cvb) view).b(notificationsCustomSettingsActivity.h0(), hi6.M0(2131748707, "LedColor"), true);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.J;
                if (!(view instanceof uwb)) {
                    notificationsCustomSettingsActivity.r0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((xx7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.i0();
                    }
                    uwb uwbVar = (uwb) view;
                    uwbVar.c(hi6.M0(2131746740, "PopupNotification"), notificationsCustomSettingsActivity.i0(), true, uwbVar.h);
                    break;
                }
                break;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                if (!(view instanceof uwb)) {
                    notificationsCustomSettingsActivity.r0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((xx7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.j0();
                    }
                    uwb uwbVar2 = (uwb) view;
                    uwbVar2.c(hi6.M0(2131747548, "NotificationsImportance"), notificationsCustomSettingsActivity.j0(), true, uwbVar2.h);
                    break;
                }
                break;
        }
    }
}
