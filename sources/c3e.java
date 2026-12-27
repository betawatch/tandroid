// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class c3e implements og2 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ u3e b;

    public c3e(u3e u3eVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = u3eVar;
        this.a = tL_forumTopic;
    }

    @Override // og2
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override // og2
    public final void p() {
        int i;
        int i2;
        u3e u3eVar = this.b;
        u3eVar.finishPreviewFragment();
        kq7 messagesController = u3eVar.getMessagesController();
        long j = u3eVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean t2 = messagesController.t2(-j, tL_forumTopic.id, null);
        u3eVar.getNotificationsController().G(-j, tL_forumTopic.id, !t2);
        if (x51.a(u3eVar)) {
            if (t2) {
                i = 4;
                i2 = 0;
            } else {
                i = 3;
                i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            x51.z(u3eVar, i, i2, u3eVar.getResourceProvider()).j();
        }
    }

    @Override // og2
    public final void r() {
        this.b.finishPreviewFragment();
        an.i3(new rud(this, this.a, (byte) 6), 500L);
    }

    @Override // og2
    public final void v() {
        int i;
        u3e u3eVar = this.b;
        i = ((e) u3eVar).currentAccount;
        SharedPreferences sharedPreferences = kq7.w1(i).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = u3eVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(c58.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + c58.p(-j, tL_forumTopic.id, false), z2).apply();
        u3eVar.finishPreviewFragment();
        if (x51.a(u3eVar)) {
            x51.S(z ? 1 : 0, u3eVar.getResourceProvider(), u3eVar).j();
        }
    }

    @Override // og2
    public final void w(int i) {
        u3e u3eVar = this.b;
        long j = u3eVar.a;
        u3eVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i != 0) {
            u3eVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
            if (x51.a(u3eVar)) {
                x51.z(u3eVar, 5, i, u3eVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (u3eVar.getMessagesController().t2(-j, tL_forumTopic.id, null)) {
            u3eVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
        }
        if (x51.a(u3eVar)) {
            x51.z(u3eVar, 4, i, u3eVar.getResourceProvider()).j();
        }
    }

    @Override // og2
    public final void n() {
    }
}
