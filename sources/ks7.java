// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ks7 implements xj3, te, tw8 {
    public final /* synthetic */ NotificationsCustomSettingsActivity a;

    public /* synthetic */ ks7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity) {
        this.a = notificationsCustomSettingsActivity;
    }

    @Override // xj3
    public final boolean I() {
        return false;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.a;
        SharedPreferences.Editor edit = notificationsCustomSettingsActivity.getNotificationsSettings().edit();
        int size = notificationsCustomSettingsActivity.x.size();
        for (int i2 = 0; i2 < size; i2++) {
            vs7 vs7Var = (vs7) notificationsCustomSettingsActivity.x.get(i2);
            if (notificationsCustomSettingsActivity.s == 3) {
                edit.remove("stories_" + vs7Var.d);
            } else {
                edit.remove("notify2_" + vs7Var.d).remove("custom_" + vs7Var.d);
            }
            notificationsCustomSettingsActivity.getMessagesStorage().L1(vs7Var.d, 0L);
            krb krbVar = (krb) notificationsCustomSettingsActivity.getMessagesController().W.f(vs7Var.d);
            if (krbVar != null) {
                krbVar.notify_settings = new imc();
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
                notificationsCustomSettingsActivity.getNotificationCenter().k(jq7.h0, new Object[0]);
                return;
            }
            notificationsCustomSettingsActivity.getNotificationsController().i0(((vs7) arrayList.get(i3)).d, 0L, false);
            i3++;
        }
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, n6f n6fVar) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.a;
        notificationsCustomSettingsActivity.getClass();
        int i3 = 0;
        long j = ((gg7) arrayList.get(0)).a;
        if (notificationsCustomSettingsActivity.s != 3) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", j);
            bundle.putBoolean("exception", true);
            uw8 uw8Var = new uw8(bundle, notificationsCustomSettingsActivity.getResourceProvider());
            uw8Var.s = new ks7(notificationsCustomSettingsActivity);
            notificationsCustomSettingsActivity.presentFragment(uw8Var, true);
            return true;
        }
        ArrayList arrayList2 = notificationsCustomSettingsActivity.w;
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                if (((vs7) it.next()).d == j) {
                    it.remove();
                }
            }
        }
        ArrayList arrayList3 = notificationsCustomSettingsActivity.x;
        if (arrayList3 != null) {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                if (((vs7) it2.next()).d == j) {
                    it2.remove();
                }
            }
        }
        vs7 vs7Var = new vs7();
        vs7Var.d = j;
        vs7Var.e = true;
        Boolean bool = notificationsCustomSettingsActivity.n;
        if (bool != null && bool.booleanValue()) {
            i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        vs7Var.c = i3;
        ArrayList arrayList4 = notificationsCustomSettingsActivity.x;
        if (arrayList4 == null) {
            arrayList4 = new ArrayList();
            notificationsCustomSettingsActivity.x = arrayList4;
        }
        arrayList4.add(vs7Var);
        notificationsCustomSettingsActivity.y0(true);
        return true;
    }

    @Override // tw8
    public final void v(vs7 vs7Var) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.a;
        notificationsCustomSettingsActivity.x.add(0, vs7Var);
        notificationsCustomSettingsActivity.y0(true);
    }

    @Override // xj3
    public final boolean w(dk3 dk3Var) {
        return false;
    }

    @Override // tw8
    public final void y() {
    }
}
