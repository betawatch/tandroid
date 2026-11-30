// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class q1c implements vc2 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ k2c b;

    public q1c(k2c k2cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = k2cVar;
        this.a = tL_forumTopic;
    }

    @Override // vc2
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override // vc2
    public final void l() {
        int i;
        int i2;
        k2c k2cVar = this.b;
        k2cVar.finishPreviewFragment();
        ce7 messagesController = k2cVar.getMessagesController();
        long j = k2cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        k2cVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (e31.a(k2cVar)) {
            if (p2) {
                i = 4;
                i2 = 0;
            } else {
                i = 3;
                i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            e31.z(k2cVar, i, i2, k2cVar.getResourceProvider()).j();
        }
    }

    @Override // vc2
    public final void m() {
        this.b.finishPreviewFragment();
        gl.e3(new pbb(this, this.a, (byte) 19), 500L);
    }

    @Override // vc2
    public final void n() {
        int i;
        k2c k2cVar = this.b;
        i = ((e) k2cVar).currentAccount;
        SharedPreferences sharedPreferences = ce7.s1(i).X3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = k2cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(dr7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + dr7.p(-j, tL_forumTopic.id, false), z2).apply();
        k2cVar.finishPreviewFragment();
        if (e31.a(k2cVar)) {
            e31.S(z ? 1 : 0, k2cVar.getResourceProvider(), k2cVar).j();
        }
    }

    @Override // vc2
    public final void p(int i) {
        k2c k2cVar = this.b;
        long j = k2cVar.a;
        k2cVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i != 0) {
            k2cVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
            if (e31.a(k2cVar)) {
                e31.z(k2cVar, 5, i, k2cVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (k2cVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
            k2cVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
        }
        if (e31.a(k2cVar)) {
            e31.z(k2cVar, 4, i, k2cVar.getResourceProvider()).j();
        }
    }

    @Override // vc2
    public final void i() {
    }
}
