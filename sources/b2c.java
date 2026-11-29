// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b2c implements td2 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ u2c b;

    public b2c(u2c u2cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = u2cVar;
        this.a = tL_forumTopic;
    }

    @Override // td2
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override // td2
    public final void m() {
        int i;
        int i2;
        u2c u2cVar = this.b;
        u2cVar.finishPreviewFragment();
        ye7 messagesController = u2cVar.getMessagesController();
        long j = u2cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean q2 = messagesController.q2(-j, tL_forumTopic.id, null);
        u2cVar.getNotificationsController().G(-j, tL_forumTopic.id, !q2);
        if (d41.a(u2cVar)) {
            if (q2) {
                i = 4;
                i2 = 0;
            } else {
                i = 3;
                i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            d41.z(u2cVar, i, i2, u2cVar.getResourceProvider()).j();
        }
    }

    @Override // td2
    public final void n() {
        this.b.finishPreviewFragment();
        hm.d3(new wbb(this, this.a, (byte) 17), 500L);
    }

    @Override // td2
    public final void r() {
        int i;
        u2c u2cVar = this.b;
        i = ((e) u2cVar).currentAccount;
        SharedPreferences sharedPreferences = ye7.t1(i).X3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = u2cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(nr7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + nr7.p(-j, tL_forumTopic.id, false), z2).apply();
        u2cVar.finishPreviewFragment();
        if (d41.a(u2cVar)) {
            d41.S(z ? 1 : 0, u2cVar.getResourceProvider(), u2cVar).j();
        }
    }

    @Override // td2
    public final void t(int i) {
        u2c u2cVar = this.b;
        long j = u2cVar.a;
        u2cVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i != 0) {
            u2cVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
            if (d41.a(u2cVar)) {
                d41.z(u2cVar, 5, i, u2cVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (u2cVar.getMessagesController().q2(-j, tL_forumTopic.id, null)) {
            u2cVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
        }
        if (d41.a(u2cVar)) {
            d41.z(u2cVar, 4, i, u2cVar.getResourceProvider()).j();
        }
    }

    @Override // td2
    public final void l() {
    }
}
