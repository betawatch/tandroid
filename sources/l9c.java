// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class l9c implements re2 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ dac b;

    public l9c(dac dacVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = dacVar;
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
        dac dacVar = this.b;
        dacVar.finishPreviewFragment();
        oj7 messagesController = dacVar.getMessagesController();
        long j = dacVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        dacVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (m41.a(dacVar)) {
            if (p2) {
                i = 4;
                i2 = 0;
            } else {
                i = 3;
                i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            m41.z(dacVar, i, i2, dacVar.getResourceProvider()).j();
        }
    }

    @Override // re2
    public final void l() {
        this.b.finishPreviewFragment();
        bm.g3(new cpb(this, this.a, (byte) 13), 500L);
    }

    @Override // re2
    public final void p() {
        int i;
        dac dacVar = this.b;
        i = ((e) dacVar).currentAccount;
        SharedPreferences sharedPreferences = oj7.s1(i).Z3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = dacVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(sx7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + sx7.p(-j, tL_forumTopic.id, false), z2).apply();
        dacVar.finishPreviewFragment();
        if (m41.a(dacVar)) {
            m41.S(z ? 1 : 0, dacVar.getResourceProvider(), dacVar).j();
        }
    }

    @Override // re2
    public final void t(int i) {
        dac dacVar = this.b;
        long j = dacVar.a;
        dacVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i != 0) {
            dacVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
            if (m41.a(dacVar)) {
                m41.z(dacVar, 5, i, dacVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (dacVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
            dacVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
        }
        if (m41.a(dacVar)) {
            m41.z(dacVar, 4, i, dacVar.getResourceProvider()).j();
        }
    }

    @Override // re2
    public final void j() {
    }
}
