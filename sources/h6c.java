// default package

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class h6c extends d6 {
    public final /* synthetic */ l6c a;

    public h6c(l6c l6cVar) {
        this.a = l6cVar;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        l6c l6cVar = this.a;
        if (i == -1) {
            l6cVar.finishFragment();
            return;
        }
        if (i == 1) {
            String obj = l6cVar.e.getText() == null ? null : l6cVar.e.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) l6cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                bm.C3(l6cVar.e);
                return;
            }
            if (l6cVar.r) {
                return;
            }
            de deVar = new de(3, null, l6cVar.getParentActivity());
            deVar.r(500L);
            l6cVar.r = true;
            TL_forum.TL_messages_createForumTopic tL_messages_createForumTopic = new TL_forum.TL_messages_createForumTopic();
            tL_messages_createForumTopic.peer = l6cVar.getMessagesController().j1(l6cVar.a);
            tL_messages_createForumTopic.title = obj;
            long j = l6cVar.b;
            if (j != 0) {
                tL_messages_createForumTopic.icon_emoji_id = j;
                tL_messages_createForumTopic.flags |= 8;
            }
            tL_messages_createForumTopic.random_id = Utilities.b.nextLong();
            tL_messages_createForumTopic.icon_color = l6cVar.F;
            tL_messages_createForumTopic.flags |= 1;
            i4 = ((e) l6cVar).currentAccount;
            ConnectionsManager.getInstance(i4).sendRequest(tL_messages_createForumTopic, new ov8(this, obj, deVar, (byte) 28));
            return;
        }
        if (i == 2) {
            String obj2 = l6cVar.e.getText() != null ? l6cVar.e.getText().toString() : null;
            if (TextUtils.isEmpty(obj2)) {
                Vibrator vibrator2 = (Vibrator) l6cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                bm.C3(l6cVar.e);
                return;
            }
            if (!l6cVar.x.title.equals(obj2) || l6cVar.x.icon_emoji_id != l6cVar.b) {
                TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic = new TL_forum.TL_messages_editForumTopic();
                tL_messages_editForumTopic.peer = l6cVar.getMessagesController().j1(l6cVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = l6cVar.x;
                tL_messages_editForumTopic.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(obj2)) {
                    tL_messages_editForumTopic.title = obj2;
                    tL_messages_editForumTopic.flags |= 1;
                }
                long j2 = l6cVar.x.icon_emoji_id;
                long j3 = l6cVar.b;
                if (j2 != j3) {
                    tL_messages_editForumTopic.icon_emoji_id = j3;
                    tL_messages_editForumTopic.flags |= 2;
                }
                i2 = ((e) l6cVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editForumTopic, new wg2((byte) 0));
            }
            if (l6cVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = l6cVar.x;
                if (tL_forumTopic2.id == 1 && (!r10.d.h) != tL_forumTopic2.hidden) {
                    TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic2 = new TL_forum.TL_messages_editForumTopic();
                    tL_messages_editForumTopic2.peer = l6cVar.getMessagesController().j1(l6cVar.a);
                    tL_messages_editForumTopic2.topic_id = l6cVar.x.id;
                    tL_messages_editForumTopic2.hidden = !l6cVar.d.d.h;
                    tL_messages_editForumTopic2.flags |= 8;
                    i3 = ((e) l6cVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_editForumTopic2, new wg2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = l6cVar.x;
            long j4 = l6cVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = tL_forumTopic3.flags;
            if (j4 != 0) {
                tL_forumTopic3.flags = i5 | 1;
            } else {
                tL_forumTopic3.flags = i5 & (-2);
            }
            tL_forumTopic3.title = obj2;
            if (l6cVar.d != null) {
                tL_forumTopic3.hidden = !r11.d.h;
            }
            f7c f7cVar = l6cVar.getMessagesController().j4;
            long j5 = l6cVar.a;
            f7cVar.getMessagesStorage().i2(j5, l6cVar.x, 35);
            f7cVar.y(-j5, true);
            l6cVar.finishFragment();
        }
    }
}
