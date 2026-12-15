// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;

    public /* synthetic */ tx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (!(view instanceof evb)) {
                    notificationsCustomSettingsActivity.r0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList.size()) {
                        ((yx7) arrayList.get(i)).h = notificationsCustomSettingsActivity.h0();
                    }
                    ((evb) view).b(notificationsCustomSettingsActivity.h0(), ii6.M0(2131748707, "LedColor"), true);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.J;
                if (!(view instanceof wwb)) {
                    notificationsCustomSettingsActivity.r0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((yx7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.i0();
                    }
                    wwb wwbVar = (wwb) view;
                    wwbVar.c(ii6.M0(2131746740, "PopupNotification"), notificationsCustomSettingsActivity.i0(), true, wwbVar.h);
                    break;
                }
                break;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                if (!(view instanceof wwb)) {
                    notificationsCustomSettingsActivity.r0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((yx7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.j0();
                    }
                    wwb wwbVar2 = (wwb) view;
                    wwbVar2.c(ii6.M0(2131747548, "NotificationsImportance"), notificationsCustomSettingsActivity.j0(), true, wwbVar2.h);
                    break;
                }
                break;
        }
    }
}
