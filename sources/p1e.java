// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p1e implements ng2 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ h2e b;

    public p1e(h2e h2eVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = h2eVar;
        this.a = tL_forumTopic;
    }

    @Override // ng2
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override // ng2
    public final void p() {
        int i;
        int i2;
        h2e h2eVar = this.b;
        h2eVar.finishPreviewFragment();
        wp7 messagesController = h2eVar.getMessagesController();
        long j = h2eVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean t2 = messagesController.t2(-j, tL_forumTopic.id, null);
        h2eVar.getNotificationsController().G(-j, tL_forumTopic.id, !t2);
        if (w51.a(h2eVar)) {
            if (t2) {
                i = 4;
                i2 = 0;
            } else {
                i = 3;
                i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            w51.z(h2eVar, i, i2, h2eVar.getResourceProvider()).j();
        }
    }

    @Override // ng2
    public final void r() {
        this.b.finishPreviewFragment();
        an.i3(new vvd(this, this.a, (byte) 3), 500L);
    }

    @Override // ng2
    public final void v() {
        int i;
        h2e h2eVar = this.b;
        i = ((e) h2eVar).currentAccount;
        SharedPreferences sharedPreferences = wp7.w1(i).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = h2eVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(o48.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + o48.p(-j, tL_forumTopic.id, false), z2).apply();
        h2eVar.finishPreviewFragment();
        if (w51.a(h2eVar)) {
            w51.S(z ? 1 : 0, h2eVar.getResourceProvider(), h2eVar).j();
        }
    }

    @Override // ng2
    public final void w(int i) {
        h2e h2eVar = this.b;
        long j = h2eVar.a;
        h2eVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i != 0) {
            h2eVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
            if (w51.a(h2eVar)) {
                w51.z(h2eVar, 5, i, h2eVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (h2eVar.getMessagesController().t2(-j, tL_forumTopic.id, null)) {
            h2eVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
        }
        if (w51.a(h2eVar)) {
            w51.z(h2eVar, 4, i, h2eVar.getResourceProvider()).j();
        }
    }

    @Override // ng2
    public final void n() {
    }
}
