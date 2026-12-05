// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sv7 implements ll3, nd, q19 {
    public final /* synthetic */ NotificationsCustomSettingsActivity a;

    public /* synthetic */ sv7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity) {
        this.a = notificationsCustomSettingsActivity;
    }

    @Override // ll3
    public final boolean F() {
        return false;
    }

    @Override // q19
    public final void b(dw7 dw7Var) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.a;
        notificationsCustomSettingsActivity.x.add(0, dw7Var);
        notificationsCustomSettingsActivity.q0(true);
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.a;
        SharedPreferences.Editor edit = notificationsCustomSettingsActivity.getNotificationsSettings().edit();
        int size = notificationsCustomSettingsActivity.x.size();
        for (int i2 = 0; i2 < size; i2++) {
            dw7 dw7Var = (dw7) notificationsCustomSettingsActivity.x.get(i2);
            if (notificationsCustomSettingsActivity.s == 3) {
                edit.remove("stories_" + dw7Var.d);
            } else {
                edit.remove("notify2_" + dw7Var.d).remove("custom_" + dw7Var.d);
            }
            notificationsCustomSettingsActivity.getMessagesStorage().H1(dw7Var.d, 0L);
            TLRPC.Dialog dialog = (TLRPC.Dialog) notificationsCustomSettingsActivity.getMessagesController().T.f(dw7Var.d);
            if (dialog != null) {
                dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
            }
        }
        edit.commit();
        int size2 = notificationsCustomSettingsActivity.x.size();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = notificationsCustomSettingsActivity.x;
            if (i3 >= size2) {
                arrayList.clear();
                notificationsCustomSettingsActivity.y.clear();
                notificationsCustomSettingsActivity.q0(true);
                notificationsCustomSettingsActivity.getNotificationCenter().k(rt7.h0, new Object[0]);
                return;
            }
            notificationsCustomSettingsActivity.getNotificationsController().c0(((dw7) arrayList.get(i3)).d, 0L, false);
            i3++;
        }
    }

    @Override // ll3
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f7c f7cVar) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.a;
        notificationsCustomSettingsActivity.getClass();
        int i3 = 0;
        long j = ((zj7) arrayList.get(0)).a;
        if (notificationsCustomSettingsActivity.s != 3) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", j);
            bundle.putBoolean("exception", true);
            r19 r19Var = new r19(bundle, notificationsCustomSettingsActivity.getResourceProvider());
            r19Var.s = new sv7(notificationsCustomSettingsActivity);
            notificationsCustomSettingsActivity.presentFragment(r19Var, true);
            return true;
        }
        ArrayList arrayList2 = notificationsCustomSettingsActivity.w;
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                if (((dw7) it.next()).d == j) {
                    it.remove();
                }
            }
        }
        ArrayList arrayList3 = notificationsCustomSettingsActivity.x;
        if (arrayList3 != null) {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                if (((dw7) it2.next()).d == j) {
                    it2.remove();
                }
            }
        }
        dw7 dw7Var = new dw7();
        dw7Var.d = j;
        dw7Var.e = true;
        Boolean bool = notificationsCustomSettingsActivity.n;
        if (bool != null && bool.booleanValue()) {
            i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        dw7Var.c = i3;
        ArrayList arrayList4 = notificationsCustomSettingsActivity.x;
        if (arrayList4 == null) {
            arrayList4 = new ArrayList();
            notificationsCustomSettingsActivity.x = arrayList4;
        }
        arrayList4.add(dw7Var);
        notificationsCustomSettingsActivity.q0(true);
        return true;
    }

    @Override // ll3
    public final boolean t(rl3 rl3Var) {
        return false;
    }

    @Override // q19
    public final void d() {
    }
}
