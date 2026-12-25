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
import org.telegram.tlgen.TLMethod_messages_deleteTopicHistory;
import org.telegram.tlgen.TLMethod_messages_editForumTopic;
import org.telegram.tlgen.TLMethod_messages_getForumTopicsByID;
import org.telegram.tlgen.TLMethod_messages_getReplies;
import org.telegram.tlgen.TLMethod_messages_getSavedDialogs;
import org.telegram.tlgen.TLMethod_messages_getSavedDialogsByID;
import org.telegram.tlgen.TLMethod_messages_getSavedHistory;
import org.telegram.tlgen.TLMethod_messages_reorderPinnedForumTopics;
import org.telegram.tlgen.TLMethod_messages_updatePinnedForumTopic;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gic extends li0 {
    public static final int[] w = new int[5];
    public jv6 a;
    public jv6 b;
    public LongSparseIntArray c;
    public LongSparseIntArray d;
    public jv6 e;
    public jv6 f;
    public LongSparseLongArray h;
    public LongSparseIntArray n;
    public LongSparseIntArray r;
    public jv6 s;

    public static long q(int i, long j) {
        return j + (i << 12);
    }

    public final void A(int i, long j, boolean z) {
        TLRPC.TL_forumTopic tL_forumTopic;
        TLMethod_messages_editForumTopic tLMethod_messages_editForumTopic = new TLMethod_messages_editForumTopic();
        long j2 = -j;
        tLMethod_messages_editForumTopic.peer = getMessagesController().n1(j2);
        tLMethod_messages_editForumTopic.topic_id = i;
        tLMethod_messages_editForumTopic.flags |= 4;
        tLMethod_messages_editForumTopic.closed = z;
        jv6 jv6Var = (jv6) this.b.f(j);
        if (jv6Var != null && (tL_forumTopic = (TLRPC.TL_forumTopic) jv6Var.f(i)) != null) {
            tL_forumTopic.closed = z;
            getMessagesStorage().l2(j2, tL_forumTopic, 8);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_editForumTopic, new cic());
    }

    public final void B(int i, long j, boolean z) {
        TLMethod_messages_editForumTopic tLMethod_messages_editForumTopic = new TLMethod_messages_editForumTopic();
        long j2 = -j;
        tLMethod_messages_editForumTopic.peer = getMessagesController().n1(j2);
        tLMethod_messages_editForumTopic.topic_id = i;
        tLMethod_messages_editForumTopic.flags = 8;
        tLMethod_messages_editForumTopic.hidden = !z;
        TLRPC.TL_forumTopic g = g(j, i);
        if (g != null) {
            boolean z2 = tLMethod_messages_editForumTopic.hidden;
            g.hidden = z2;
            if (z2) {
                g.closed = true;
            }
            E(j2, g, 44);
            getMessagesStorage().l2(j2, g, 44);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_editForumTopic, null);
    }

    public final int C(int i, long j, long j2, boolean z) {
        long j3 = -j;
        TLRPC.TL_forumTopic g = g(j3, j2);
        if (g == null) {
            return -1;
        }
        if (z) {
            i += g.unread_poll_votes_count;
            g.unread_poll_votes_count = i;
            if (i < 0) {
                i = 0;
                g.unread_poll_votes_count = 0;
            }
        } else {
            g.unread_poll_votes_count = i;
        }
        z(j3, true);
        return i;
    }

    public final int D(int i, long j, long j2, boolean z) {
        long j3 = -j;
        TLRPC.TL_forumTopic g = g(j3, j2);
        if (g == null) {
            return -1;
        }
        if (z) {
            i += g.unread_reactions_count;
            g.unread_reactions_count = i;
            if (i < 0) {
                i = 0;
                g.unread_reactions_count = 0;
            }
        } else {
            g.unread_reactions_count = i;
        }
        z(j3, true);
        return i;
    }

    public final void E(long j, TLRPC.TL_forumTopic tL_forumTopic, int i) {
        long j2 = -j;
        TLRPC.TL_forumTopic g = g(j2, tL_forumTopic.id);
        if (g != null) {
            if ((i & 1) != 0) {
                g.title = tL_forumTopic.title;
            }
            if ((i & 2) != 0) {
                g.icon_emoji_id = tL_forumTopic.icon_emoji_id;
            }
            if ((i & 8) != 0) {
                g.closed = tL_forumTopic.closed;
            }
            if ((i & 4) != 0) {
                g.pinned = tL_forumTopic.pinned;
            }
            if ((i & 32) != 0) {
                g.hidden = tL_forumTopic.hidden;
            }
            z(j2, true);
        }
    }

    public final void F(ArrayList arrayList, long j) {
        if (j > 0) {
            return;
        }
        long j2 = -j;
        cn.g3(new whc(this, j, arrayList, fh2.p0(getMessagesController().O0(Long.valueOf(j2))), j2, (byte) 0));
    }

    public final void a(long j, ArrayList arrayList, boolean z) {
        if (arrayList != null) {
            ArrayList m = m(j);
            byte b = 0;
            boolean z2 = true;
            if (m != null) {
                boolean z3 = false;
                for (int i = 0; i < m.size(); i++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i);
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
                cn.g3(new vhc(this, b));
            }
        }
    }

    public final void b(long j) {
        this.s.l(j);
    }

    public final void c() {
        cn.g3(new vhc(this, (byte) 1));
    }

    public final void d(int i, int i2, long j) {
        TLMethod_messages_deleteTopicHistory tLMethod_messages_deleteTopicHistory = new TLMethod_messages_deleteTopicHistory();
        long j2 = -j;
        tLMethod_messages_deleteTopicHistory.peer = getMessagesController().n1(j2);
        tLMethod_messages_deleteTopicHistory.top_msg_id = i;
        if (i2 == 0) {
            qs7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new vq7(messagesStorage, j2, i, (byte) 2));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_deleteTopicHistory, new bic(this, j, i));
    }

    public final void e(ArrayList arrayList, long j) {
        ArrayList arrayList2 = (ArrayList) this.a.f(j);
        jv6 jv6Var = (jv6) this.b.f(j);
        if (jv6Var != null && arrayList2 != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                long intValue = ((Integer) arrayList.get(i)).intValue();
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) jv6Var.f(intValue);
                jv6Var.l(intValue);
                if (tL_forumTopic != null) {
                    this.e.l(q(tL_forumTopic.top_message, j));
                    arrayList2.remove(tL_forumTopic);
                }
            }
            z(j, true);
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            d(((Integer) arrayList.get(i2)).intValue(), 0, j);
        }
    }

    public final boolean f(long j) {
        return this.d.get(j, 0) == 1;
    }

    public final TLRPC.TL_forumTopic g(long j, long j2) {
        jv6 jv6Var = (jv6) this.b.f(j);
        if (jv6Var == null) {
            return null;
        }
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) jv6Var.f(j2);
        if (tL_forumTopic != null || !getMessagesController().F2(-j)) {
            return tL_forumTopic;
        }
        int i = nx4.a;
        return (TLRPC.TL_forumTopic) jv6Var.f((int) (j2 ^ (j2 >>> 32)));
    }

    public final ArrayList h(long j) {
        ArrayList m = m(j);
        ArrayList arrayList = new ArrayList();
        if (m != null) {
            for (int i = 0; i < m.size(); i++) {
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i);
                if (tL_forumTopic != null && tL_forumTopic.pinned) {
                    arrayList.add(Integer.valueOf(tL_forumTopic.id));
                }
            }
        }
        return arrayList;
    }

    public final void i(long j) {
        ArrayList arrayList = (ArrayList) this.a.f(j);
        int[] iArr = w;
        Arrays.fill(iArr, 0);
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i);
                iArr[0] = iArr[0] + (tL_forumTopic.unread_count > 0 ? 1 : 0);
                iArr[1] = iArr[1] + (tL_forumTopic.unread_mentions_count > 0 ? 1 : 0);
                iArr[2] = iArr[2] + (tL_forumTopic.unread_reactions_count <= 0 ? 0 : 1);
                if (!getMessagesController().t2(-j, tL_forumTopic.id, null)) {
                    iArr[3] = iArr[3] + tL_forumTopic.unread_count;
                }
                iArr[4] = iArr[4] + tL_forumTopic.unread_poll_votes_count;
            }
        }
    }

    public final CharSequence j(TLRPC.Chat chat, qh7 qh7Var, TextPaint textPaint) {
        return k(chat, qh7Var, textPaint, null);
    }

    public final CharSequence k(TLRPC.Chat chat, qh7 qh7Var, TextPaint textPaint, Drawable[] drawableArr) {
        TLRPC.TL_forumTopic g;
        TLRPC.MessageReplyHeader messageReplyHeader = qh7Var.k.reply_to;
        if (messageReplyHeader == null) {
            return null;
        }
        int i = messageReplyHeader.reply_to_top_id;
        if (i == 0) {
            i = messageReplyHeader.reply_to_msg_id;
        }
        if (i == 0 || (g = g(chat.id, i)) == null) {
            return null;
        }
        return nx4.j(g, textPaint, drawableArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(long j, long j2) {
        TLMethod_messages_getReplies tLMethod_messages_getReplies;
        TLRPC.TL_forumTopic g = g(-j, j2);
        if (g == null || g.totalMessagesCount != 0) {
            return;
        }
        if (getMessagesController().F2(j)) {
            TLMethod_messages_getSavedHistory tLMethod_messages_getSavedHistory = new TLMethod_messages_getSavedHistory();
            tLMethod_messages_getSavedHistory.peer = getMessagesController().n1(j2);
            tLMethod_messages_getSavedHistory.parent_peer = getMessagesController().n1(j);
            tLMethod_messages_getSavedHistory.limit = 1;
            tLMethod_messages_getReplies = tLMethod_messages_getSavedHistory;
        } else {
            TLMethod_messages_getReplies tLMethod_messages_getReplies2 = new TLMethod_messages_getReplies();
            tLMethod_messages_getReplies2.peer = getMessagesController().n1(j);
            tLMethod_messages_getReplies2.msg_id = (int) j2;
            tLMethod_messages_getReplies2.limit = 1;
            tLMethod_messages_getReplies = tLMethod_messages_getReplies2;
        }
        getConnectionsManager().sendRequest(tLMethod_messages_getReplies, new n27(this, g, j, j2, (byte) 3));
    }

    public final ArrayList m(long j) {
        return (ArrayList) this.a.f(j);
    }

    public final void n(final long j, final long j2, final g60 g60Var) {
        qs7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new gj2((Object) messagesStorage, -j, (Object) new Consumer() { // from class: shc
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void x(Object obj) {
                gic gicVar = gic.this;
                gicVar.getClass();
                cn.g3(new d55(gicVar, j, (ArrayList) obj, j2, g60Var));
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$-CC.$default$andThen(this, consumer);
            }
        }, (byte) 5));
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0096, code lost:
    
        if (r0.c == 0) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(final int i, final long j, final boolean z) {
        TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics;
        jv6 jv6Var = this.s;
        LongSparseIntArray longSparseIntArray = this.c;
        int i2 = 0;
        if (longSparseIntArray.get(j, 0) != 0) {
            return;
        }
        if (e41.a) {
            rk4.b("load topics " + j + " fromCache=" + z + " loadType=" + i);
        }
        longSparseIntArray.put(j, 1);
        if (z) {
            qs7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new gj2((Object) messagesStorage, -j, (Object) new Consumer() { // from class: xhc
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void x(Object obj) {
                    final ArrayList arrayList = (ArrayList) obj;
                    final gic gicVar = gic.this;
                    final long j2 = j;
                    final boolean z2 = z;
                    final byte b = i;
                    cn.g3(new Runnable() { // from class: zhc
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z3 = e41.a;
                            long j3 = j2;
                            ArrayList arrayList2 = arrayList;
                            if (z3) {
                                y50.q(arrayList2 == null ? 0 : arrayList2.size(), k09.o(j3, "loaded from cache ", " topics_count="));
                            }
                            gic gicVar2 = gic.this;
                            gicVar2.c.put(j3, 0);
                            gicVar2.v(j3, arrayList2, null, z2, b, -1);
                            gicVar2.z(j3, true);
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
        if (getMessagesController().F2(j2)) {
            TLMethod_messages_getSavedDialogs tLMethod_messages_getSavedDialogs = new TLMethod_messages_getSavedDialogs();
            tLMethod_messages_getSavedDialogs.parent_peer = cq7.w1(this.currentAccount).n1(j2);
            eic eicVar = (eic) jv6Var.f(j);
            if (eicVar == null) {
                eicVar = new eic();
            }
            long j3 = 0;
            if (i != 0 && i != 3) {
                if (i != 1) {
                    tL_messages_getForumTopics = tLMethod_messages_getSavedDialogs;
                } else {
                    tLMethod_messages_getSavedDialogs.limit = 100;
                    tLMethod_messages_getSavedDialogs.offset_date = eicVar.b;
                    tLMethod_messages_getSavedDialogs.offset_id = eicVar.a;
                    tLMethod_messages_getSavedDialogs.offset_peer = cq7.w1(this.currentAccount).n1(eicVar.c);
                    tL_messages_getForumTopics = tLMethod_messages_getSavedDialogs;
                    if (e41.a) {
                        StringBuilder sb = new StringBuilder("offset_date=");
                        sb.append(eicVar.b);
                        sb.append(" offset_id=");
                        sb.append(eicVar.a);
                        sb.append(" offset_topic=");
                        k09.r(eicVar.c, sb);
                        tL_messages_getForumTopics = tLMethod_messages_getSavedDialogs;
                    }
                }
            }
            ArrayList m = m(j);
            tLMethod_messages_getSavedDialogs.limit = 20;
            tLMethod_messages_getSavedDialogs.offset_id = ConnectionsManager.DEFAULT_DATACENTER_ID;
            tLMethod_messages_getSavedDialogs.offset_date = 0;
            tLMethod_messages_getSavedDialogs.offset_peer = new TLRPC.TL_inputPeerEmpty();
            if (m != null) {
                int min = Math.min(m.size(), 20);
                if (m.size() >= min) {
                    long j4 = 0;
                    while (i2 < min) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i2);
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        if (message != null && message.id == tL_forumTopic.top_message) {
                            long j5 = (message.flags & 32768) != 0 ? message.edit_date : message.date;
                            if (tL_forumTopic.pinned) {
                                j3 = 1;
                            }
                            j4 = i57.s(i57.s(i57.s(i57.s(j4, j3), Math.abs(im3.n(tL_forumTopic.from_id))), tL_forumTopic.top_message), j5);
                            i2++;
                            j3 = 0;
                        }
                    }
                    j3 = j4;
                }
                tLMethod_messages_getSavedDialogs.hash = j3;
                tL_messages_getForumTopics = tLMethod_messages_getSavedDialogs;
            }
            j3 = 0;
            tLMethod_messages_getSavedDialogs.hash = j3;
            tL_messages_getForumTopics = tLMethod_messages_getSavedDialogs;
        } else {
            TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics2 = new TL_forum.TL_messages_getForumTopics();
            tL_messages_getForumTopics2.peer = getMessagesController().n1(j2);
            tL_messages_getForumTopics = tL_messages_getForumTopics2;
            if (i == 0) {
                tL_messages_getForumTopics2.limit = 20;
                tL_messages_getForumTopics = tL_messages_getForumTopics2;
            } else if (i == 1) {
                tL_messages_getForumTopics2.limit = 100;
                eic eicVar2 = (eic) jv6Var.f(j);
                if (eicVar2 == null) {
                    eicVar2 = new eic();
                }
                tL_messages_getForumTopics2.offset_date = eicVar2.b;
                tL_messages_getForumTopics2.offset_id = eicVar2.a;
                tL_messages_getForumTopics2.offset_topic = (int) eicVar2.c;
                tL_messages_getForumTopics = tL_messages_getForumTopics2;
                if (e41.a) {
                    StringBuilder sb2 = new StringBuilder("offset_date=");
                    sb2.append(eicVar2.b);
                    sb2.append(" offset_id=");
                    sb2.append(eicVar2.a);
                    sb2.append(" offset_topic=");
                    k09.r(eicVar2.c, sb2);
                    tL_messages_getForumTopics = tL_messages_getForumTopics2;
                }
            }
        }
        getConnectionsManager().sendRequest(tL_messages_getForumTopics, new RequestDelegate() { // from class: yhc
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final jv6 jv6Var2 = new jv6();
                boolean z2 = tLObject instanceof TLRPC.TL_messages_savedDialogs;
                final gic gicVar = gic.this;
                final long j6 = j;
                final byte b = i;
                int i3 = 0;
                if (z2) {
                    final TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject;
                    while (i3 < tL_messages_savedDialogs.messages.size()) {
                        jv6Var2.k(tL_messages_savedDialogs.messages.get(i3).id, tL_messages_savedDialogs.messages.get(i3));
                        i3++;
                    }
                    final byte b2 = 0;
                    cn.g3(new Runnable() { // from class: aic
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            TLRPC.messages_SavedDialogs messages_saveddialogs = tL_messages_savedDialogs;
                            switch (b3) {
                                case 0:
                                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs2 = (TLRPC.TL_messages_savedDialogs) messages_saveddialogs;
                                    gic gicVar2 = gicVar;
                                    gicVar2.getMessagesStorage().q1(tL_messages_savedDialogs2.users, tL_messages_savedDialogs2.chats, true, true);
                                    gicVar2.getMessagesController().p4(tL_messages_savedDialogs2.users, false);
                                    gicVar2.getMessagesController().i4(tL_messages_savedDialogs2.chats, false);
                                    LongSparseIntArray longSparseIntArray2 = gicVar2.c;
                                    long j7 = j6;
                                    longSparseIntArray2.put(j7, 0);
                                    ArrayList l = nx4.l(tL_messages_savedDialogs2.dialogs);
                                    int size = tL_messages_savedDialogs2.dialogs.size();
                                    jv6 jv6Var3 = jv6Var2;
                                    byte b4 = b;
                                    gicVar2.v(j7, l, jv6Var3, false, b4, size);
                                    gicVar2.z(j7, true);
                                    gicVar2.getMessagesStorage().G1(gicVar2.getConnectionsManager().getCurrentTime(), -j7, (List) gicVar2.a.f(j7), true);
                                    gicVar2.getMessagesStorage().n1(tL_messages_savedDialogs2.messages, false, true, false, 0, false, 0, 0L);
                                    if (!tL_messages_savedDialogs2.dialogs.isEmpty() && b4 == 1) {
                                        TLRPC.TL_monoForumDialog tL_monoForumDialog = (TLRPC.TL_monoForumDialog) y50.g(1, tL_messages_savedDialogs2.dialogs);
                                        TLRPC.Message message2 = (TLRPC.Message) jv6Var3.f(tL_monoForumDialog.top_message);
                                        gicVar2.y(tL_monoForumDialog.top_message, message2 != null ? message2.date : 0, j7, im3.n(tL_monoForumDialog.peer));
                                        break;
                                    } else if (gicVar2.m(j7) == null || gicVar2.m(j7).size() < tL_messages_savedDialogs2.dialogs.size()) {
                                        gicVar2.b(j7);
                                        gicVar2.p(j7);
                                        break;
                                    }
                                    break;
                                default:
                                    TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice = (TLRPC.TL_messages_savedDialogsSlice) messages_saveddialogs;
                                    gic gicVar3 = gicVar;
                                    gicVar3.getMessagesStorage().q1(tL_messages_savedDialogsSlice.users, tL_messages_savedDialogsSlice.chats, true, true);
                                    gicVar3.getMessagesController().p4(tL_messages_savedDialogsSlice.users, false);
                                    gicVar3.getMessagesController().i4(tL_messages_savedDialogsSlice.chats, false);
                                    LongSparseIntArray longSparseIntArray3 = gicVar3.c;
                                    long j8 = j6;
                                    longSparseIntArray3.put(j8, 0);
                                    ArrayList l2 = nx4.l(tL_messages_savedDialogsSlice.dialogs);
                                    int i4 = tL_messages_savedDialogsSlice.count;
                                    jv6 jv6Var4 = jv6Var2;
                                    byte b5 = b;
                                    gicVar3.v(j8, l2, jv6Var4, false, b5, i4);
                                    gicVar3.z(j8, true);
                                    gicVar3.getMessagesStorage().G1(gicVar3.getConnectionsManager().getCurrentTime(), -j8, (List) gicVar3.a.f(j8), true);
                                    gicVar3.getMessagesStorage().n1(tL_messages_savedDialogsSlice.messages, false, true, false, 0, false, 0, 0L);
                                    if (!tL_messages_savedDialogsSlice.dialogs.isEmpty() && b5 == 1) {
                                        TLRPC.TL_monoForumDialog tL_monoForumDialog2 = (TLRPC.TL_monoForumDialog) y50.g(1, tL_messages_savedDialogsSlice.dialogs);
                                        TLRPC.Message message3 = (TLRPC.Message) jv6Var4.f(tL_monoForumDialog2.top_message);
                                        gicVar3.y(tL_monoForumDialog2.top_message, message3 != null ? message3.date : 0, j8, im3.n(tL_monoForumDialog2.peer));
                                        break;
                                    } else if (gicVar3.m(j8) == null || gicVar3.m(j8).size() < tL_messages_savedDialogsSlice.count) {
                                        gicVar3.b(j8);
                                        gicVar3.p(j8);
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
                        jv6Var2.k(tL_messages_savedDialogsSlice.messages.get(i3).id, tL_messages_savedDialogsSlice.messages.get(i3));
                        i3++;
                    }
                    final byte b3 = 1;
                    cn.g3(new Runnable() { // from class: aic
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            TLRPC.messages_SavedDialogs messages_saveddialogs = tL_messages_savedDialogsSlice;
                            switch (b32) {
                                case 0:
                                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs2 = (TLRPC.TL_messages_savedDialogs) messages_saveddialogs;
                                    gic gicVar2 = gicVar;
                                    gicVar2.getMessagesStorage().q1(tL_messages_savedDialogs2.users, tL_messages_savedDialogs2.chats, true, true);
                                    gicVar2.getMessagesController().p4(tL_messages_savedDialogs2.users, false);
                                    gicVar2.getMessagesController().i4(tL_messages_savedDialogs2.chats, false);
                                    LongSparseIntArray longSparseIntArray2 = gicVar2.c;
                                    long j7 = j6;
                                    longSparseIntArray2.put(j7, 0);
                                    ArrayList l = nx4.l(tL_messages_savedDialogs2.dialogs);
                                    int size = tL_messages_savedDialogs2.dialogs.size();
                                    jv6 jv6Var3 = jv6Var2;
                                    byte b4 = b;
                                    gicVar2.v(j7, l, jv6Var3, false, b4, size);
                                    gicVar2.z(j7, true);
                                    gicVar2.getMessagesStorage().G1(gicVar2.getConnectionsManager().getCurrentTime(), -j7, (List) gicVar2.a.f(j7), true);
                                    gicVar2.getMessagesStorage().n1(tL_messages_savedDialogs2.messages, false, true, false, 0, false, 0, 0L);
                                    if (!tL_messages_savedDialogs2.dialogs.isEmpty() && b4 == 1) {
                                        TLRPC.TL_monoForumDialog tL_monoForumDialog = (TLRPC.TL_monoForumDialog) y50.g(1, tL_messages_savedDialogs2.dialogs);
                                        TLRPC.Message message2 = (TLRPC.Message) jv6Var3.f(tL_monoForumDialog.top_message);
                                        gicVar2.y(tL_monoForumDialog.top_message, message2 != null ? message2.date : 0, j7, im3.n(tL_monoForumDialog.peer));
                                        break;
                                    } else if (gicVar2.m(j7) == null || gicVar2.m(j7).size() < tL_messages_savedDialogs2.dialogs.size()) {
                                        gicVar2.b(j7);
                                        gicVar2.p(j7);
                                        break;
                                    }
                                    break;
                                default:
                                    TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice2 = (TLRPC.TL_messages_savedDialogsSlice) messages_saveddialogs;
                                    gic gicVar3 = gicVar;
                                    gicVar3.getMessagesStorage().q1(tL_messages_savedDialogsSlice2.users, tL_messages_savedDialogsSlice2.chats, true, true);
                                    gicVar3.getMessagesController().p4(tL_messages_savedDialogsSlice2.users, false);
                                    gicVar3.getMessagesController().i4(tL_messages_savedDialogsSlice2.chats, false);
                                    LongSparseIntArray longSparseIntArray3 = gicVar3.c;
                                    long j8 = j6;
                                    longSparseIntArray3.put(j8, 0);
                                    ArrayList l2 = nx4.l(tL_messages_savedDialogsSlice2.dialogs);
                                    int i4 = tL_messages_savedDialogsSlice2.count;
                                    jv6 jv6Var4 = jv6Var2;
                                    byte b5 = b;
                                    gicVar3.v(j8, l2, jv6Var4, false, b5, i4);
                                    gicVar3.z(j8, true);
                                    gicVar3.getMessagesStorage().G1(gicVar3.getConnectionsManager().getCurrentTime(), -j8, (List) gicVar3.a.f(j8), true);
                                    gicVar3.getMessagesStorage().n1(tL_messages_savedDialogsSlice2.messages, false, true, false, 0, false, 0, 0L);
                                    if (!tL_messages_savedDialogsSlice2.dialogs.isEmpty() && b5 == 1) {
                                        TLRPC.TL_monoForumDialog tL_monoForumDialog2 = (TLRPC.TL_monoForumDialog) y50.g(1, tL_messages_savedDialogsSlice2.dialogs);
                                        TLRPC.Message message3 = (TLRPC.Message) jv6Var4.f(tL_monoForumDialog2.top_message);
                                        gicVar3.y(tL_monoForumDialog2.top_message, message3 != null ? message3.date : 0, j8, im3.n(tL_monoForumDialog2.peer));
                                        break;
                                    } else if (gicVar3.m(j8) == null || gicVar3.m(j8).size() < tL_messages_savedDialogsSlice2.count) {
                                        gicVar3.b(j8);
                                        gicVar3.p(j8);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (tLObject instanceof TLRPC.TL_messages_savedDialogsNotModified) {
                    cn.g3(new wxa(gicVar, j6, (TLRPC.TL_messages_savedDialogsNotModified) tLObject, (byte) 11));
                    return;
                }
                if (!(tLObject instanceof TLRPC.TL_messages_forumTopics)) {
                    cn.g3(new uhc(gicVar, j6, (byte) 0));
                    return;
                }
                final TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
                while (i3 < tL_messages_forumTopics.messages.size()) {
                    jv6Var2.k(tL_messages_forumTopics.messages.get(i3).id, tL_messages_forumTopics.messages.get(i3));
                    i3++;
                }
                cn.g3(new Runnable() { // from class: thc
                    @Override // java.lang.Runnable
                    public final void run() {
                        gic gicVar2 = gic.this;
                        jv6 jv6Var3 = gicVar2.a;
                        qs7 messagesStorage2 = gicVar2.getMessagesStorage();
                        TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = tL_messages_forumTopics;
                        messagesStorage2.q1(tL_messages_forumTopics2.users, tL_messages_forumTopics2.chats, true, true);
                        gicVar2.getMessagesController().p4(tL_messages_forumTopics2.users, false);
                        gicVar2.getMessagesController().i4(tL_messages_forumTopics2.chats, false);
                        LongSparseIntArray longSparseIntArray2 = gicVar2.c;
                        long j7 = j6;
                        longSparseIntArray2.put(j7, 0);
                        TLRPC.TL_messages_forumTopics tL_messages_forumTopics3 = tL_messages_forumTopics;
                        ArrayList<Long> arrayList = tL_messages_forumTopics3.top_icons;
                        if (arrayList != null) {
                            gicVar2.f.k(j7, arrayList);
                            gicVar2.h.put(j7, System.currentTimeMillis());
                        }
                        byte b4 = b;
                        if (b4 == 0 && tL_messages_forumTopics3.count == 0 && tL_messages_forumTopics3.topics.isEmpty()) {
                            jv6Var3.l(j7);
                            gicVar2.b.l(j7);
                        }
                        ArrayList<TLRPC.TL_forumTopic> arrayList2 = tL_messages_forumTopics3.topics;
                        int i4 = tL_messages_forumTopics2.count;
                        jv6 jv6Var4 = jv6Var2;
                        gicVar2.v(j7, arrayList2, jv6Var4, false, b4, i4);
                        gicVar2.z(j7, true);
                        gicVar2.getMessagesStorage().G1(gicVar2.getConnectionsManager().getCurrentTime(), -j7, (List) jv6Var3.f(j7), true);
                        gicVar2.getMessagesStorage().n1(tL_messages_forumTopics3.messages, false, true, false, 0, false, 0, 0L);
                        if (!tL_messages_forumTopics3.topics.isEmpty() && b4 == 1) {
                            TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) y50.g(1, tL_messages_forumTopics3.topics);
                            TLRPC.Message message2 = (TLRPC.Message) jv6Var4.f(tL_forumTopic2.top_message);
                            gicVar2.y(tL_forumTopic2.top_message, message2 != null ? message2.date : 0, j7, tL_forumTopic2.id);
                        } else if (gicVar2.m(j7) == null || gicVar2.m(j7).size() < tL_messages_forumTopics3.count) {
                            gicVar2.b(j7);
                            gicVar2.p(j7);
                        }
                    }
                });
            }
        });
    }

    public final void p(long j) {
        o(1, j, false);
    }

    public final void r(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        jv6 jv6Var = this.a;
        jv6 jv6Var2 = this.b;
        long j2 = -j;
        jv6 jv6Var3 = (jv6) jv6Var2.f(j2);
        if (g(j2, tL_forumTopic.id) != null) {
            return;
        }
        if (jv6Var3 == null) {
            jv6Var3 = new jv6();
            jv6Var2.k(j2, jv6Var3);
        }
        ArrayList arrayList = (ArrayList) jv6Var.f(j2);
        if (arrayList == null) {
            arrayList = jz6.r(jv6Var, j2);
        }
        jv6Var3.k(tL_forumTopic.id, tL_forumTopic);
        arrayList.add(tL_forumTopic);
        if (z) {
            getMessagesStorage().G1(getConnectionsManager().getCurrentTime(), j, Collections.singletonList(tL_forumTopic), false);
        }
        z(j2, true);
    }

    public final void s(long j, TL_update.TL_updateEditForumTopic tL_updateEditForumTopic) {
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
        E(j, tL_forumTopic, i);
        getMessagesStorage().l2(j, tL_forumTopic, i);
    }

    public final void t(long j, long j2) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(ps7.a(-j, j2));
        cn.g3(new wbc((Object) this, (Object) arrayList, (byte) 3));
    }

    public final void u(long j, int i, boolean z, e eVar) {
        TLMethod_messages_updatePinnedForumTopic tLMethod_messages_updatePinnedForumTopic = new TLMethod_messages_updatePinnedForumTopic();
        tLMethod_messages_updatePinnedForumTopic.peer = getMessagesController().n1(-j);
        tLMethod_messages_updatePinnedForumTopic.topic_id = i;
        tLMethod_messages_updatePinnedForumTopic.pinned = z;
        ArrayList h = h(j);
        ArrayList arrayList = new ArrayList(h);
        arrayList.remove(Integer.valueOf(i));
        if (z) {
            arrayList.add(0, Integer.valueOf(i));
        }
        a(j, arrayList, true);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_updatePinnedForumTopic, new aw0((Object) this, (Object) eVar, j, (Object) h, (byte) 7));
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x0266, code lost:
    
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
    public final void v(long j, ArrayList arrayList, jv6 jv6Var, boolean z, int i, int i2) {
        jv6 jv6Var2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        boolean z2;
        ArrayList arrayList4;
        ?? r1;
        jv6 jv6Var3;
        String str;
        TLRPC.TL_forumTopic tL_forumTopic;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList5 = arrayList;
        jv6 jv6Var4 = jv6Var;
        LongSparseIntArray longSparseIntArray = this.d;
        jv6 jv6Var5 = this.b;
        jv6 jv6Var6 = this.a;
        String str2 = "topics_end_reached_";
        if (i == 3 && getMessagesController().F2(-j)) {
            getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
            jv6Var6.l(j);
            jv6Var5.l(j);
            longSparseIntArray.delete(j);
            b(j);
        }
        if (e41.a) {
            StringBuilder sb = new StringBuilder("processTopics=new_topics_size=");
            sb.append(arrayList5 == null ? 0 : arrayList5.size());
            sb.append(" fromCache=");
            sb.append(z);
            sb.append(" load_type=");
            sb.append(i);
            sb.append(" totalCount=");
            sb.append(i2);
            rk4.b(sb.toString());
        }
        ArrayList arrayList6 = (ArrayList) jv6Var6.f(j);
        jv6 jv6Var7 = (jv6) jv6Var5.f(j);
        if (arrayList6 == null) {
            arrayList6 = jz6.r(jv6Var6, j);
        }
        if (jv6Var7 == null) {
            jv6Var7 = new jv6();
            jv6Var5.k(j, jv6Var7);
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
                    jv6Var3 = jv6Var6;
                    str = str2;
                    arrayList9.add(Long.valueOf(tL_forumTopic2.id));
                    arrayList7 = arrayList9;
                } else {
                    jv6Var3 = jv6Var6;
                    str = str2;
                    if (!jv6Var7.d(tL_forumTopic2.id)) {
                        if (jv6Var4 != null) {
                            tL_forumTopic2.topMessage = (TLRPC.Message) jv6Var4.f(tL_forumTopic2.top_message);
                            tL_forumTopic2.topicStartMessage = (TLRPC.Message) jv6Var4.f(tL_forumTopic2.id);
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
                            tL_message.peer_id = getMessagesController().C1(-j);
                            tL_forumTopic2.topicStartMessage.action = new TLRPC.TL_messageActionTopicCreate();
                            tL_forumTopic2.topicStartMessage.action.title = tL_forumTopic2.title;
                        }
                        arrayList6.add(tL_forumTopic2);
                        jv6Var7.k(tL_forumTopic2.id, tL_forumTopic2);
                        this.e.k(q(tL_forumTopic2.top_message, j), tL_forumTopic2);
                        i4 = i6;
                    } else if (!tL_forumTopic2.isShort && (tL_forumTopic = (TLRPC.TL_forumTopic) jv6Var7.f(tL_forumTopic2.id)) != null) {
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
                                jv6Var4 = jv6Var;
                                jv6Var6 = jv6Var3;
                                str2 = str;
                            }
                        }
                    }
                    z2 = true;
                    i6 = i4 + 1;
                    arrayList5 = arrayList;
                    jv6Var4 = jv6Var;
                    jv6Var6 = jv6Var3;
                    str2 = str;
                }
                i4 = i6;
                i6 = i4 + 1;
                arrayList5 = arrayList;
                jv6Var4 = jv6Var;
                jv6Var6 = jv6Var3;
                str2 = str;
            }
            jv6Var2 = jv6Var6;
            arrayList2 = arrayList7;
            arrayList3 = arrayList8;
        } else {
            jv6Var2 = jv6Var6;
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
            qs7 messagesStorage = getMessagesStorage();
            arrayList4 = arrayList6;
            messagesStorage.a.b(new yr7(messagesStorage, arrayList2, j, (byte) 5));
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
            if (arrayList4.size() >= i2 && i2 >= 0 && !f(j)) {
                longSparseIntArray.put(j, r1);
                getUserConfig().j().edit().putBoolean(str3 + j, r1).apply();
                z2 = true;
            }
        } else {
            w(j, arrayList3, null);
        }
        if (jv6Var7.m() > arrayList4.size()) {
            rk4.d("[TopicsController]: cache desynchronization");
            HashSet hashSet = new HashSet(jv6Var7.m());
            for (int i13 = 0; i13 < jv6Var7.m(); i13++) {
                hashSet.add(Long.valueOf(jv6Var7.j(i13)));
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
                jv6Var7.l(((Long) it.next()).longValue());
            }
            z2 = true;
        }
        if (z2) {
            z(j, false);
        }
        getNotificationCenter().k(v28.z5, Long.valueOf(j), Boolean.TRUE);
        if ((i == 0 || (i == 0 && !z)) && z && ((ArrayList) jv6Var2.f(j)).isEmpty()) {
            cn.g3(new uhc(this, j, (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w(long j, ArrayList arrayList, g60 g60Var) {
        TLMethod_messages_getForumTopicsByID tLMethod_messages_getForumTopicsByID;
        long j2 = -j;
        boolean F2 = getMessagesController().F2(j2);
        HashSet hashSet = new HashSet();
        int i = 0;
        if (F2) {
            TLMethod_messages_getSavedDialogsByID tLMethod_messages_getSavedDialogsByID = new TLMethod_messages_getSavedDialogsByID();
            while (i < arrayList.size()) {
                long n = im3.n(((TLRPC.TL_forumTopic) arrayList.get(i)).from_id);
                hashSet.add(Long.valueOf(n));
                tLMethod_messages_getSavedDialogsByID.ids.add(getMessagesController().n1(n));
                i++;
            }
            tLMethod_messages_getSavedDialogsByID.parent_peer = getMessagesController().n1(j2);
            tLMethod_messages_getForumTopicsByID = tLMethod_messages_getSavedDialogsByID;
        } else {
            TLMethod_messages_getForumTopicsByID tLMethod_messages_getForumTopicsByID2 = new TLMethod_messages_getForumTopicsByID();
            while (i < arrayList.size()) {
                i = jz6.f(((TLRPC.TL_forumTopic) arrayList.get(i)).id, i, 1, tLMethod_messages_getForumTopicsByID2.topics);
            }
            tLMethod_messages_getForumTopicsByID2.peer = getMessagesController().n1(j2);
            tLMethod_messages_getForumTopicsByID = tLMethod_messages_getForumTopicsByID2;
        }
        getConnectionsManager().sendRequest(tLMethod_messages_getForumTopicsByID, new nv0((Object) this, F2, j, (Object) hashSet, (Object) g60Var, (byte) 5));
    }

    public final void x(ArrayList arrayList, long j) {
        TLMethod_messages_reorderPinnedForumTopics tLMethod_messages_reorderPinnedForumTopics = new TLMethod_messages_reorderPinnedForumTopics();
        tLMethod_messages_reorderPinnedForumTopics.peer = getMessagesController().n1(-j);
        tLMethod_messages_reorderPinnedForumTopics.order.addAll(arrayList);
        tLMethod_messages_reorderPinnedForumTopics.force = true;
        a(j, arrayList, false);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_reorderPinnedForumTopics, null);
    }

    public final void y(int i, int i2, long j, long j2) {
        eic eicVar = new eic();
        eicVar.a = i;
        eicVar.b = i2;
        eicVar.c = j2;
        this.s.k(j, eicVar);
    }

    public final void z(long j, boolean z) {
        ArrayList arrayList = (ArrayList) this.a.f(j);
        if (arrayList != null) {
            if (this.r.get(j, 0) > 0) {
                Collections.sort(arrayList, new zea((byte) 21));
            }
            if (z) {
                getNotificationCenter().k(v28.z5, Long.valueOf(j), Boolean.TRUE);
            }
        }
    }
}
