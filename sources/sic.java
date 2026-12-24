// default package

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_createForumTopic;
import org.telegram.tlgen.TLMethod_messages_editForumTopic;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sic extends d6 {
    public final /* synthetic */ wic a;

    public sic(wic wicVar) {
        this.a = wicVar;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        wic wicVar = this.a;
        if (i == -1) {
            wicVar.finishFragment();
            return;
        }
        byte b = 1;
        if (i == 1) {
            String obj = wicVar.e.getText() == null ? null : wicVar.e.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) wicVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                cn.D3(wicVar.e);
                return;
            }
            if (wicVar.r) {
                return;
            }
            ef efVar = new ef(3, null, wicVar.getParentActivity());
            efVar.r(500L);
            wicVar.r = true;
            TLMethod_messages_createForumTopic tLMethod_messages_createForumTopic = new TLMethod_messages_createForumTopic();
            tLMethod_messages_createForumTopic.peer = wicVar.getMessagesController().m1(wicVar.a);
            tLMethod_messages_createForumTopic.title = obj;
            long j = wicVar.b;
            if (j != 0) {
                tLMethod_messages_createForumTopic.icon_emoji_id = j;
                tLMethod_messages_createForumTopic.flags |= 8;
            }
            tLMethod_messages_createForumTopic.random_id = Utilities.b.nextLong();
            tLMethod_messages_createForumTopic.icon_color = wicVar.I;
            tLMethod_messages_createForumTopic.flags |= 1;
            i4 = ((e) wicVar).currentAccount;
            ConnectionsManager.getInstance(i4).sendRequest(tLMethod_messages_createForumTopic, new w7c(this, obj, efVar, b));
            return;
        }
        if (i == 2) {
            String obj2 = wicVar.e.getText() != null ? wicVar.e.getText().toString() : null;
            if (TextUtils.isEmpty(obj2)) {
                Vibrator vibrator2 = (Vibrator) wicVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                cn.D3(wicVar.e);
                return;
            }
            if (!wicVar.x.title.equals(obj2) || wicVar.x.icon_emoji_id != wicVar.b) {
                TLMethod_messages_editForumTopic tLMethod_messages_editForumTopic = new TLMethod_messages_editForumTopic();
                tLMethod_messages_editForumTopic.peer = wicVar.getMessagesController().m1(wicVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = wicVar.x;
                tLMethod_messages_editForumTopic.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(obj2)) {
                    tLMethod_messages_editForumTopic.title = obj2;
                    tLMethod_messages_editForumTopic.flags |= 1;
                }
                long j2 = wicVar.x.icon_emoji_id;
                long j3 = wicVar.b;
                if (j2 != j3) {
                    tLMethod_messages_editForumTopic.icon_emoji_id = j3;
                    tLMethod_messages_editForumTopic.flags |= 2;
                }
                i2 = ((e) wicVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_editForumTopic, new lj2((byte) 0));
            }
            if (wicVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = wicVar.x;
                if (tL_forumTopic2.id == 1 && (!r10.d.h) != tL_forumTopic2.hidden) {
                    TLMethod_messages_editForumTopic tLMethod_messages_editForumTopic2 = new TLMethod_messages_editForumTopic();
                    tLMethod_messages_editForumTopic2.peer = wicVar.getMessagesController().m1(wicVar.a);
                    tLMethod_messages_editForumTopic2.topic_id = wicVar.x.id;
                    tLMethod_messages_editForumTopic2.hidden = !wicVar.d.d.h;
                    tLMethod_messages_editForumTopic2.flags |= 8;
                    i3 = ((e) wicVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_editForumTopic2, new lj2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = wicVar.x;
            long j4 = wicVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = tL_forumTopic3.flags;
            if (j4 != 0) {
                tL_forumTopic3.flags = i5 | 1;
            } else {
                tL_forumTopic3.flags = i5 & (-2);
            }
            tL_forumTopic3.title = obj2;
            if (wicVar.d != null) {
                tL_forumTopic3.hidden = !r11.d.h;
            }
            qjc qjcVar = wicVar.getMessagesController().m4;
            long j5 = wicVar.a;
            qjcVar.getMessagesStorage().l2(j5, wicVar.x, 35);
            qjcVar.z(-j5, true);
            wicVar.finishFragment();
        }
    }
}
