// default package

import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class d9c extends zg0 {
    public static final int[] w = new int[5];
    public wo6 a;
    public wo6 b;
    public LongSparseIntArray c;
    public LongSparseIntArray d;
    public wo6 e;
    public wo6 f;
    public LongSparseLongArray h;
    public LongSparseIntArray n;
    public LongSparseIntArray r;
    public wo6 s;

    public static long p(int i, long j) {
        return j + (i << 12);
    }

    public final void A(int i, long j, boolean z) {
        TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic = new TL_forum.TL_messages_editForumTopic();
        long j2 = -j;
        tL_messages_editForumTopic.peer = getMessagesController().j1(j2);
        tL_messages_editForumTopic.topic_id = i;
        tL_messages_editForumTopic.flags = 8;
        tL_messages_editForumTopic.hidden = !z;
        TLRPC.TL_forumTopic f = f(j, i);
        if (f != null) {
            boolean z2 = tL_messages_editForumTopic.hidden;
            f.hidden = z2;
            if (z2) {
                f.closed = true;
            }
            D(j2, f, 44);
            getMessagesStorage().l2(j2, f, 44);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_editForumTopic, null);
    }

    public final int B(int i, long j, long j2, boolean z) {
        long j3 = -j;
        TLRPC.TL_forumTopic f = f(j3, j2);
        if (f == null) {
            return -1;
        }
        if (z) {
            i += f.unread_poll_votes_count;
            f.unread_poll_votes_count = i;
            if (i < 0) {
                i = 0;
                f.unread_poll_votes_count = 0;
            }
        } else {
            f.unread_poll_votes_count = i;
        }
        y(j3, true);
        return i;
    }

    public final int C(int i, long j, long j2, boolean z) {
        long j3 = -j;
        TLRPC.TL_forumTopic f = f(j3, j2);
        if (f == null) {
            return -1;
        }
        if (z) {
            i += f.unread_reactions_count;
            f.unread_reactions_count = i;
            if (i < 0) {
                i = 0;
                f.unread_reactions_count = 0;
            }
        } else {
            f.unread_reactions_count = i;
        }
        y(j3, true);
        return i;
    }

    public final void D(long j, TLRPC.TL_forumTopic tL_forumTopic, int i) {
        long j2 = -j;
        TLRPC.TL_forumTopic f = f(j2, tL_forumTopic.id);
        if (f != null) {
            if ((i & 1) != 0) {
                f.title = tL_forumTopic.title;
            }
            if ((i & 2) != 0) {
                f.icon_emoji_id = tL_forumTopic.icon_emoji_id;
            }
            if ((i & 8) != 0) {
                f.closed = tL_forumTopic.closed;
            }
            if ((i & 4) != 0) {
                f.pinned = tL_forumTopic.pinned;
            }
            if ((i & 32) != 0) {
                f.hidden = tL_forumTopic.hidden;
            }
            y(j2, true);
        }
    }

    public final void E(ArrayList arrayList, long j) {
        if (j > 0) {
            return;
        }
        long j2 = -j;
        bm.f3(new t8c(this, j, arrayList, bf2.p0(getMessagesController().M0(Long.valueOf(j2))), j2, (byte) 0));
    }

    public final void a(long j, ArrayList arrayList, boolean z) {
        if (arrayList != null) {
            ArrayList l = l(j);
            byte b = 0;
            boolean z2 = true;
            if (l != null) {
                boolean z3 = false;
                for (int i = 0; i < l.size(); i++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) l.get(i);
                    if (tL_forumTopic != null) {
                        int indexOf = arrayList.indexOf(Integer.valueOf(tL_forumTopic.id));
                        boolean z4 = indexOf >= 0;
                        if (tL_forumTopic.pinned != z4 || (z4 && tL_forumTopic.pinnedOrder != indexOf)) {
                            tL_forumTopic.pinned = z4;
                            tL_forumTopic.pinnedOrder = indexOf;
                            getMessagesStorage().l2(j, tL_forumTopic, 4);
                            z3 = true;
                        }
                    }
                }
                z2 = z3;
            }
            if (z && z2) {
                bm.f3(new s8c(this, b));
            }
        }
    }

    public final void b() {
        bm.f3(new s8c(this, (byte) 1));
    }

    public final void c(int i, int i2, long j) {
        TL_forum.TL_messages_deleteTopicHistory tL_messages_deleteTopicHistory = new TL_forum.TL_messages_deleteTopicHistory();
        long j2 = -j;
        tL_messages_deleteTopicHistory.peer = getMessagesController().j1(j2);
        tL_messages_deleteTopicHistory.top_msg_id = i;
        if (i2 == 0) {
            cm7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new hk7(messagesStorage, j2, i, (byte) 2));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_deleteTopicHistory, new y8c(this, j, i));
    }

    public final void d(ArrayList arrayList, long j) {
        ArrayList arrayList2 = (ArrayList) this.a.f(j);
        wo6 wo6Var = (wo6) this.b.f(j);
        if (wo6Var != null && arrayList2 != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                long intValue = ((Integer) arrayList.get(i)).intValue();
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) wo6Var.f(intValue);
                wo6Var.l(intValue);
                if (tL_forumTopic != null) {
                    this.e.l(p(tL_forumTopic.top_message, j));
                    arrayList2.remove(tL_forumTopic);
                }
            }
            y(j, true);
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            c(((Integer) arrayList.get(i2)).intValue(), 0, j);
        }
    }

    public final boolean e(long j) {
        return this.d.get(j, 0) == 1;
    }

    public final TLRPC.TL_forumTopic f(long j, long j2) {
        wo6 wo6Var = (wo6) this.b.f(j);
        if (wo6Var == null) {
            return null;
        }
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) wo6Var.f(j2);
        if (tL_forumTopic != null || !getMessagesController().B2(-j)) {
            return tL_forumTopic;
        }
        int i = ps4.a;
        return (TLRPC.TL_forumTopic) wo6Var.f((int) (j2 ^ (j2 >>> 32)));
    }

    public final ArrayList g(long j) {
        ArrayList l = l(j);
        ArrayList arrayList = new ArrayList();
        if (l != null) {
            for (int i = 0; i < l.size(); i++) {
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) l.get(i);
                if (tL_forumTopic != null && tL_forumTopic.pinned) {
                    arrayList.add(Integer.valueOf(tL_forumTopic.id));
                }
            }
        }
        return arrayList;
    }

    public final void h(long j) {
        ArrayList arrayList = (ArrayList) this.a.f(j);
        int[] iArr = w;
        Arrays.fill(iArr, 0);
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i);
                iArr[0] = iArr[0] + (tL_forumTopic.unread_count > 0 ? 1 : 0);
                iArr[1] = iArr[1] + (tL_forumTopic.unread_mentions_count > 0 ? 1 : 0);
                iArr[2] = iArr[2] + (tL_forumTopic.unread_reactions_count <= 0 ? 0 : 1);
                if (!getMessagesController().p2(-j, tL_forumTopic.id, null)) {
                    iArr[3] = iArr[3] + tL_forumTopic.unread_count;
                }
                iArr[4] = iArr[4] + tL_forumTopic.unread_poll_votes_count;
            }
        }
    }

    public final CharSequence i(TLRPC.Chat chat, db7 db7Var, TextPaint textPaint) {
        return j(chat, db7Var, textPaint, null);
    }

    public final CharSequence j(TLRPC.Chat chat, db7 db7Var, TextPaint textPaint, Drawable[] drawableArr) {
        TLRPC.TL_forumTopic f;
        TLRPC.MessageReplyHeader messageReplyHeader = db7Var.k.reply_to;
        if (messageReplyHeader == null) {
            return null;
        }
        int i = messageReplyHeader.reply_to_top_id;
        if (i == 0) {
            i = messageReplyHeader.reply_to_msg_id;
        }
        if (i == 0 || (f = f(chat.id, i)) == null) {
            return null;
        }
        return ps4.j(f, textPaint, drawableArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(long j, long j2) {
        TLRPC.TL_messages_getReplies tL_messages_getReplies;
        TLRPC.TL_forumTopic f = f(-j, j2);
        if (f == null || f.totalMessagesCount != 0) {
            return;
        }
        if (getMessagesController().B2(j)) {
            TLRPC.TL_messages_getSavedHistory tL_messages_getSavedHistory = new TLRPC.TL_messages_getSavedHistory();
            tL_messages_getSavedHistory.peer = getMessagesController().j1(j2);
            tL_messages_getSavedHistory.parent_peer = getMessagesController().j1(j);
            tL_messages_getSavedHistory.limit = 1;
            tL_messages_getReplies = tL_messages_getSavedHistory;
        } else {
            TLRPC.TL_messages_getReplies tL_messages_getReplies2 = new TLRPC.TL_messages_getReplies();
            tL_messages_getReplies2.peer = getMessagesController().j1(j);
            tL_messages_getReplies2.msg_id = (int) j2;
            tL_messages_getReplies2.limit = 1;
            tL_messages_getReplies = tL_messages_getReplies2;
        }
        getConnectionsManager().sendRequest(tL_messages_getReplies, new xv6(this, f, j, j2, (byte) 3));
    }

    public final ArrayList l(long j) {
        return (ArrayList) this.a.f(j);
    }

    public final void m(final long j, final long j2, final w40 w40Var) {
        cm7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new bh2((Object) messagesStorage, -j, (Object) new Consumer() { // from class: p8c
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void x(Object obj) {
                d9c d9cVar = d9c.this;
                d9cVar.getClass();
                bm.f3(new a05(d9cVar, j, (ArrayList) obj, j2, w40Var));
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$-CC.$default$andThen(this, consumer);
            }
        }, (byte) 5));
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x009c, code lost:
    
        if (r0.c == 0) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(final int i, final long j, final boolean z) {
        TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics;
        wo6 wo6Var = this.s;
        LongSparseIntArray longSparseIntArray = this.c;
        int i2 = 0;
        if (longSparseIntArray.get(j, 0) != 0) {
            return;
        }
        if (o21.a) {
            cg4.b("load topics " + j + " fromCache=" + z + " loadType=" + i);
        }
        longSparseIntArray.put(j, 1);
        if (z) {
            cm7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new bh2((Object) messagesStorage, -j, (Object) new Consumer() { // from class: u8c
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void x(Object obj) {
                    final ArrayList arrayList = (ArrayList) obj;
                    final d9c d9cVar = d9c.this;
                    final long j2 = j;
                    final boolean z2 = z;
                    final byte b = i;
                    bm.f3(new Runnable() { // from class: w8c
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z3 = o21.a;
                            long j3 = j2;
                            ArrayList arrayList2 = arrayList;
                            if (z3) {
                                o40.q(arrayList2 == null ? 0 : arrayList2.size(), ft8.o(j3, "loaded from cache ", " topics_count="));
                            }
                            d9c d9cVar2 = d9c.this;
                            d9cVar2.c.put(j3, 0);
                            d9cVar2.u(j3, arrayList2, null, z2, b, -1);
                            d9cVar2.y(j3, true);
                        }
                    });
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$-CC.$default$andThen(this, consumer);
                }
            }, (byte) 5));
            return;
        }
        long j2 = -j;
        if (getMessagesController().B2(j2)) {
            TLRPC.TL_messages_getSavedDialogs tL_messages_getSavedDialogs = new TLRPC.TL_messages_getSavedDialogs();
            tL_messages_getSavedDialogs.parent_peer = oj7.s1(this.currentAccount).j1(j2);
            tL_messages_getSavedDialogs.flags |= 2;
            b9c b9cVar = (b9c) wo6Var.f(j);
            if (b9cVar == null) {
                b9cVar = new b9c();
            }
            long j3 = 0;
            if (i != 0 && i != 3) {
                if (i != 1) {
                    tL_messages_getForumTopics = tL_messages_getSavedDialogs;
                } else {
                    tL_messages_getSavedDialogs.limit = 100;
                    tL_messages_getSavedDialogs.offset_date = b9cVar.b;
                    tL_messages_getSavedDialogs.offset_id = b9cVar.a;
                    tL_messages_getSavedDialogs.offset_peer = oj7.s1(this.currentAccount).j1(b9cVar.c);
                    tL_messages_getForumTopics = tL_messages_getSavedDialogs;
                    if (o21.a) {
                        StringBuilder sb = new StringBuilder("offset_date=");
                        sb.append(b9cVar.b);
                        sb.append(" offset_id=");
                        sb.append(b9cVar.a);
                        sb.append(" offset_topic=");
                        ft8.r(b9cVar.c, sb);
                        tL_messages_getForumTopics = tL_messages_getSavedDialogs;
                    }
                }
            }
            ArrayList l = l(j);
            tL_messages_getSavedDialogs.limit = 20;
            tL_messages_getSavedDialogs.offset_id = ConnectionsManager.DEFAULT_DATACENTER_ID;
            tL_messages_getSavedDialogs.offset_date = 0;
            tL_messages_getSavedDialogs.offset_peer = new TLRPC.TL_inputPeerEmpty();
            if (l != null) {
                int min = Math.min(l.size(), 20);
                if (l.size() >= min) {
                    long j4 = 0;
                    while (i2 < min) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) l.get(i2);
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        if (message != null && message.id == tL_forumTopic.top_message) {
                            long j5 = (message.flags & 32768) != 0 ? message.edit_date : message.date;
                            if (tL_forumTopic.pinned) {
                                j3 = 1;
                            }
                            j4 = sy6.r(sy6.r(sy6.r(sy6.r(j4, j3), Math.abs(si3.n(tL_forumTopic.from_id))), tL_forumTopic.top_message), j5);
                            i2++;
                            j3 = 0;
                        }
                    }
                    j3 = j4;
                }
                tL_messages_getSavedDialogs.hash = j3;
                tL_messages_getForumTopics = tL_messages_getSavedDialogs;
            }
            j3 = 0;
            tL_messages_getSavedDialogs.hash = j3;
            tL_messages_getForumTopics = tL_messages_getSavedDialogs;
        } else {
            TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics2 = new TL_forum.TL_messages_getForumTopics();
            tL_messages_getForumTopics2.peer = getMessagesController().j1(j2);
            tL_messages_getForumTopics = tL_messages_getForumTopics2;
            if (i == 0) {
                tL_messages_getForumTopics2.limit = 20;
                tL_messages_getForumTopics = tL_messages_getForumTopics2;
            } else if (i == 1) {
                tL_messages_getForumTopics2.limit = 100;
                b9c b9cVar2 = (b9c) wo6Var.f(j);
                if (b9cVar2 == null) {
                    b9cVar2 = new b9c();
                }
                tL_messages_getForumTopics2.offset_date = b9cVar2.b;
                tL_messages_getForumTopics2.offset_id = b9cVar2.a;
                tL_messages_getForumTopics2.offset_topic = (int) b9cVar2.c;
                tL_messages_getForumTopics = tL_messages_getForumTopics2;
                if (o21.a) {
                    StringBuilder sb2 = new StringBuilder("offset_date=");
                    sb2.append(b9cVar2.b);
                    sb2.append(" offset_id=");
                    sb2.append(b9cVar2.a);
                    sb2.append(" offset_topic=");
                    ft8.r(b9cVar2.c, sb2);
                    tL_messages_getForumTopics = tL_messages_getForumTopics2;
                }
            }
        }
        getConnectionsManager().sendRequest(tL_messages_getForumTopics, new RequestDelegate() { // from class: v8c
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final wo6 wo6Var2 = new wo6();
                boolean z2 = tLObject instanceof TLRPC.TL_messages_savedDialogs;
                final d9c d9cVar = d9c.this;
                final long j6 = j;
                final byte b = i;
                int i3 = 0;
                if (z2) {
                    final TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject;
                    while (i3 < tL_messages_savedDialogs.messages.size()) {
                        wo6Var2.k(tL_messages_savedDialogs.messages.get(i3).id, tL_messages_savedDialogs.messages.get(i3));
                        i3++;
                    }
                    final byte b2 = 0;
                    bm.f3(new Runnable() { // from class: x8c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            TLRPC.messages_SavedDialogs messages_saveddialogs = tL_messages_savedDialogs;
                            switch (b3) {
                                case 0:
                                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs2 = (TLRPC.TL_messages_savedDialogs) messages_saveddialogs;
                                    d9c d9cVar2 = d9cVar;
                                    d9cVar2.getMessagesStorage().q1(tL_messages_savedDialogs2.users, tL_messages_savedDialogs2.chats, true, true);
                                    d9cVar2.getMessagesController().k4(tL_messages_savedDialogs2.users, false);
                                    d9cVar2.getMessagesController().d4(tL_messages_savedDialogs2.chats, false);
                                    LongSparseIntArray longSparseIntArray2 = d9cVar2.c;
                                    long j7 = j6;
                                    longSparseIntArray2.put(j7, 0);
                                    ArrayList l2 = ps4.l(tL_messages_savedDialogs2.dialogs);
                                    int size = tL_messages_savedDialogs2.dialogs.size();
                                    wo6 wo6Var3 = wo6Var2;
                                    byte b4 = b;
                                    d9cVar2.u(j7, l2, wo6Var3, false, b4, size);
                                    d9cVar2.y(j7, true);
                                    d9cVar2.getMessagesStorage().G1(d9cVar2.getConnectionsManager().getCurrentTime(), -j7, (List) d9cVar2.a.f(j7), true);
                                    d9cVar2.getMessagesStorage().n1(tL_messages_savedDialogs2.messages, false, true, false, 0, false, 0, 0L);
                                    if (!tL_messages_savedDialogs2.dialogs.isEmpty() && b4 == 1) {
                                        TLRPC.TL_monoForumDialog tL_monoForumDialog = (TLRPC.TL_monoForumDialog) o40.h(1, tL_messages_savedDialogs2.dialogs);
                                        TLRPC.Message message2 = (TLRPC.Message) wo6Var3.f(tL_monoForumDialog.top_message);
                                        d9cVar2.x(tL_monoForumDialog.top_message, message2 != null ? message2.date : 0, j7, si3.n(tL_monoForumDialog.peer));
                                        break;
                                    } else if (d9cVar2.l(j7) == null || d9cVar2.l(j7).size() < tL_messages_savedDialogs2.dialogs.size()) {
                                        d9cVar2.s.l(j7);
                                        d9cVar2.o(j7);
                                        break;
                                    }
                                    break;
                                default:
                                    TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice = (TLRPC.TL_messages_savedDialogsSlice) messages_saveddialogs;
                                    d9c d9cVar3 = d9cVar;
                                    d9cVar3.getMessagesStorage().q1(tL_messages_savedDialogsSlice.users, tL_messages_savedDialogsSlice.chats, true, true);
                                    d9cVar3.getMessagesController().k4(tL_messages_savedDialogsSlice.users, false);
                                    d9cVar3.getMessagesController().d4(tL_messages_savedDialogsSlice.chats, false);
                                    LongSparseIntArray longSparseIntArray3 = d9cVar3.c;
                                    long j8 = j6;
                                    longSparseIntArray3.put(j8, 0);
                                    ArrayList l3 = ps4.l(tL_messages_savedDialogsSlice.dialogs);
                                    int i4 = tL_messages_savedDialogsSlice.count;
                                    wo6 wo6Var4 = wo6Var2;
                                    byte b5 = b;
                                    d9cVar3.u(j8, l3, wo6Var4, false, b5, i4);
                                    d9cVar3.y(j8, true);
                                    d9cVar3.getMessagesStorage().G1(d9cVar3.getConnectionsManager().getCurrentTime(), -j8, (List) d9cVar3.a.f(j8), true);
                                    d9cVar3.getMessagesStorage().n1(tL_messages_savedDialogsSlice.messages, false, true, false, 0, false, 0, 0L);
                                    if (!tL_messages_savedDialogsSlice.dialogs.isEmpty() && b5 == 1) {
                                        TLRPC.TL_monoForumDialog tL_monoForumDialog2 = (TLRPC.TL_monoForumDialog) o40.h(1, tL_messages_savedDialogsSlice.dialogs);
                                        TLRPC.Message message3 = (TLRPC.Message) wo6Var4.f(tL_monoForumDialog2.top_message);
                                        d9cVar3.x(tL_monoForumDialog2.top_message, message3 != null ? message3.date : 0, j8, si3.n(tL_monoForumDialog2.peer));
                                        break;
                                    } else if (d9cVar3.l(j8) == null || d9cVar3.l(j8).size() < tL_messages_savedDialogsSlice.count) {
                                        d9cVar3.s.l(j8);
                                        d9cVar3.o(j8);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (tLObject instanceof TLRPC.TL_messages_savedDialogsSlice) {
                    final TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice = (TLRPC.TL_messages_savedDialogsSlice) tLObject;
                    while (i3 < tL_messages_savedDialogsSlice.messages.size()) {
                        wo6Var2.k(tL_messages_savedDialogsSlice.messages.get(i3).id, tL_messages_savedDialogsSlice.messages.get(i3));
                        i3++;
                    }
                    final byte b3 = 1;
                    bm.f3(new Runnable() { // from class: x8c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            TLRPC.messages_SavedDialogs messages_saveddialogs = tL_messages_savedDialogsSlice;
                            switch (b32) {
                                case 0:
                                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs2 = (TLRPC.TL_messages_savedDialogs) messages_saveddialogs;
                                    d9c d9cVar2 = d9cVar;
                                    d9cVar2.getMessagesStorage().q1(tL_messages_savedDialogs2.users, tL_messages_savedDialogs2.chats, true, true);
                                    d9cVar2.getMessagesController().k4(tL_messages_savedDialogs2.users, false);
                                    d9cVar2.getMessagesController().d4(tL_messages_savedDialogs2.chats, false);
                                    LongSparseIntArray longSparseIntArray2 = d9cVar2.c;
                                    long j7 = j6;
                                    longSparseIntArray2.put(j7, 0);
                                    ArrayList l2 = ps4.l(tL_messages_savedDialogs2.dialogs);
                                    int size = tL_messages_savedDialogs2.dialogs.size();
                                    wo6 wo6Var3 = wo6Var2;
                                    byte b4 = b;
                                    d9cVar2.u(j7, l2, wo6Var3, false, b4, size);
                                    d9cVar2.y(j7, true);
                                    d9cVar2.getMessagesStorage().G1(d9cVar2.getConnectionsManager().getCurrentTime(), -j7, (List) d9cVar2.a.f(j7), true);
                                    d9cVar2.getMessagesStorage().n1(tL_messages_savedDialogs2.messages, false, true, false, 0, false, 0, 0L);
                                    if (!tL_messages_savedDialogs2.dialogs.isEmpty() && b4 == 1) {
                                        TLRPC.TL_monoForumDialog tL_monoForumDialog = (TLRPC.TL_monoForumDialog) o40.h(1, tL_messages_savedDialogs2.dialogs);
                                        TLRPC.Message message2 = (TLRPC.Message) wo6Var3.f(tL_monoForumDialog.top_message);
                                        d9cVar2.x(tL_monoForumDialog.top_message, message2 != null ? message2.date : 0, j7, si3.n(tL_monoForumDialog.peer));
                                        break;
                                    } else if (d9cVar2.l(j7) == null || d9cVar2.l(j7).size() < tL_messages_savedDialogs2.dialogs.size()) {
                                        d9cVar2.s.l(j7);
                                        d9cVar2.o(j7);
                                        break;
                                    }
                                    break;
                                default:
                                    TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice2 = (TLRPC.TL_messages_savedDialogsSlice) messages_saveddialogs;
                                    d9c d9cVar3 = d9cVar;
                                    d9cVar3.getMessagesStorage().q1(tL_messages_savedDialogsSlice2.users, tL_messages_savedDialogsSlice2.chats, true, true);
                                    d9cVar3.getMessagesController().k4(tL_messages_savedDialogsSlice2.users, false);
                                    d9cVar3.getMessagesController().d4(tL_messages_savedDialogsSlice2.chats, false);
                                    LongSparseIntArray longSparseIntArray3 = d9cVar3.c;
                                    long j8 = j6;
                                    longSparseIntArray3.put(j8, 0);
                                    ArrayList l3 = ps4.l(tL_messages_savedDialogsSlice2.dialogs);
                                    int i4 = tL_messages_savedDialogsSlice2.count;
                                    wo6 wo6Var4 = wo6Var2;
                                    byte b5 = b;
                                    d9cVar3.u(j8, l3, wo6Var4, false, b5, i4);
                                    d9cVar3.y(j8, true);
                                    d9cVar3.getMessagesStorage().G1(d9cVar3.getConnectionsManager().getCurrentTime(), -j8, (List) d9cVar3.a.f(j8), true);
                                    d9cVar3.getMessagesStorage().n1(tL_messages_savedDialogsSlice2.messages, false, true, false, 0, false, 0, 0L);
                                    if (!tL_messages_savedDialogsSlice2.dialogs.isEmpty() && b5 == 1) {
                                        TLRPC.TL_monoForumDialog tL_monoForumDialog2 = (TLRPC.TL_monoForumDialog) o40.h(1, tL_messages_savedDialogsSlice2.dialogs);
                                        TLRPC.Message message3 = (TLRPC.Message) wo6Var4.f(tL_monoForumDialog2.top_message);
                                        d9cVar3.x(tL_monoForumDialog2.top_message, message3 != null ? message3.date : 0, j8, si3.n(tL_monoForumDialog2.peer));
                                        break;
                                    } else if (d9cVar3.l(j8) == null || d9cVar3.l(j8).size() < tL_messages_savedDialogsSlice2.count) {
                                        d9cVar3.s.l(j8);
                                        d9cVar3.o(j8);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (tLObject instanceof TLRPC.TL_messages_savedDialogsNotModified) {
                    bm.f3(new lfb(d9cVar, j6, (TLRPC.TL_messages_savedDialogsNotModified) tLObject, (byte) 6));
                    return;
                }
                if (!(tLObject instanceof TLRPC.TL_messages_forumTopics)) {
                    bm.f3(new r8c(d9cVar, j6, (byte) 0));
                    return;
                }
                final TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
                while (i3 < tL_messages_forumTopics.messages.size()) {
                    wo6Var2.k(tL_messages_forumTopics.messages.get(i3).id, tL_messages_forumTopics.messages.get(i3));
                    i3++;
                }
                bm.f3(new Runnable() { // from class: q8c
                    @Override // java.lang.Runnable
                    public final void run() {
                        d9c d9cVar2 = d9c.this;
                        cm7 messagesStorage2 = d9cVar2.getMessagesStorage();
                        TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = tL_messages_forumTopics;
                        messagesStorage2.q1(tL_messages_forumTopics2.users, tL_messages_forumTopics2.chats, true, true);
                        d9cVar2.getMessagesController().k4(tL_messages_forumTopics2.users, false);
                        d9cVar2.getMessagesController().d4(tL_messages_forumTopics2.chats, false);
                        LongSparseIntArray longSparseIntArray2 = d9cVar2.c;
                        long j7 = j6;
                        longSparseIntArray2.put(j7, 0);
                        TLRPC.TL_messages_forumTopics tL_messages_forumTopics3 = tL_messages_forumTopics;
                        ArrayList<Long> arrayList = tL_messages_forumTopics3.top_icons;
                        if (arrayList != null) {
                            d9cVar2.f.k(j7, arrayList);
                            d9cVar2.h.put(j7, System.currentTimeMillis());
                        }
                        ArrayList<TLRPC.TL_forumTopic> arrayList2 = tL_messages_forumTopics3.topics;
                        int i4 = tL_messages_forumTopics2.count;
                        wo6 wo6Var3 = wo6Var2;
                        byte b4 = b;
                        d9cVar2.u(j7, arrayList2, wo6Var3, false, b4, i4);
                        d9cVar2.y(j7, true);
                        d9cVar2.getMessagesStorage().G1(d9cVar2.getConnectionsManager().getCurrentTime(), -j7, (List) d9cVar2.a.f(j7), true);
                        d9cVar2.getMessagesStorage().n1(tL_messages_forumTopics3.messages, false, true, false, 0, false, 0, 0L);
                        if (!tL_messages_forumTopics3.topics.isEmpty() && b4 == 1) {
                            TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) o40.h(1, tL_messages_forumTopics3.topics);
                            TLRPC.Message message2 = (TLRPC.Message) wo6Var3.f(tL_forumTopic2.top_message);
                            d9cVar2.x(tL_forumTopic2.top_message, message2 != null ? message2.date : 0, j7, tL_forumTopic2.id);
                        } else if (d9cVar2.l(j7) == null || d9cVar2.l(j7).size() < tL_messages_forumTopics3.count) {
                            d9cVar2.s.l(j7);
                            d9cVar2.o(j7);
                        }
                    }
                });
            }
        });
    }

    public final void o(long j) {
        n(1, j, false);
    }

    public final void q(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        wo6 wo6Var = this.a;
        wo6 wo6Var2 = this.b;
        long j2 = -j;
        wo6 wo6Var3 = (wo6) wo6Var2.f(j2);
        if (f(j2, tL_forumTopic.id) != null) {
            return;
        }
        if (wo6Var3 == null) {
            wo6Var3 = new wo6();
            wo6Var2.k(j2, wo6Var3);
        }
        ArrayList arrayList = (ArrayList) wo6Var.f(j2);
        if (arrayList == null) {
            arrayList = jo4.s(wo6Var, j2);
        }
        wo6Var3.k(tL_forumTopic.id, tL_forumTopic);
        arrayList.add(tL_forumTopic);
        if (z) {
            getMessagesStorage().G1(getConnectionsManager().getCurrentTime(), j, Collections.singletonList(tL_forumTopic), false);
        }
        y(j2, true);
    }

    public final void r(long j, TL_update.TL_updateEditForumTopic tL_updateEditForumTopic) {
        int i;
        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
        tL_forumTopic.id = tL_updateEditForumTopic.topic_id;
        int i2 = tL_updateEditForumTopic.flags;
        if ((i2 & 1) != 0) {
            tL_forumTopic.title = tL_updateEditForumTopic.title;
            i = 1;
        } else {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            tL_forumTopic.icon_emoji_id = tL_updateEditForumTopic.icon_emoji_id;
            i |= 2;
        }
        if ((i2 & 4) != 0) {
            tL_forumTopic.closed = tL_updateEditForumTopic.closed;
            i |= 8;
        }
        if ((i2 & 8) != 0) {
            tL_forumTopic.hidden = tL_updateEditForumTopic.hidden;
            i |= 32;
        }
        if (i == 0) {
            return;
        }
        D(j, tL_forumTopic, i);
        getMessagesStorage().l2(j, tL_forumTopic, i);
    }

    public final void s(long j, long j2) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(bm7.a(-j, j2));
        bm.f3(new cpb((Object) this, (Object) arrayList, (byte) 12));
    }

    public final void t(long j, int i, boolean z, e eVar) {
        TL_forum.TL_messages_updatePinnedForumTopic tL_messages_updatePinnedForumTopic = new TL_forum.TL_messages_updatePinnedForumTopic();
        tL_messages_updatePinnedForumTopic.peer = getMessagesController().j1(-j);
        tL_messages_updatePinnedForumTopic.topic_id = i;
        tL_messages_updatePinnedForumTopic.pinned = z;
        ArrayList g = g(j);
        ArrayList arrayList = new ArrayList(g);
        arrayList.remove(Integer.valueOf(i));
        if (z) {
            arrayList.add(0, Integer.valueOf(i));
        }
        a(j, arrayList, true);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_updatePinnedForumTopic, new ou0((Object) this, (Object) eVar, j, (Object) g, (byte) 7));
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x0268, code lost:
    
        if (r29 != 3) goto L122;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(long j, ArrayList arrayList, wo6 wo6Var, boolean z, int i, int i2) {
        wo6 wo6Var2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        boolean z2;
        ArrayList arrayList4;
        ?? r1;
        wo6 wo6Var3;
        String str;
        TLRPC.TL_forumTopic tL_forumTopic;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList5 = arrayList;
        wo6 wo6Var4 = wo6Var;
        LongSparseIntArray longSparseIntArray = this.d;
        wo6 wo6Var5 = this.b;
        wo6 wo6Var6 = this.a;
        String str2 = "topics_end_reached_";
        if (i == 3 && getMessagesController().B2(-j)) {
            getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
            wo6Var6.l(j);
            wo6Var5.l(j);
            longSparseIntArray.delete(j);
            this.s.l(j);
        }
        if (o21.a) {
            StringBuilder sb = new StringBuilder("processTopics=new_topics_size=");
            sb.append(arrayList5 == null ? 0 : arrayList5.size());
            sb.append(" fromCache=");
            sb.append(z);
            sb.append(" load_type=");
            sb.append(i);
            sb.append(" totalCount=");
            sb.append(i2);
            cg4.b(sb.toString());
        }
        ArrayList arrayList6 = (ArrayList) wo6Var6.f(j);
        wo6 wo6Var7 = (wo6) wo6Var5.f(j);
        if (arrayList6 == null) {
            arrayList6 = jo4.s(wo6Var6, j);
        }
        if (wo6Var7 == null) {
            wo6Var7 = new wo6();
            wo6Var5.k(j, wo6Var7);
        }
        if (arrayList5 != null) {
            int i6 = 0;
            ArrayList arrayList7 = null;
            ArrayList arrayList8 = null;
            z2 = false;
            while (i6 < arrayList5.size()) {
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) arrayList5.get(i6);
                if (tL_forumTopic2 instanceof TLRPC.TL_forumTopicDeleted) {
                    ArrayList arrayList9 = arrayList7 == null ? new ArrayList() : arrayList7;
                    wo6Var3 = wo6Var6;
                    str = str2;
                    arrayList9.add(Long.valueOf(tL_forumTopic2.id));
                    arrayList7 = arrayList9;
                } else {
                    wo6Var3 = wo6Var6;
                    str = str2;
                    if (!wo6Var7.d(tL_forumTopic2.id)) {
                        if (wo6Var4 != null) {
                            tL_forumTopic2.topMessage = (TLRPC.Message) wo6Var4.f(tL_forumTopic2.top_message);
                            tL_forumTopic2.topicStartMessage = (TLRPC.Message) wo6Var4.f(tL_forumTopic2.id);
                        }
                        if (tL_forumTopic2.topMessage == null && !tL_forumTopic2.isShort) {
                            ArrayList arrayList10 = arrayList8 == null ? new ArrayList() : arrayList8;
                            arrayList10.add(tL_forumTopic2);
                            arrayList8 = arrayList10;
                        }
                        if (tL_forumTopic2.topicStartMessage == null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_forumTopic2.topicStartMessage = tL_message;
                            tL_message.message = "";
                            tL_message.id = tL_forumTopic2.id;
                            tL_message.peer_id = getMessagesController().y1(-j);
                            tL_forumTopic2.topicStartMessage.action = new TLRPC.TL_messageActionTopicCreate();
                            tL_forumTopic2.topicStartMessage.action.title = tL_forumTopic2.title;
                        }
                        arrayList6.add(tL_forumTopic2);
                        wo6Var7.k(tL_forumTopic2.id, tL_forumTopic2);
                        this.e.k(p(tL_forumTopic2.top_message, j), tL_forumTopic2);
                        i4 = i6;
                    } else if (!tL_forumTopic2.isShort && (tL_forumTopic = (TLRPC.TL_forumTopic) wo6Var7.f(tL_forumTopic2.id)) != null) {
                        boolean z3 = tL_forumTopic.closed;
                        boolean z4 = tL_forumTopic2.closed;
                        if (z3 != z4) {
                            tL_forumTopic.closed = z4;
                            getMessagesStorage().l2(-j, tL_forumTopic2, 8);
                            z2 = true;
                        }
                        if (!z) {
                            boolean z5 = tL_forumTopic.pinned;
                            boolean z6 = tL_forumTopic2.pinned;
                            if (z5 != z6) {
                                tL_forumTopic.pinned = z6;
                                z2 = true;
                            }
                        }
                        if (!z) {
                            if (TextUtils.equals(tL_forumTopic.title, tL_forumTopic2.title)) {
                                i3 = 0;
                            } else {
                                tL_forumTopic.title = tL_forumTopic2.title;
                                i3 = 1;
                            }
                            long j2 = tL_forumTopic.icon_emoji_id;
                            int i7 = i3;
                            i4 = i6;
                            long j3 = tL_forumTopic2.icon_emoji_id;
                            if (j2 == j3 && tL_forumTopic.icon_color == tL_forumTopic2.icon_color) {
                                i5 = i7;
                            } else {
                                tL_forumTopic.icon_emoji_id = j3;
                                tL_forumTopic.icon_color = tL_forumTopic2.icon_color;
                                i5 = i7 | 2;
                            }
                            boolean z7 = tL_forumTopic.hidden;
                            boolean z8 = tL_forumTopic2.hidden;
                            if (z7 != z8) {
                                tL_forumTopic.hidden = z8;
                                i5 |= 32;
                            }
                            if (i5 != 0) {
                                getMessagesStorage().l2(-j, tL_forumTopic2, i5);
                            } else {
                                i6 = i4 + 1;
                                arrayList5 = arrayList;
                                wo6Var4 = wo6Var;
                                wo6Var6 = wo6Var3;
                                str2 = str;
                            }
                        }
                    }
                    z2 = true;
                    i6 = i4 + 1;
                    arrayList5 = arrayList;
                    wo6Var4 = wo6Var;
                    wo6Var6 = wo6Var3;
                    str2 = str;
                }
                i4 = i6;
                i6 = i4 + 1;
                arrayList5 = arrayList;
                wo6Var4 = wo6Var;
                wo6Var6 = wo6Var3;
                str2 = str;
            }
            wo6Var2 = wo6Var6;
            arrayList2 = arrayList7;
            arrayList3 = arrayList8;
        } else {
            wo6Var2 = wo6Var6;
            arrayList2 = null;
            arrayList3 = null;
            z2 = false;
        }
        String str3 = str2;
        int i8 = 0;
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) arrayList6.get(i9);
            if (tL_forumTopic3 != null && tL_forumTopic3.pinned) {
                int i10 = i8 + 1;
                if (tL_forumTopic3.pinnedOrder != i8) {
                    tL_forumTopic3.pinnedOrder = i8;
                    i8 = i10;
                    z2 = true;
                } else {
                    i8 = i10;
                }
            }
        }
        if (arrayList2 == null || i != 2) {
            arrayList4 = arrayList6;
        } else {
            for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList6.size()) {
                        break;
                    }
                    if (((TLRPC.TL_forumTopic) arrayList6.get(i12)).id == ((Long) arrayList2.get(i11)).longValue()) {
                        arrayList6.remove(i12);
                        break;
                    }
                    i12++;
                }
            }
            cm7 messagesStorage = getMessagesStorage();
            arrayList4 = arrayList6;
            messagesStorage.a.b(new kl7(messagesStorage, arrayList2, j, (byte) 5));
        }
        if (arrayList3 == null || i == 2) {
            if (i != 0 || z) {
                r1 = 1;
                r1 = 1;
                if (i != 1) {
                }
            } else {
                r1 = 1;
            }
            if (arrayList4.size() >= i2 && i2 >= 0 && !e(j)) {
                longSparseIntArray.put(j, r1);
                getUserConfig().j().edit().putBoolean(str3 + j, r1).apply();
                z2 = true;
            }
        } else {
            v(j, arrayList3, null);
        }
        if (wo6Var7.m() > arrayList4.size()) {
            cg4.d("[TopicsController]: cache desynchronization");
            HashSet hashSet = new HashSet(wo6Var7.m());
            for (int i13 = 0; i13 < wo6Var7.m(); i13++) {
                hashSet.add(Long.valueOf(wo6Var7.j(i13)));
            }
            int size = arrayList4.size();
            int i14 = 0;
            while (i14 < size) {
                Object obj = arrayList4.get(i14);
                i14++;
                if (((TLRPC.TL_forumTopic) obj) != null) {
                    hashSet.remove(Long.valueOf(r6.id));
                }
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                wo6Var7.l(((Long) it.next()).longValue());
            }
            z2 = true;
        }
        if (z2) {
            y(j, false);
        }
        getNotificationCenter().k(uv7.v5, Long.valueOf(j), Boolean.TRUE);
        if ((i == 0 || (i == 0 && !z)) && z && ((ArrayList) wo6Var2.f(j)).isEmpty()) {
            bm.f3(new r8c(this, j, (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v(long j, ArrayList arrayList, w40 w40Var) {
        TL_forum.TL_messages_getForumTopicsByID tL_messages_getForumTopicsByID;
        long j2 = -j;
        boolean B2 = getMessagesController().B2(j2);
        HashSet hashSet = new HashSet();
        int i = 0;
        if (B2) {
            TLRPC.TL_messages_getSavedDialogsByID tL_messages_getSavedDialogsByID = new TLRPC.TL_messages_getSavedDialogsByID();
            while (i < arrayList.size()) {
                long n = si3.n(((TLRPC.TL_forumTopic) arrayList.get(i)).from_id);
                hashSet.add(Long.valueOf(n));
                tL_messages_getSavedDialogsByID.ids.add(getMessagesController().j1(n));
                i++;
            }
            tL_messages_getSavedDialogsByID.parent_peer = getMessagesController().j1(j2);
            tL_messages_getForumTopicsByID = tL_messages_getSavedDialogsByID;
        } else {
            TL_forum.TL_messages_getForumTopicsByID tL_messages_getForumTopicsByID2 = new TL_forum.TL_messages_getForumTopicsByID();
            while (i < arrayList.size()) {
                i = jo4.g(((TLRPC.TL_forumTopic) arrayList.get(i)).id, i, 1, tL_messages_getForumTopicsByID2.topics);
            }
            tL_messages_getForumTopicsByID2.peer = getMessagesController().j1(j2);
            tL_messages_getForumTopicsByID = tL_messages_getForumTopicsByID2;
        }
        getConnectionsManager().sendRequest(tL_messages_getForumTopicsByID, new au0((Object) this, B2, j, (Object) hashSet, (Object) w40Var, (byte) 5));
    }

    public final void w(ArrayList arrayList, long j) {
        TL_forum.TL_messages_reorderPinnedForumTopics tL_messages_reorderPinnedForumTopics = new TL_forum.TL_messages_reorderPinnedForumTopics();
        tL_messages_reorderPinnedForumTopics.peer = getMessagesController().j1(-j);
        tL_messages_reorderPinnedForumTopics.order.addAll(arrayList);
        tL_messages_reorderPinnedForumTopics.force = true;
        a(j, arrayList, false);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reorderPinnedForumTopics, null);
    }

    public final void x(int i, int i2, long j, long j2) {
        b9c b9cVar = new b9c();
        b9cVar.a = i;
        b9cVar.b = i2;
        b9cVar.c = j2;
        this.s.k(j, b9cVar);
    }

    public final void y(long j, boolean z) {
        ArrayList arrayList = (ArrayList) this.a.f(j);
        if (arrayList != null) {
            if (this.r.get(j, 0) > 0) {
                Collections.sort(arrayList, new qna((byte) 15));
            }
            if (z) {
                getNotificationCenter().k(uv7.v5, Long.valueOf(j), Boolean.TRUE);
            }
        }
    }

    public final void z(int i, long j, boolean z) {
        TLRPC.TL_forumTopic tL_forumTopic;
        TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic = new TL_forum.TL_messages_editForumTopic();
        long j2 = -j;
        tL_messages_editForumTopic.peer = getMessagesController().j1(j2);
        tL_messages_editForumTopic.topic_id = i;
        tL_messages_editForumTopic.flags |= 4;
        tL_messages_editForumTopic.closed = z;
        wo6 wo6Var = (wo6) this.b.f(j);
        if (wo6Var != null && (tL_forumTopic = (TLRPC.TL_forumTopic) wo6Var.f(i)) != null) {
            tL_forumTopic.closed = z;
            getMessagesStorage().l2(j2, tL_forumTopic, 8);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_editForumTopic, new z8c());
    }
}
