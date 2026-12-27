// default package

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class j0e extends d6 {
    public final /* synthetic */ n0e a;

    public j0e(n0e n0eVar) {
        this.a = n0eVar;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        n0e n0eVar = this.a;
        if (i == -1) {
            n0eVar.finishFragment();
            return;
        }
        if (i == 1) {
            String obj = n0eVar.e.getText() == null ? null : n0eVar.e.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) n0eVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                an.E3(n0eVar.e);
                return;
            }
            if (n0eVar.r) {
                return;
            }
            df dfVar = new df(3, null, n0eVar.getParentActivity());
            dfVar.r(500L);
            n0eVar.r = true;
            q2d q2dVar = new q2d();
            q2dVar.peer = n0eVar.getMessagesController().n1(n0eVar.a);
            q2dVar.title = obj;
            long j = n0eVar.b;
            if (j != 0) {
                q2dVar.icon_emoji_id = j;
                q2dVar.flags |= 8;
            }
            q2dVar.random_id = Utilities.b.nextLong();
            q2dVar.icon_color = n0eVar.I;
            q2dVar.flags |= 1;
            i4 = ((e) n0eVar).currentAccount;
            ConnectionsManager.getInstance(i4).sendRequest(q2dVar, new l39(this, obj, dfVar, (byte) 27));
            return;
        }
        if (i == 2) {
            String obj2 = n0eVar.e.getText() != null ? n0eVar.e.getText().toString() : null;
            if (TextUtils.isEmpty(obj2)) {
                Vibrator vibrator2 = (Vibrator) n0eVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                an.E3(n0eVar.e);
                return;
            }
            if (!n0eVar.x.title.equals(obj2) || n0eVar.x.icon_emoji_id != n0eVar.b) {
                r3d r3dVar = new r3d();
                r3dVar.peer = n0eVar.getMessagesController().n1(n0eVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = n0eVar.x;
                r3dVar.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(obj2)) {
                    r3dVar.title = obj2;
                    r3dVar.flags |= 1;
                }
                long j2 = n0eVar.x.icon_emoji_id;
                long j3 = n0eVar.b;
                if (j2 != j3) {
                    r3dVar.icon_emoji_id = j3;
                    r3dVar.flags |= 2;
                }
                i2 = ((e) n0eVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(r3dVar, new bj2((byte) 0));
            }
            if (n0eVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = n0eVar.x;
                if (tL_forumTopic2.id == 1 && (!r10.d.h) != tL_forumTopic2.hidden) {
                    r3d r3dVar2 = new r3d();
                    r3dVar2.peer = n0eVar.getMessagesController().n1(n0eVar.a);
                    r3dVar2.topic_id = n0eVar.x.id;
                    r3dVar2.hidden = !n0eVar.d.d.h;
                    r3dVar2.flags |= 8;
                    i3 = ((e) n0eVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(r3dVar2, new bj2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = n0eVar.x;
            long j4 = n0eVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = tL_forumTopic3.flags;
            if (j4 != 0) {
                tL_forumTopic3.flags = i5 | 1;
            } else {
                tL_forumTopic3.flags = i5 & (-2);
            }
            tL_forumTopic3.title = obj2;
            if (n0eVar.d != null) {
                tL_forumTopic3.hidden = !r11.d.h;
            }
            h1e h1eVar = n0eVar.getMessagesController().m4;
            long j5 = n0eVar.a;
            h1eVar.getMessagesStorage().m2(j5, n0eVar.x, 35);
            h1eVar.z(-j5, true);
            n0eVar.finishFragment();
        }
    }
}
