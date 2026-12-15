// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class j9c implements re2 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ bac b;

    public j9c(bac bacVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = bacVar;
        this.a = tL_forumTopic;
    }

    @Override // re2
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override // re2
    public final void k() {
        int i;
        int i2;
        bac bacVar = this.b;
        bacVar.finishPreviewFragment();
        mj7 messagesController = bacVar.getMessagesController();
        long j = bacVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        bacVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (m41.a(bacVar)) {
            if (p2) {
                i = 4;
                i2 = 0;
            } else {
                i = 3;
                i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            m41.z(bacVar, i, i2, bacVar.getResourceProvider()).j();
        }
    }

    @Override // re2
    public final void l() {
        this.b.finishPreviewFragment();
        bm.g3(new apb(this, this.a, (byte) 13), 500L);
    }

    @Override // re2
    public final void p() {
        int i;
        bac bacVar = this.b;
        i = ((e) bacVar).currentAccount;
        SharedPreferences sharedPreferences = mj7.s1(i).Z3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = bacVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(qx7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + qx7.p(-j, tL_forumTopic.id, false), z2).apply();
        bacVar.finishPreviewFragment();
        if (m41.a(bacVar)) {
            m41.S(z ? 1 : 0, bacVar.getResourceProvider(), bacVar).j();
        }
    }

    @Override // re2
    public final void t(int i) {
        bac bacVar = this.b;
        long j = bacVar.a;
        bacVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i != 0) {
            bacVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
            if (m41.a(bacVar)) {
                m41.z(bacVar, 5, i, bacVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (bacVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
            bacVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
        }
        if (m41.a(bacVar)) {
            m41.z(bacVar, 4, i, bacVar.getResourceProvider()).j();
        }
    }

    @Override // re2
    public final void j() {
    }
}
