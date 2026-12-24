// default package

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_createForumTopic;
import org.telegram.tlgen.TLMethod_messages_editForumTopic;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class uac extends d6 {
    public final /* synthetic */ yac a;

    public uac(yac yacVar) {
        this.a = yacVar;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        yac yacVar = this.a;
        if (i == -1) {
            yacVar.finishFragment();
            return;
        }
        byte b = 1;
        if (i == 1) {
            String obj = yacVar.e.getText() == null ? null : yacVar.e.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) yacVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                bm.D3(yacVar.e);
                return;
            }
            if (yacVar.r) {
                return;
            }
            de deVar = new de(3, null, yacVar.getParentActivity());
            deVar.r(500L);
            yacVar.r = true;
            TLMethod_messages_createForumTopic tLMethod_messages_createForumTopic = new TLMethod_messages_createForumTopic();
            tLMethod_messages_createForumTopic.peer = yacVar.getMessagesController().l1(yacVar.a);
            tLMethod_messages_createForumTopic.title = obj;
            long j = yacVar.b;
            if (j != 0) {
                tLMethod_messages_createForumTopic.icon_emoji_id = j;
                tLMethod_messages_createForumTopic.flags |= 8;
            }
            tLMethod_messages_createForumTopic.random_id = Utilities.b.nextLong();
            tLMethod_messages_createForumTopic.icon_color = yacVar.F;
            tLMethod_messages_createForumTopic.flags |= 1;
            i4 = ((e) yacVar).currentAccount;
            ConnectionsManager.getInstance(i4).sendRequest(tLMethod_messages_createForumTopic, new zzb(this, obj, deVar, b));
            return;
        }
        if (i == 2) {
            String obj2 = yacVar.e.getText() != null ? yacVar.e.getText().toString() : null;
            if (TextUtils.isEmpty(obj2)) {
                Vibrator vibrator2 = (Vibrator) yacVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                bm.D3(yacVar.e);
                return;
            }
            if (!yacVar.x.title.equals(obj2) || yacVar.x.icon_emoji_id != yacVar.b) {
                TLMethod_messages_editForumTopic tLMethod_messages_editForumTopic = new TLMethod_messages_editForumTopic();
                tLMethod_messages_editForumTopic.peer = yacVar.getMessagesController().l1(yacVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = yacVar.x;
                tLMethod_messages_editForumTopic.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(obj2)) {
                    tLMethod_messages_editForumTopic.title = obj2;
                    tLMethod_messages_editForumTopic.flags |= 1;
                }
                long j2 = yacVar.x.icon_emoji_id;
                long j3 = yacVar.b;
                if (j2 != j3) {
                    tLMethod_messages_editForumTopic.icon_emoji_id = j3;
                    tLMethod_messages_editForumTopic.flags |= 2;
                }
                i2 = ((e) yacVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_editForumTopic, new eh2((byte) 0));
            }
            if (yacVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = yacVar.x;
                if (tL_forumTopic2.id == 1 && (!r10.d.h) != tL_forumTopic2.hidden) {
                    TLMethod_messages_editForumTopic tLMethod_messages_editForumTopic2 = new TLMethod_messages_editForumTopic();
                    tLMethod_messages_editForumTopic2.peer = yacVar.getMessagesController().l1(yacVar.a);
                    tLMethod_messages_editForumTopic2.topic_id = yacVar.x.id;
                    tLMethod_messages_editForumTopic2.hidden = !yacVar.d.d.h;
                    tLMethod_messages_editForumTopic2.flags |= 8;
                    i3 = ((e) yacVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_editForumTopic2, new eh2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = yacVar.x;
            long j4 = yacVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = tL_forumTopic3.flags;
            if (j4 != 0) {
                tL_forumTopic3.flags = i5 | 1;
            } else {
                tL_forumTopic3.flags = i5 & (-2);
            }
            tL_forumTopic3.title = obj2;
            if (yacVar.d != null) {
                tL_forumTopic3.hidden = !r11.d.h;
            }
            sbc sbcVar = yacVar.getMessagesController().j4;
            long j5 = yacVar.a;
            sbcVar.getMessagesStorage().l2(j5, yacVar.x, 35);
            sbcVar.z(-j5, true);
            yacVar.finishFragment();
        }
    }
}
