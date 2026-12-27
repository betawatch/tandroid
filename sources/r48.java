// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;

    public /* synthetic */ r48(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                ArrayList arrayList = notificationsCustomSettingsActivity.M;
                if (!(view instanceof end)) {
                    notificationsCustomSettingsActivity.y0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList.size()) {
                        ((x48) arrayList.get(i)).h = notificationsCustomSettingsActivity.o0();
                    }
                    ((end) view).b(notificationsCustomSettingsActivity.o0(), oo6.M0(2131748628, "LedColor"), true);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.M;
                if (!(view instanceof wod)) {
                    notificationsCustomSettingsActivity.y0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((x48) arrayList2.get(i)).f = notificationsCustomSettingsActivity.p0();
                    }
                    wod wodVar = (wod) view;
                    wodVar.c(oo6.M0(2131746662, "PopupNotification"), notificationsCustomSettingsActivity.p0(), true, wodVar.h);
                    break;
                }
                break;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.M;
                if (!(view instanceof wod)) {
                    notificationsCustomSettingsActivity.y0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((x48) arrayList3.get(i)).f = notificationsCustomSettingsActivity.q0();
                    }
                    wod wodVar2 = (wod) view;
                    wodVar2.c(oo6.M0(2131747471, "NotificationsImportance"), notificationsCustomSettingsActivity.q0(), true, wodVar2.h);
                    break;
                }
                break;
        }
    }
}
