// default package

import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fr7 implements xj3, ed, ex8 {
    public final /* synthetic */ NotificationsCustomSettingsActivity a;

    public /* synthetic */ fr7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity) {
        this.a = notificationsCustomSettingsActivity;
    }

    @Override // xj3
    public final boolean E() {
        return false;
    }

    @Override // ex8
    public final void i(qr7 qr7Var) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.a;
        notificationsCustomSettingsActivity.x.add(0, qr7Var);
        notificationsCustomSettingsActivity.o0(true);
    }

    @Override // xj3
    public final boolean q(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, k2c k2cVar) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.a;
        notificationsCustomSettingsActivity.getClass();
        int i3 = 0;
        long j = ((qg7) arrayList.get(0)).a;
        if (notificationsCustomSettingsActivity.s != 3) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", j);
            bundle.putBoolean("exception", true);
            fx8 fx8Var = new fx8(bundle, notificationsCustomSettingsActivity.getResourceProvider());
            fx8Var.s = new fr7(notificationsCustomSettingsActivity);
            notificationsCustomSettingsActivity.presentFragment(fx8Var, true);
            return true;
        }
        ArrayList arrayList2 = notificationsCustomSettingsActivity.w;
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                if (((qr7) it.next()).d == j) {
                    it.remove();
                }
            }
        }
        ArrayList arrayList3 = notificationsCustomSettingsActivity.x;
        if (arrayList3 != null) {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                if (((qr7) it2.next()).d == j) {
                    it2.remove();
                }
            }
        }
        qr7 qr7Var = new qr7();
        qr7Var.d = j;
        qr7Var.e = true;
        Boolean bool = notificationsCustomSettingsActivity.n;
        if (bool != null && bool.booleanValue()) {
            i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        qr7Var.c = i3;
        ArrayList arrayList4 = notificationsCustomSettingsActivity.x;
        if (arrayList4 == null) {
            arrayList4 = new ArrayList();
            notificationsCustomSettingsActivity.x = arrayList4;
        }
        arrayList4.add(qr7Var);
        notificationsCustomSettingsActivity.o0(true);
        return true;
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var) {
        return false;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.a;
        SharedPreferences.Editor edit = notificationsCustomSettingsActivity.getNotificationsSettings().edit();
        int size = notificationsCustomSettingsActivity.x.size();
        for (int i2 = 0; i2 < size; i2++) {
            qr7 qr7Var = (qr7) notificationsCustomSettingsActivity.x.get(i2);
            if (notificationsCustomSettingsActivity.s == 3) {
                edit.remove("stories_" + qr7Var.d);
            } else {
                edit.remove("notify2_" + qr7Var.d).remove("custom_" + qr7Var.d);
            }
            notificationsCustomSettingsActivity.getMessagesStorage().G1(qr7Var.d, 0L);
            TLRPC.Dialog dialog = (TLRPC.Dialog) notificationsCustomSettingsActivity.getMessagesController().R.f(qr7Var.d);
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
                notificationsCustomSettingsActivity.o0(true);
                notificationsCustomSettingsActivity.getNotificationCenter().k(ep7.f0, new Object[0]);
                return;
            }
            notificationsCustomSettingsActivity.getNotificationsController().c0(((qr7) arrayList.get(i3)).d, 0L, false);
            i3++;
        }
    }

    @Override // ex8
    public final void l() {
    }
}
