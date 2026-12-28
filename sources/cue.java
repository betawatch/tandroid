// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cue implements ge2 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ uue b;

    public cue(uue uueVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = uueVar;
        this.a = tL_forumTopic;
    }

    @Override // ge2
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override // ge2
    public final void p() {
        int i;
        int i2;
        uue uueVar = this.b;
        uueVar.finishPreviewFragment();
        gj7 messagesController = uueVar.getMessagesController();
        long j = uueVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean t2 = messagesController.t2(-j, tL_forumTopic.id, null);
        uueVar.getNotificationsController().G(-j, tL_forumTopic.id, !t2);
        if (u41.a(uueVar)) {
            if (t2) {
                i = 4;
                i2 = 0;
            } else {
                i = 3;
                i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            u41.z(uueVar, i, i2, uueVar.getResourceProvider()).j();
        }
    }

    @Override // ge2
    public final void r() {
        this.b.finishPreviewFragment();
        nm.i3(new joe(this, this.a, (byte) 3), 500L);
    }

    @Override // ge2
    public final void w() {
        int i;
        uue uueVar = this.b;
        i = ((e) uueVar).currentAccount;
        SharedPreferences sharedPreferences = gj7.w1(i).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = uueVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(xx7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + xx7.p(-j, tL_forumTopic.id, false), z2).apply();
        uueVar.finishPreviewFragment();
        if (u41.a(uueVar)) {
            u41.S(z ? 1 : 0, uueVar.getResourceProvider(), uueVar).j();
        }
    }

    @Override // ge2
    public final void z(int i) {
        uue uueVar = this.b;
        long j = uueVar.a;
        uueVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i != 0) {
            uueVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
            if (u41.a(uueVar)) {
                u41.z(uueVar, 5, i, uueVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (uueVar.getMessagesController().t2(-j, tL_forumTopic.id, null)) {
            uueVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
        }
        if (u41.a(uueVar)) {
            u41.z(uueVar, 4, i, uueVar.getResourceProvider()).j();
        }
    }

    @Override // ge2
    public final void n() {
    }
}
