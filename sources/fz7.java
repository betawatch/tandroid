// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fz7 implements um3, re, i59 {
    public final /* synthetic */ NotificationsCustomSettingsActivity a;

    public /* synthetic */ fz7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity) {
        this.a = notificationsCustomSettingsActivity;
    }

    @Override // um3
    public final boolean K() {
        return false;
    }

    @Override // i59
    public final void i(qz7 qz7Var) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.a;
        notificationsCustomSettingsActivity.x.add(0, qz7Var);
        notificationsCustomSettingsActivity.y0(true);
    }

    @Override // um3
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.a;
        notificationsCustomSettingsActivity.getClass();
        int i3 = 0;
        long j = ((bn7) arrayList.get(0)).a;
        if (notificationsCustomSettingsActivity.s != 3) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", j);
            bundle.putBoolean("exception", true);
            j59 j59Var = new j59(bundle, notificationsCustomSettingsActivity.getResourceProvider());
            j59Var.s = new fz7(notificationsCustomSettingsActivity);
            notificationsCustomSettingsActivity.presentFragment(j59Var, true);
            return true;
        }
        ArrayList arrayList2 = notificationsCustomSettingsActivity.w;
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                if (((qz7) it.next()).d == j) {
                    it.remove();
                }
            }
        }
        ArrayList arrayList3 = notificationsCustomSettingsActivity.x;
        if (arrayList3 != null) {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                if (((qz7) it2.next()).d == j) {
                    it2.remove();
                }
            }
        }
        qz7 qz7Var = new qz7();
        qz7Var.d = j;
        qz7Var.e = true;
        Boolean bool = notificationsCustomSettingsActivity.n;
        if (bool != null && bool.booleanValue()) {
            i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        qz7Var.c = i3;
        ArrayList arrayList4 = notificationsCustomSettingsActivity.x;
        if (arrayList4 == null) {
            arrayList4 = new ArrayList();
            notificationsCustomSettingsActivity.x = arrayList4;
        }
        arrayList4.add(qz7Var);
        notificationsCustomSettingsActivity.y0(true);
        return true;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.a;
        SharedPreferences.Editor edit = notificationsCustomSettingsActivity.getNotificationsSettings().edit();
        int size = notificationsCustomSettingsActivity.x.size();
        for (int i2 = 0; i2 < size; i2++) {
            qz7 qz7Var = (qz7) notificationsCustomSettingsActivity.x.get(i2);
            if (notificationsCustomSettingsActivity.s == 3) {
                edit.remove("stories_" + qz7Var.d);
            } else {
                edit.remove("notify2_" + qz7Var.d).remove("custom_" + qz7Var.d);
            }
            notificationsCustomSettingsActivity.getMessagesStorage().L1(qz7Var.d, 0L);
            g0c g0cVar = (g0c) notificationsCustomSettingsActivity.getMessagesController().W.f(qz7Var.d);
            if (g0cVar != null) {
                g0cVar.notify_settings = new alc();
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
                notificationsCustomSettingsActivity.y0(true);
                notificationsCustomSettingsActivity.getNotificationCenter().k(ex7.h0, new Object[0]);
                return;
            }
            notificationsCustomSettingsActivity.getNotificationsController().c0(((qz7) arrayList.get(i3)).d, 0L, false);
            i3++;
        }
    }

    @Override // um3
    public final boolean w(an3 an3Var) {
        return false;
    }

    @Override // i59
    public final void k() {
    }
}
