// default package

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class b6c extends d6 {
    public final /* synthetic */ f6c a;

    public b6c(f6c f6cVar) {
        this.a = f6cVar;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        f6c f6cVar = this.a;
        if (i == -1) {
            f6cVar.finishFragment();
            return;
        }
        if (i == 1) {
            String obj = f6cVar.e.getText() == null ? null : f6cVar.e.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) f6cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                am.C3(f6cVar.e);
                return;
            }
            if (f6cVar.r) {
                return;
            }
            ce ceVar = new ce(3, null, f6cVar.getParentActivity());
            ceVar.r(500L);
            f6cVar.r = true;
            TL_forum.TL_messages_createForumTopic tL_messages_createForumTopic = new TL_forum.TL_messages_createForumTopic();
            tL_messages_createForumTopic.peer = f6cVar.getMessagesController().j1(f6cVar.a);
            tL_messages_createForumTopic.title = obj;
            long j = f6cVar.b;
            if (j != 0) {
                tL_messages_createForumTopic.icon_emoji_id = j;
                tL_messages_createForumTopic.flags |= 8;
            }
            tL_messages_createForumTopic.random_id = Utilities.b.nextLong();
            tL_messages_createForumTopic.icon_color = f6cVar.F;
            tL_messages_createForumTopic.flags |= 1;
            i4 = ((e) f6cVar).currentAccount;
            ConnectionsManager.getInstance(i4).sendRequest(tL_messages_createForumTopic, new fv8(this, obj, ceVar, (byte) 28));
            return;
        }
        if (i == 2) {
            String obj2 = f6cVar.e.getText() != null ? f6cVar.e.getText().toString() : null;
            if (TextUtils.isEmpty(obj2)) {
                Vibrator vibrator2 = (Vibrator) f6cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                am.C3(f6cVar.e);
                return;
            }
            if (!f6cVar.x.title.equals(obj2) || f6cVar.x.icon_emoji_id != f6cVar.b) {
                TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic = new TL_forum.TL_messages_editForumTopic();
                tL_messages_editForumTopic.peer = f6cVar.getMessagesController().j1(f6cVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = f6cVar.x;
                tL_messages_editForumTopic.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(obj2)) {
                    tL_messages_editForumTopic.title = obj2;
                    tL_messages_editForumTopic.flags |= 1;
                }
                long j2 = f6cVar.x.icon_emoji_id;
                long j3 = f6cVar.b;
                if (j2 != j3) {
                    tL_messages_editForumTopic.icon_emoji_id = j3;
                    tL_messages_editForumTopic.flags |= 2;
                }
                i2 = ((e) f6cVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editForumTopic, new vg2((byte) 0));
            }
            if (f6cVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = f6cVar.x;
                if (tL_forumTopic2.id == 1 && (!r10.d.h) != tL_forumTopic2.hidden) {
                    TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic2 = new TL_forum.TL_messages_editForumTopic();
                    tL_messages_editForumTopic2.peer = f6cVar.getMessagesController().j1(f6cVar.a);
                    tL_messages_editForumTopic2.topic_id = f6cVar.x.id;
                    tL_messages_editForumTopic2.hidden = !f6cVar.d.d.h;
                    tL_messages_editForumTopic2.flags |= 8;
                    i3 = ((e) f6cVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_editForumTopic2, new vg2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = f6cVar.x;
            long j4 = f6cVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = tL_forumTopic3.flags;
            if (j4 != 0) {
                tL_forumTopic3.flags = i5 | 1;
            } else {
                tL_forumTopic3.flags = i5 & (-2);
            }
            tL_forumTopic3.title = obj2;
            if (f6cVar.d != null) {
                tL_forumTopic3.hidden = !r11.d.h;
            }
            z6c z6cVar = f6cVar.getMessagesController().j4;
            long j5 = f6cVar.a;
            z6cVar.getMessagesStorage().i2(j5, f6cVar.x, 35);
            z6cVar.y(-j5, true);
            f6cVar.finishFragment();
        }
    }
}
