// default package

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f8c extends d6 {
    public final /* synthetic */ j8c a;

    public f8c(j8c j8cVar) {
        this.a = j8cVar;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        j8c j8cVar = this.a;
        if (i == -1) {
            j8cVar.finishFragment();
            return;
        }
        if (i == 1) {
            String obj = j8cVar.e.getText() == null ? null : j8cVar.e.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) j8cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                bm.C3(j8cVar.e);
                return;
            }
            if (j8cVar.r) {
                return;
            }
            de deVar = new de(3, null, j8cVar.getParentActivity());
            deVar.r(500L);
            j8cVar.r = true;
            TL_forum.TL_messages_createForumTopic tL_messages_createForumTopic = new TL_forum.TL_messages_createForumTopic();
            tL_messages_createForumTopic.peer = j8cVar.getMessagesController().j1(j8cVar.a);
            tL_messages_createForumTopic.title = obj;
            long j = j8cVar.b;
            if (j != 0) {
                tL_messages_createForumTopic.icon_emoji_id = j;
                tL_messages_createForumTopic.flags |= 8;
            }
            tL_messages_createForumTopic.random_id = Utilities.b.nextLong();
            tL_messages_createForumTopic.icon_color = j8cVar.F;
            tL_messages_createForumTopic.flags |= 1;
            i4 = ((e) j8cVar).currentAccount;
            ConnectionsManager.getInstance(i4).sendRequest(tL_messages_createForumTopic, new kw8(this, obj, deVar, (byte) 28));
            return;
        }
        if (i == 2) {
            String obj2 = j8cVar.e.getText() != null ? j8cVar.e.getText().toString() : null;
            if (TextUtils.isEmpty(obj2)) {
                Vibrator vibrator2 = (Vibrator) j8cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                bm.C3(j8cVar.e);
                return;
            }
            if (!j8cVar.x.title.equals(obj2) || j8cVar.x.icon_emoji_id != j8cVar.b) {
                TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic = new TL_forum.TL_messages_editForumTopic();
                tL_messages_editForumTopic.peer = j8cVar.getMessagesController().j1(j8cVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = j8cVar.x;
                tL_messages_editForumTopic.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(obj2)) {
                    tL_messages_editForumTopic.title = obj2;
                    tL_messages_editForumTopic.flags |= 1;
                }
                long j2 = j8cVar.x.icon_emoji_id;
                long j3 = j8cVar.b;
                if (j2 != j3) {
                    tL_messages_editForumTopic.icon_emoji_id = j3;
                    tL_messages_editForumTopic.flags |= 2;
                }
                i2 = ((e) j8cVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editForumTopic, new eh2((byte) 0));
            }
            if (j8cVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = j8cVar.x;
                if (tL_forumTopic2.id == 1 && (!r10.d.h) != tL_forumTopic2.hidden) {
                    TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic2 = new TL_forum.TL_messages_editForumTopic();
                    tL_messages_editForumTopic2.peer = j8cVar.getMessagesController().j1(j8cVar.a);
                    tL_messages_editForumTopic2.topic_id = j8cVar.x.id;
                    tL_messages_editForumTopic2.hidden = !j8cVar.d.d.h;
                    tL_messages_editForumTopic2.flags |= 8;
                    i3 = ((e) j8cVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_editForumTopic2, new eh2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = j8cVar.x;
            long j4 = j8cVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = tL_forumTopic3.flags;
            if (j4 != 0) {
                tL_forumTopic3.flags = i5 | 1;
            } else {
                tL_forumTopic3.flags = i5 & (-2);
            }
            tL_forumTopic3.title = obj2;
            if (j8cVar.d != null) {
                tL_forumTopic3.hidden = !r11.d.h;
            }
            d9c d9cVar = j8cVar.getMessagesController().j4;
            long j5 = j8cVar.a;
            d9cVar.getMessagesStorage().l2(j5, j8cVar.x, 35);
            d9cVar.y(-j5, true);
            j8cVar.finishFragment();
        }
    }
}
