// default package

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r3c extends d6 {
    public final /* synthetic */ v3c a;

    public r3c(v3c v3cVar) {
        this.a = v3cVar;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        v3c v3cVar = this.a;
        if (i == -1) {
            v3cVar.finishFragment();
            return;
        }
        if (i == 1) {
            String obj = v3cVar.e.getText() == null ? null : v3cVar.e.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) v3cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                ol.A3(v3cVar.e);
                return;
            }
            if (v3cVar.r) {
                return;
            }
            pd pdVar = new pd(3, null, v3cVar.getParentActivity());
            pdVar.q(500L);
            v3cVar.r = true;
            TL_forum.TL_messages_createForumTopic tL_messages_createForumTopic = new TL_forum.TL_messages_createForumTopic();
            tL_messages_createForumTopic.peer = v3cVar.getMessagesController().j1(v3cVar.a);
            tL_messages_createForumTopic.title = obj;
            long j = v3cVar.b;
            if (j != 0) {
                tL_messages_createForumTopic.icon_emoji_id = j;
                tL_messages_createForumTopic.flags |= 8;
            }
            tL_messages_createForumTopic.random_id = Utilities.b.nextLong();
            tL_messages_createForumTopic.icon_color = v3cVar.F;
            tL_messages_createForumTopic.flags |= 1;
            i4 = ((e) v3cVar).currentAccount;
            ConnectionsManager.getInstance(i4).sendRequest(tL_messages_createForumTopic, new ss8(this, obj, pdVar, (byte) 26));
            return;
        }
        if (i == 2) {
            String obj2 = v3cVar.e.getText() != null ? v3cVar.e.getText().toString() : null;
            if (TextUtils.isEmpty(obj2)) {
                Vibrator vibrator2 = (Vibrator) v3cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                ol.A3(v3cVar.e);
                return;
            }
            if (!v3cVar.x.title.equals(obj2) || v3cVar.x.icon_emoji_id != v3cVar.b) {
                TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic = new TL_forum.TL_messages_editForumTopic();
                tL_messages_editForumTopic.peer = v3cVar.getMessagesController().j1(v3cVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = v3cVar.x;
                tL_messages_editForumTopic.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(obj2)) {
                    tL_messages_editForumTopic.title = obj2;
                    tL_messages_editForumTopic.flags |= 1;
                }
                long j2 = v3cVar.x.icon_emoji_id;
                long j3 = v3cVar.b;
                if (j2 != j3) {
                    tL_messages_editForumTopic.icon_emoji_id = j3;
                    tL_messages_editForumTopic.flags |= 2;
                }
                i2 = ((e) v3cVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editForumTopic, new ng2((byte) 0));
            }
            if (v3cVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = v3cVar.x;
                if (tL_forumTopic2.id == 1 && (!r10.d.h) != tL_forumTopic2.hidden) {
                    TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic2 = new TL_forum.TL_messages_editForumTopic();
                    tL_messages_editForumTopic2.peer = v3cVar.getMessagesController().j1(v3cVar.a);
                    tL_messages_editForumTopic2.topic_id = v3cVar.x.id;
                    tL_messages_editForumTopic2.hidden = !v3cVar.d.d.h;
                    tL_messages_editForumTopic2.flags |= 8;
                    i3 = ((e) v3cVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_editForumTopic2, new ng2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = v3cVar.x;
            long j4 = v3cVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = tL_forumTopic3.flags;
            if (j4 != 0) {
                tL_forumTopic3.flags = i5 | 1;
            } else {
                tL_forumTopic3.flags = i5 & (-2);
            }
            tL_forumTopic3.title = obj2;
            if (v3cVar.d != null) {
                tL_forumTopic3.hidden = !r11.d.h;
            }
            p4c p4cVar = v3cVar.getMessagesController().h4;
            long j5 = v3cVar.a;
            p4cVar.getMessagesStorage().h2(j5, v3cVar.x, 35);
            p4cVar.y(-j5, true);
            v3cVar.finishFragment();
        }
    }
}
