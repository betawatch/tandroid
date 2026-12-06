// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class t6c implements ie2 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ l7c b;

    public t6c(l7c l7cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = l7cVar;
        this.a = tL_forumTopic;
    }

    @Override // ie2
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override // ie2
    public final void i() {
        int i;
        int i2;
        l7c l7cVar = this.b;
        l7cVar.finishPreviewFragment();
        qh7 messagesController = l7cVar.getMessagesController();
        long j = l7cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        l7cVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (h41.a(l7cVar)) {
            if (p2) {
                i = 4;
                i2 = 0;
            } else {
                i = 3;
                i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            h41.z(l7cVar, i, i2, l7cVar.getResourceProvider()).j();
        }
    }

    @Override // ie2
    public final void m() {
        this.b.finishPreviewFragment();
        ul.f3(new x0c(this, this.a, (byte) 2), 500L);
    }

    @Override // ie2
    public final void o() {
        int i;
        l7c l7cVar = this.b;
        i = ((e) l7cVar).currentAccount;
        SharedPreferences sharedPreferences = qh7.s1(i).Z3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = l7cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(xv7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + xv7.p(-j, tL_forumTopic.id, false), z2).apply();
        l7cVar.finishPreviewFragment();
        if (h41.a(l7cVar)) {
            h41.S(z ? 1 : 0, l7cVar.getResourceProvider(), l7cVar).j();
        }
    }

    @Override // ie2
    public final void r(int i) {
        l7c l7cVar = this.b;
        long j = l7cVar.a;
        l7cVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i != 0) {
            l7cVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
            if (h41.a(l7cVar)) {
                h41.z(l7cVar, 5, i, l7cVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (l7cVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
            l7cVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
        }
        if (h41.a(l7cVar)) {
            h41.z(l7cVar, 4, i, l7cVar.getResourceProvider()).j();
        }
    }

    @Override // ie2
    public final void h() {
    }
}
