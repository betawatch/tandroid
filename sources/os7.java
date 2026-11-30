// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class os7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;

    public /* synthetic */ os7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (!(view instanceof vob)) {
                    notificationsCustomSettingsActivity.p0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList.size()) {
                        ((ts7) arrayList.get(i)).h = notificationsCustomSettingsActivity.f0();
                    }
                    ((vob) view).b(notificationsCustomSettingsActivity.f0(), xd6.M0(2131748735, "LedColor"), true);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.J;
                if (!(view instanceof oqb)) {
                    notificationsCustomSettingsActivity.p0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((ts7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.g0();
                    }
                    oqb oqbVar = (oqb) view;
                    oqbVar.c(xd6.M0(2131746817, "PopupNotification"), notificationsCustomSettingsActivity.g0(), true, oqbVar.h);
                    break;
                }
                break;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                if (!(view instanceof oqb)) {
                    notificationsCustomSettingsActivity.p0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((ts7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.h0();
                    }
                    oqb oqbVar2 = (oqb) view;
                    oqbVar2.c(xd6.M0(2131747625, "NotificationsImportance"), notificationsCustomSettingsActivity.h0(), true, oqbVar2.h);
                    break;
                }
                break;
        }
    }
}
