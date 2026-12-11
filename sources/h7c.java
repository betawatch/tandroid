// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class h7c implements le2 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ z7c b;

    public h7c(z7c z7cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = z7cVar;
        this.a = tL_forumTopic;
    }

    @Override // le2
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override // le2
    public final void m() {
        int i;
        int i2;
        z7c z7cVar = this.b;
        z7cVar.finishPreviewFragment();
        li7 messagesController = z7cVar.getMessagesController();
        long j = z7cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        z7cVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (m41.a(z7cVar)) {
            if (p2) {
                i = 4;
                i2 = 0;
            } else {
                i = 3;
                i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            m41.z(z7cVar, i, i2, z7cVar.getResourceProvider()).j();
        }
    }

    @Override // le2
    public final void n() {
        this.b.finishPreviewFragment();
        am.g3(new nqb(this, this.a, (byte) 12), 500L);
    }

    @Override // le2
    public final void q() {
        int i;
        z7c z7cVar = this.b;
        i = ((e) z7cVar).currentAccount;
        SharedPreferences sharedPreferences = li7.s1(i).Z3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = z7cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(pw7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + pw7.p(-j, tL_forumTopic.id, false), z2).apply();
        z7cVar.finishPreviewFragment();
        if (m41.a(z7cVar)) {
            m41.S(z ? 1 : 0, z7cVar.getResourceProvider(), z7cVar).j();
        }
    }

    @Override // le2
    public final void s(int i) {
        z7c z7cVar = this.b;
        long j = z7cVar.a;
        z7cVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i != 0) {
            z7cVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
            if (m41.a(z7cVar)) {
                m41.z(z7cVar, 5, i, z7cVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (z7cVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
            z7cVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
        }
        if (m41.a(z7cVar)) {
            m41.z(z7cVar, 4, i, z7cVar.getResourceProvider()).j();
        }
    }

    @Override // le2
    public final void h() {
    }
}
