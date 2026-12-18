// default package

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mgc extends d6 {
    public final /* synthetic */ qgc a;

    public mgc(qgc qgcVar) {
        this.a = qgcVar;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        qgc qgcVar = this.a;
        if (i == -1) {
            qgcVar.finishFragment();
            return;
        }
        byte b = 1;
        if (i == 1) {
            String obj = qgcVar.e.getText() == null ? null : qgcVar.e.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) qgcVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                cm.C3(qgcVar.e);
                return;
            }
            if (qgcVar.r) {
                return;
            }
            ee eeVar = new ee(3, null, qgcVar.getParentActivity());
            eeVar.r(500L);
            qgcVar.r = true;
            TL_forum.TL_messages_createForumTopic tL_messages_createForumTopic = new TL_forum.TL_messages_createForumTopic();
            tL_messages_createForumTopic.peer = qgcVar.getMessagesController().j1(qgcVar.a);
            tL_messages_createForumTopic.title = obj;
            long j = qgcVar.b;
            if (j != 0) {
                tL_messages_createForumTopic.icon_emoji_id = j;
                tL_messages_createForumTopic.flags |= 8;
            }
            tL_messages_createForumTopic.random_id = Utilities.b.nextLong();
            tL_messages_createForumTopic.icon_color = qgcVar.I;
            tL_messages_createForumTopic.flags |= 1;
            i4 = ((e) qgcVar).currentAccount;
            ConnectionsManager.getInstance(i4).sendRequest(tL_messages_createForumTopic, new u5c(this, obj, eeVar, b));
            return;
        }
        if (i == 2) {
            String obj2 = qgcVar.e.getText() != null ? qgcVar.e.getText().toString() : null;
            if (TextUtils.isEmpty(obj2)) {
                Vibrator vibrator2 = (Vibrator) qgcVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                cm.C3(qgcVar.e);
                return;
            }
            if (!qgcVar.x.title.equals(obj2) || qgcVar.x.icon_emoji_id != qgcVar.b) {
                TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic = new TL_forum.TL_messages_editForumTopic();
                tL_messages_editForumTopic.peer = qgcVar.getMessagesController().j1(qgcVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = qgcVar.x;
                tL_messages_editForumTopic.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(obj2)) {
                    tL_messages_editForumTopic.title = obj2;
                    tL_messages_editForumTopic.flags |= 1;
                }
                long j2 = qgcVar.x.icon_emoji_id;
                long j3 = qgcVar.b;
                if (j2 != j3) {
                    tL_messages_editForumTopic.icon_emoji_id = j3;
                    tL_messages_editForumTopic.flags |= 2;
                }
                i2 = ((e) qgcVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editForumTopic, new hi2((byte) 0));
            }
            if (qgcVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = qgcVar.x;
                if (tL_forumTopic2.id == 1 && (!r10.d.h) != tL_forumTopic2.hidden) {
                    TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic2 = new TL_forum.TL_messages_editForumTopic();
                    tL_messages_editForumTopic2.peer = qgcVar.getMessagesController().j1(qgcVar.a);
                    tL_messages_editForumTopic2.topic_id = qgcVar.x.id;
                    tL_messages_editForumTopic2.hidden = !qgcVar.d.d.h;
                    tL_messages_editForumTopic2.flags |= 8;
                    i3 = ((e) qgcVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_editForumTopic2, new hi2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = qgcVar.x;
            long j4 = qgcVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = tL_forumTopic3.flags;
            if (j4 != 0) {
                tL_forumTopic3.flags = i5 | 1;
            } else {
                tL_forumTopic3.flags = i5 & (-2);
            }
            tL_forumTopic3.title = obj2;
            if (qgcVar.d != null) {
                tL_forumTopic3.hidden = !r11.d.h;
            }
            khc khcVar = qgcVar.getMessagesController().m4;
            long j5 = qgcVar.a;
            khcVar.getMessagesStorage().l2(j5, qgcVar.x, 35);
            khcVar.y(-j5, true);
            qgcVar.finishFragment();
        }
    }
}
