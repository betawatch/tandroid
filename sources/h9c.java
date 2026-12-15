// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class h9c implements re2 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ z9c b;

    public h9c(z9c z9cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = z9cVar;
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
        z9c z9cVar = this.b;
        z9cVar.finishPreviewFragment();
        lj7 messagesController = z9cVar.getMessagesController();
        long j = z9cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        z9cVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (m41.a(z9cVar)) {
            if (p2) {
                i = 4;
                i2 = 0;
            } else {
                i = 3;
                i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            m41.z(z9cVar, i, i2, z9cVar.getResourceProvider()).j();
        }
    }

    @Override // re2
    public final void l() {
        this.b.finishPreviewFragment();
        bm.g3(new gsb(this, this.a, (byte) 12), 500L);
    }

    @Override // re2
    public final void p() {
        int i;
        z9c z9cVar = this.b;
        i = ((e) z9cVar).currentAccount;
        SharedPreferences sharedPreferences = lj7.s1(i).Z3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = z9cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(px7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + px7.p(-j, tL_forumTopic.id, false), z2).apply();
        z9cVar.finishPreviewFragment();
        if (m41.a(z9cVar)) {
            m41.S(z ? 1 : 0, z9cVar.getResourceProvider(), z9cVar).j();
        }
    }

    @Override // re2
    public final void t(int i) {
        z9c z9cVar = this.b;
        long j = z9cVar.a;
        z9cVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i != 0) {
            z9cVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
            if (m41.a(z9cVar)) {
                m41.z(z9cVar, 5, i, z9cVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (z9cVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
            z9cVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
        }
        if (m41.a(z9cVar)) {
            m41.z(z9cVar, 4, i, z9cVar.getResourceProvider()).j();
        }
    }

    @Override // re2
    public final void j() {
    }
}
