// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class thc implements tf2 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ lic b;

    public thc(lic licVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = licVar;
        this.a = tL_forumTopic;
    }

    @Override // tf2
    public final void B(int i) {
        lic licVar = this.b;
        long j = licVar.a;
        licVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i != 0) {
            licVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
            if (d51.a(licVar)) {
                d51.z(licVar, 5, i, licVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (licVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
            licVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
        }
        if (d51.a(licVar)) {
            d51.z(licVar, 4, i, licVar.getResourceProvider()).j();
        }
    }

    @Override // tf2
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override // tf2
    public final void q() {
        int i;
        int i2;
        lic licVar = this.b;
        licVar.finishPreviewFragment();
        ep7 messagesController = licVar.getMessagesController();
        long j = licVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        licVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (d51.a(licVar)) {
            if (p2) {
                i = 4;
                i2 = 0;
            } else {
                i = 3;
                i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            d51.z(licVar, i, i2, licVar.getResourceProvider()).j();
        }
    }

    @Override // tf2
    public final void s() {
        this.b.finishPreviewFragment();
        cm.g3(new hob(this, this.a, (byte) 28), 500L);
    }

    @Override // tf2
    public final void w() {
        int i;
        lic licVar = this.b;
        i = ((e) licVar).currentAccount;
        SharedPreferences sharedPreferences = ep7.s1(i).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = licVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(t38.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + t38.p(-j, tL_forumTopic.id, false), z2).apply();
        licVar.finishPreviewFragment();
        if (d51.a(licVar)) {
            d51.S(z ? 1 : 0, licVar.getResourceProvider(), licVar).j();
        }
    }

    @Override // tf2
    public final void a() {
    }
}
