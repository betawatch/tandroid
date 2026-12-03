// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NotificationsCustomSettingsActivity b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;

    public /* synthetic */ iu7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (!(view instanceof wqb)) {
                    notificationsCustomSettingsActivity.q0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList.size()) {
                        ((ou7) arrayList.get(i)).h = notificationsCustomSettingsActivity.g0();
                    }
                    ((wqb) view).b(notificationsCustomSettingsActivity.g0(), qf6.M0(2131748732, "LedColor"), true);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.J;
                if (!(view instanceof osb)) {
                    notificationsCustomSettingsActivity.q0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((ou7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.h0();
                    }
                    osb osbVar = (osb) view;
                    osbVar.c(qf6.M0(2131746812, "PopupNotification"), notificationsCustomSettingsActivity.h0(), true, osbVar.h);
                    break;
                }
                break;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                if (!(view instanceof osb)) {
                    notificationsCustomSettingsActivity.q0(true);
                    break;
                } else {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((ou7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.i0();
                    }
                    osb osbVar2 = (osb) view;
                    osbVar2.c(qf6.M0(2131747620, "NotificationsImportance"), notificationsCustomSettingsActivity.i0(), true, osbVar2.h);
                    break;
                }
                break;
        }
    }
}
