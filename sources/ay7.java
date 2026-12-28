// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;

    public /* synthetic */ ay7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (!(view instanceof zfe)) {
                    notificationsCustomSettingsActivity.y0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList.size()) {
                        ((fy7) arrayList.get(i)).h = notificationsCustomSettingsActivity.o0();
                    }
                    ((zfe) view).b(notificationsCustomSettingsActivity.o0(), ki6.M0(2131748628, "LedColor"), true);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.M;
                if (!(view instanceof rhe)) {
                    notificationsCustomSettingsActivity.y0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((fy7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.p0();
                    }
                    rhe rheVar = (rhe) view;
                    rheVar.c(ki6.M0(2131746662, "PopupNotification"), notificationsCustomSettingsActivity.p0(), true, rheVar.h);
                    break;
                }
                break;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.M;
                if (!(view instanceof rhe)) {
                    notificationsCustomSettingsActivity.y0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((fy7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.q0();
                    }
                    rhe rheVar2 = (rhe) view;
                    rheVar2.c(ki6.M0(2131747471, "NotificationsImportance"), notificationsCustomSettingsActivity.q0(), true, rheVar2.h);
                    break;
                }
                break;
        }
    }
}
