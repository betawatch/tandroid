// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fxe implements he2 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ xxe b;

    public fxe(xxe xxeVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = xxeVar;
        this.a = tL_forumTopic;
    }

    @Override // he2
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override // he2
    public final void p() {
        int i;
        int i2;
        xxe xxeVar = this.b;
        xxeVar.finishPreviewFragment();
        mk7 messagesController = xxeVar.getMessagesController();
        long j = xxeVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean t2 = messagesController.t2(-j, tL_forumTopic.id, null);
        xxeVar.getNotificationsController().G(-j, tL_forumTopic.id, !t2);
        if (v41.a(xxeVar)) {
            if (t2) {
                i = 4;
                i2 = 0;
            } else {
                i = 3;
                i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            v41.z(xxeVar, i, i2, xxeVar.getResourceProvider()).j();
        }
    }

    @Override // he2
    public final void r() {
        this.b.finishPreviewFragment();
        nm.i3(new lne(this, this.a, (byte) 8), 500L);
    }

    @Override // he2
    public final void w() {
        int i;
        xxe xxeVar = this.b;
        i = ((e) xxeVar).currentAccount;
        SharedPreferences sharedPreferences = mk7.w1(i).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = xxeVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(dz7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + dz7.p(-j, tL_forumTopic.id, false), z2).apply();
        xxeVar.finishPreviewFragment();
        if (v41.a(xxeVar)) {
            v41.S(z ? 1 : 0, xxeVar.getResourceProvider(), xxeVar).j();
        }
    }

    @Override // he2
    public final void z(int i) {
        xxe xxeVar = this.b;
        long j = xxeVar.a;
        xxeVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i != 0) {
            xxeVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
            if (v41.a(xxeVar)) {
                v41.z(xxeVar, 5, i, xxeVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (xxeVar.getMessagesController().t2(-j, tL_forumTopic.id, null)) {
            xxeVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
        }
        if (v41.a(xxeVar)) {
            v41.z(xxeVar, 4, i, xxeVar.getResourceProvider()).j();
        }
    }

    @Override // he2
    public final void n() {
    }
}
