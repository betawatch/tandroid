// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;

    public /* synthetic */ k58(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (!(view instanceof i5c)) {
                    notificationsCustomSettingsActivity.y0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList.size()) {
                        ((q58) arrayList.get(i)).h = notificationsCustomSettingsActivity.n0();
                    }
                    ((i5c) view).b(notificationsCustomSettingsActivity.n0(), xo6.M0(2131748625, "LedColor"), true);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.M;
                if (!(view instanceof b7c)) {
                    notificationsCustomSettingsActivity.y0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((q58) arrayList2.get(i)).f = notificationsCustomSettingsActivity.o0();
                    }
                    b7c b7cVar = (b7c) view;
                    b7cVar.c(xo6.M0(2131746659, "PopupNotification"), notificationsCustomSettingsActivity.o0(), true, b7cVar.h);
                    break;
                }
                break;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.M;
                if (!(view instanceof b7c)) {
                    notificationsCustomSettingsActivity.y0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((q58) arrayList3.get(i)).f = notificationsCustomSettingsActivity.p0();
                    }
                    b7c b7cVar2 = (b7c) view;
                    b7cVar2.c(xo6.M0(2131747468, "NotificationsImportance"), notificationsCustomSettingsActivity.p0(), true, b7cVar2.h);
                    break;
                }
                break;
        }
    }
}
