// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class oic implements vg2 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ gjc b;

    public oic(gjc gjcVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = gjcVar;
        this.a = tL_forumTopic;
    }

    @Override // vg2
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override // vg2
    public final void q() {
        int i;
        int i2;
        gjc gjcVar = this.b;
        gjcVar.finishPreviewFragment();
        cq7 messagesController = gjcVar.getMessagesController();
        long j = gjcVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean t2 = messagesController.t2(-j, tL_forumTopic.id, null);
        gjcVar.getNotificationsController().G(-j, tL_forumTopic.id, !t2);
        if (b61.a(gjcVar)) {
            if (t2) {
                i = 4;
                i2 = 0;
            } else {
                i = 3;
                i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            b61.z(gjcVar, i, i2, gjcVar.getResourceProvider()).j();
        }
    }

    @Override // vg2
    public final void r() {
        this.b.finishPreviewFragment();
        cn.h3(new wbc(this, this.a, (byte) 4), 500L);
    }

    @Override // vg2
    public final void w() {
        int i;
        gjc gjcVar = this.b;
        i = ((e) gjcVar).currentAccount;
        SharedPreferences sharedPreferences = cq7.w1(i).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = gjcVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(t48.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + t48.p(-j, tL_forumTopic.id, false), z2).apply();
        gjcVar.finishPreviewFragment();
        if (b61.a(gjcVar)) {
            b61.S(z ? 1 : 0, gjcVar.getResourceProvider(), gjcVar).j();
        }
    }

    @Override // vg2
    public final void x(int i) {
        gjc gjcVar = this.b;
        long j = gjcVar.a;
        gjcVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i != 0) {
            gjcVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
            if (b61.a(gjcVar)) {
                b61.z(gjcVar, 5, i, gjcVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (gjcVar.getMessagesController().t2(-j, tL_forumTopic.id, null)) {
            gjcVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
        }
        if (b61.a(gjcVar)) {
            b61.z(gjcVar, 4, i, gjcVar.getResourceProvider()).j();
        }
    }

    @Override // vg2
    public final void a() {
    }
}
