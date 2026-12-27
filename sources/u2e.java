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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class u2e extends ii0 {
    public static final int[] w = new int[5];
    public fv6 a;
    public fv6 b;
    public LongSparseIntArray c;
    public LongSparseIntArray d;
    public fv6 e;
    public fv6 f;
    public LongSparseLongArray h;
    public LongSparseIntArray n;
    public LongSparseIntArray r;
    public fv6 s;

    public static long q(int i, long j) {
        return j + (i << 12);
    }

    public final void A(int i, long j, boolean z) {
        TLRPC.TL_forumTopic tL_forumTopic;
        z4d z4dVar = new z4d();
        long j2 = -j;
        z4dVar.peer = getMessagesController().n1(j2);
        z4dVar.topic_id = i;
        z4dVar.flags |= 4;
        z4dVar.closed = z;
        fv6 fv6Var = (fv6) this.b.f(j);
        if (fv6Var != null && (tL_forumTopic = (TLRPC.TL_forumTopic) fv6Var.f(i)) != null) {
            tL_forumTopic.closed = z;
            getMessagesStorage().m2(j2, tL_forumTopic, 8);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(z4dVar, new q2e());
    }

    public final void B(int i, long j, boolean z) {
        z4d z4dVar = new z4d();
        long j2 = -j;
        z4dVar.peer = getMessagesController().n1(j2);
        z4dVar.topic_id = i;
        z4dVar.flags = 8;
        z4dVar.hidden = !z;
        TLRPC.TL_forumTopic g = g(j, i);
        if (g != null) {
            boolean z2 = z4dVar.hidden;
            g.hidden = z2;
            if (z2) {
                g.closed = true;
            }
            E(j2, g, 44);
            getMessagesStorage().m2(j2, g, 44);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(z4dVar, null);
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
        an.h3(new k2e(this, j, arrayList, yg2.p0(getMessagesController().O0(Long.valueOf(j2))), j2, (byte) 0));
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
                            getMessagesStorage().m2(j, tL_forumTopic, 4);
                            z3 = true;
                        }
                    }
                }
                z2 = z3;
            }
            if (z && z2) {
                an.h3(new j2e(this, b));
            }
        }
    }

    public final void b(long j) {
        this.s.l(j);
    }

    public final void c() {
        an.h3(new j2e(this, (byte) 1));
    }

    public final void d(int i, int i2, long j) {
        p4d p4dVar = new p4d();
        long j2 = -j;
        p4dVar.peer = getMessagesController().n1(j2);
        p4dVar.top_msg_id = i;
        if (i2 == 0) {
            at7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new er7(messagesStorage, j2, i, (byte) 2));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(p4dVar, new p2e(this, j, i));
    }

    public final void e(ArrayList arrayList, long j) {
        ArrayList arrayList2 = (ArrayList) this.a.f(j);
        fv6 fv6Var = (fv6) this.b.f(j);
        if (fv6Var != null && arrayList2 != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                long intValue = ((Integer) arrayList.get(i)).intValue();
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) fv6Var.f(intValue);
                fv6Var.l(intValue);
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
        fv6 fv6Var = (fv6) this.b.f(j);
        if (fv6Var == null) {
            return null;
        }
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) fv6Var.f(j2);
        if (tL_forumTopic != null || !getMessagesController().F2(-j)) {
            return tL_forumTopic;
        }
        int i = jx4.a;
        return (TLRPC.TL_forumTopic) fv6Var.f((int) (j2 ^ (j2 >>> 32)));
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

    public final CharSequence j(TLRPC.Chat chat, vh7 vh7Var, TextPaint textPaint) {
        return k(chat, vh7Var, textPaint, null);
    }

    public final CharSequence k(TLRPC.Chat chat, vh7 vh7Var, TextPaint textPaint, Drawable[] drawableArr) {
        TLRPC.TL_forumTopic g;
        TLRPC.MessageReplyHeader messageReplyHeader = vh7Var.k.reply_to;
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
        return jx4.j(g, textPaint, drawableArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(long j, long j2) {
        v7d v7dVar;
        TLRPC.TL_forumTopic g = g(-j, j2);
        if (g == null || g.totalMessagesCount != 0) {
            return;
        }
        if (getMessagesController().F2(j)) {
            a8d a8dVar = new a8d();
            a8dVar.peer = getMessagesController().n1(j2);
            a8dVar.parent_peer = getMessagesController().n1(j);
            a8dVar.limit = 1;
            v7dVar = a8dVar;
        } else {
            v7d v7dVar2 = new v7d();
            v7dVar2.peer = getMessagesController().n1(j);
            v7dVar2.msg_id = (int) j2;
            v7dVar2.limit = 1;
            v7dVar = v7dVar2;
        }
        getConnectionsManager().sendRequest(v7dVar, new u27(this, g, j, j2, (byte) 3));
    }

    public final ArrayList m(long j) {
        return (ArrayList) this.a.f(j);
    }

    public final void n(final long j, final long j2, final e60 e60Var) {
        at7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new zi2((Object) messagesStorage, -j, (Object) new Consumer() { // from class: g2e
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void x(Object obj) {
                u2e u2eVar = u2e.this;
                u2eVar.getClass();
                an.h3(new a55(u2eVar, j, (ArrayList) obj, j2, e60Var));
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
        q6d q6dVar;
        fv6 fv6Var = this.s;
        LongSparseIntArray longSparseIntArray = this.c;
        int i2 = 0;
        if (longSparseIntArray.get(j, 0) != 0) {
            return;
        }
        if (a41.a) {
            mk4.b("load topics " + j + " fromCache=" + z + " loadType=" + i);
        }
        longSparseIntArray.put(j, 1);
        if (z) {
            at7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new zi2((Object) messagesStorage, -j, (Object) new Consumer() { // from class: l2e
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void x(Object obj) {
                    final ArrayList arrayList = (ArrayList) obj;
                    final u2e u2eVar = u2e.this;
                    final long j2 = j;
                    final boolean z2 = z;
                    final byte b = i;
                    an.h3(new Runnable() { // from class: n2e
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z3 = a41.a;
                            long j3 = j2;
                            ArrayList arrayList2 = arrayList;
                            if (z3) {
                                w50.q(arrayList2 == null ? 0 : arrayList2.size(), g19.o(j3, "loaded from cache ", " topics_count="));
                            }
                            u2e u2eVar2 = u2e.this;
                            u2eVar2.c.put(j3, 0);
                            u2eVar2.v(j3, arrayList2, null, z2, b, -1);
                            u2eVar2.z(j3, true);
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
            x7d x7dVar = new x7d();
            x7dVar.parent_peer = kq7.w1(this.currentAccount).n1(j2);
            s2e s2eVar = (s2e) fv6Var.f(j);
            if (s2eVar == null) {
                s2eVar = new s2e();
            }
            long j3 = 0;
            if (i != 0 && i != 3) {
                if (i != 1) {
                    q6dVar = x7dVar;
                } else {
                    x7dVar.limit = 100;
                    x7dVar.offset_date = s2eVar.b;
                    x7dVar.offset_id = s2eVar.a;
                    x7dVar.offset_peer = kq7.w1(this.currentAccount).n1(s2eVar.c);
                    q6dVar = x7dVar;
                    if (a41.a) {
                        StringBuilder sb = new StringBuilder("offset_date=");
                        sb.append(s2eVar.b);
                        sb.append(" offset_id=");
                        sb.append(s2eVar.a);
                        sb.append(" offset_topic=");
                        g19.r(s2eVar.c, sb);
                        q6dVar = x7dVar;
                    }
                }
            }
            ArrayList m = m(j);
            x7dVar.limit = 20;
            x7dVar.offset_id = ConnectionsManager.DEFAULT_DATACENTER_ID;
            x7dVar.offset_date = 0;
            x7dVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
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
                            j4 = q57.s(q57.s(q57.s(q57.s(j4, j3), Math.abs(dm3.n(tL_forumTopic.from_id))), tL_forumTopic.top_message), j5);
                            i2++;
                            j3 = 0;
                        }
                    }
                    j3 = j4;
                }
                x7dVar.hash = j3;
                q6dVar = x7dVar;
            }
            j3 = 0;
            x7dVar.hash = j3;
            q6dVar = x7dVar;
        } else {
            q6d q6dVar2 = new q6d();
            q6dVar2.peer = getMessagesController().n1(j2);
            q6dVar = q6dVar2;
            if (i == 0) {
                q6dVar2.limit = 20;
                q6dVar = q6dVar2;
            } else if (i == 1) {
                q6dVar2.limit = 100;
                s2e s2eVar2 = (s2e) fv6Var.f(j);
                if (s2eVar2 == null) {
                    s2eVar2 = new s2e();
                }
                q6dVar2.offset_date = s2eVar2.b;
                q6dVar2.offset_id = s2eVar2.a;
                q6dVar2.offset_topic = (int) s2eVar2.c;
                q6dVar = q6dVar2;
                if (a41.a) {
                    StringBuilder sb2 = new StringBuilder("offset_date=");
                    sb2.append(s2eVar2.b);
                    sb2.append(" offset_id=");
                    sb2.append(s2eVar2.a);
                    sb2.append(" offset_topic=");
                    g19.r(s2eVar2.c, sb2);
                    q6dVar = q6dVar2;
                }
            }
        }
        getConnectionsManager().sendRequest(q6dVar, new RequestDelegate() { // from class: m2e
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final fv6 fv6Var2 = new fv6();
                boolean z2 = tLObject instanceof anc;
                final u2e u2eVar = u2e.this;
                final long j6 = j;
                final byte b = i;
                int i3 = 0;
                if (z2) {
                    final anc ancVar = (anc) tLObject;
                    while (i3 < ancVar.messages.size()) {
                        fv6Var2.k(ancVar.messages.get(i3).id, ancVar.messages.get(i3));
                        i3++;
                    }
                    final byte b2 = 0;
                    an.h3(new Runnable() { // from class: o2e
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            zmc zmcVar = ancVar;
                            switch (b3) {
                                case 0:
                                    anc ancVar2 = (anc) zmcVar;
                                    u2e u2eVar2 = u2eVar;
                                    u2eVar2.getMessagesStorage().r1(ancVar2.users, ancVar2.chats, true, true);
                                    u2eVar2.getMessagesController().q4(ancVar2.users, false);
                                    u2eVar2.getMessagesController().j4(ancVar2.chats, false);
                                    LongSparseIntArray longSparseIntArray2 = u2eVar2.c;
                                    long j7 = j6;
                                    longSparseIntArray2.put(j7, 0);
                                    ArrayList l = jx4.l(ancVar2.dialogs);
                                    int size = ancVar2.dialogs.size();
                                    fv6 fv6Var3 = fv6Var2;
                                    byte b4 = b;
                                    u2eVar2.v(j7, l, fv6Var3, false, b4, size);
                                    u2eVar2.z(j7, true);
                                    u2eVar2.getMessagesStorage().H1(u2eVar2.getConnectionsManager().getCurrentTime(), -j7, (List) u2eVar2.a.f(j7), true);
                                    u2eVar2.getMessagesStorage().o1(ancVar2.messages, false, true, false, 0, false, 0, 0L);
                                    if (!ancVar2.dialogs.isEmpty() && b4 == 1) {
                                        TLRPC.TL_monoForumDialog tL_monoForumDialog = (TLRPC.TL_monoForumDialog) w50.g(1, ancVar2.dialogs);
                                        TLRPC.Message message2 = (TLRPC.Message) fv6Var3.f(tL_monoForumDialog.top_message);
                                        u2eVar2.y(tL_monoForumDialog.top_message, message2 != null ? message2.date : 0, j7, dm3.n(tL_monoForumDialog.peer));
                                        break;
                                    } else if (u2eVar2.m(j7) == null || u2eVar2.m(j7).size() < ancVar2.dialogs.size()) {
                                        u2eVar2.b(j7);
                                        u2eVar2.p(j7);
                                        break;
                                    }
                                    break;
                                default:
                                    cnc cncVar = (cnc) zmcVar;
                                    u2e u2eVar3 = u2eVar;
                                    u2eVar3.getMessagesStorage().r1(cncVar.users, cncVar.chats, true, true);
                                    u2eVar3.getMessagesController().q4(cncVar.users, false);
                                    u2eVar3.getMessagesController().j4(cncVar.chats, false);
                                    LongSparseIntArray longSparseIntArray3 = u2eVar3.c;
                                    long j8 = j6;
                                    longSparseIntArray3.put(j8, 0);
                                    ArrayList l2 = jx4.l(cncVar.dialogs);
                                    int i4 = cncVar.count;
                                    fv6 fv6Var4 = fv6Var2;
                                    byte b5 = b;
                                    u2eVar3.v(j8, l2, fv6Var4, false, b5, i4);
                                    u2eVar3.z(j8, true);
                                    u2eVar3.getMessagesStorage().H1(u2eVar3.getConnectionsManager().getCurrentTime(), -j8, (List) u2eVar3.a.f(j8), true);
                                    u2eVar3.getMessagesStorage().o1(cncVar.messages, false, true, false, 0, false, 0, 0L);
                                    if (!cncVar.dialogs.isEmpty() && b5 == 1) {
                                        TLRPC.TL_monoForumDialog tL_monoForumDialog2 = (TLRPC.TL_monoForumDialog) w50.g(1, cncVar.dialogs);
                                        TLRPC.Message message3 = (TLRPC.Message) fv6Var4.f(tL_monoForumDialog2.top_message);
                                        u2eVar3.y(tL_monoForumDialog2.top_message, message3 != null ? message3.date : 0, j8, dm3.n(tL_monoForumDialog2.peer));
                                        break;
                                    } else if (u2eVar3.m(j8) == null || u2eVar3.m(j8).size() < cncVar.count) {
                                        u2eVar3.b(j8);
                                        u2eVar3.p(j8);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (tLObject instanceof cnc) {
                    final cnc cncVar = (cnc) tLObject;
                    while (i3 < cncVar.messages.size()) {
                        fv6Var2.k(cncVar.messages.get(i3).id, cncVar.messages.get(i3));
                        i3++;
                    }
                    final byte b3 = 1;
                    an.h3(new Runnable() { // from class: o2e
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            zmc zmcVar = cncVar;
                            switch (b32) {
                                case 0:
                                    anc ancVar2 = (anc) zmcVar;
                                    u2e u2eVar2 = u2eVar;
                                    u2eVar2.getMessagesStorage().r1(ancVar2.users, ancVar2.chats, true, true);
                                    u2eVar2.getMessagesController().q4(ancVar2.users, false);
                                    u2eVar2.getMessagesController().j4(ancVar2.chats, false);
                                    LongSparseIntArray longSparseIntArray2 = u2eVar2.c;
                                    long j7 = j6;
                                    longSparseIntArray2.put(j7, 0);
                                    ArrayList l = jx4.l(ancVar2.dialogs);
                                    int size = ancVar2.dialogs.size();
                                    fv6 fv6Var3 = fv6Var2;
                                    byte b4 = b;
                                    u2eVar2.v(j7, l, fv6Var3, false, b4, size);
                                    u2eVar2.z(j7, true);
                                    u2eVar2.getMessagesStorage().H1(u2eVar2.getConnectionsManager().getCurrentTime(), -j7, (List) u2eVar2.a.f(j7), true);
                                    u2eVar2.getMessagesStorage().o1(ancVar2.messages, false, true, false, 0, false, 0, 0L);
                                    if (!ancVar2.dialogs.isEmpty() && b4 == 1) {
                                        TLRPC.TL_monoForumDialog tL_monoForumDialog = (TLRPC.TL_monoForumDialog) w50.g(1, ancVar2.dialogs);
                                        TLRPC.Message message2 = (TLRPC.Message) fv6Var3.f(tL_monoForumDialog.top_message);
                                        u2eVar2.y(tL_monoForumDialog.top_message, message2 != null ? message2.date : 0, j7, dm3.n(tL_monoForumDialog.peer));
                                        break;
                                    } else if (u2eVar2.m(j7) == null || u2eVar2.m(j7).size() < ancVar2.dialogs.size()) {
                                        u2eVar2.b(j7);
                                        u2eVar2.p(j7);
                                        break;
                                    }
                                    break;
                                default:
                                    cnc cncVar2 = (cnc) zmcVar;
                                    u2e u2eVar3 = u2eVar;
                                    u2eVar3.getMessagesStorage().r1(cncVar2.users, cncVar2.chats, true, true);
                                    u2eVar3.getMessagesController().q4(cncVar2.users, false);
                                    u2eVar3.getMessagesController().j4(cncVar2.chats, false);
                                    LongSparseIntArray longSparseIntArray3 = u2eVar3.c;
                                    long j8 = j6;
                                    longSparseIntArray3.put(j8, 0);
                                    ArrayList l2 = jx4.l(cncVar2.dialogs);
                                    int i4 = cncVar2.count;
                                    fv6 fv6Var4 = fv6Var2;
                                    byte b5 = b;
                                    u2eVar3.v(j8, l2, fv6Var4, false, b5, i4);
                                    u2eVar3.z(j8, true);
                                    u2eVar3.getMessagesStorage().H1(u2eVar3.getConnectionsManager().getCurrentTime(), -j8, (List) u2eVar3.a.f(j8), true);
                                    u2eVar3.getMessagesStorage().o1(cncVar2.messages, false, true, false, 0, false, 0, 0L);
                                    if (!cncVar2.dialogs.isEmpty() && b5 == 1) {
                                        TLRPC.TL_monoForumDialog tL_monoForumDialog2 = (TLRPC.TL_monoForumDialog) w50.g(1, cncVar2.dialogs);
                                        TLRPC.Message message3 = (TLRPC.Message) fv6Var4.f(tL_monoForumDialog2.top_message);
                                        u2eVar3.y(tL_monoForumDialog2.top_message, message3 != null ? message3.date : 0, j8, dm3.n(tL_monoForumDialog2.peer));
                                        break;
                                    } else if (u2eVar3.m(j8) == null || u2eVar3.m(j8).size() < cncVar2.count) {
                                        u2eVar3.b(j8);
                                        u2eVar3.p(j8);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (tLObject instanceof bnc) {
                    an.h3(new nya(u2eVar, j6, (bnc) tLObject, (byte) 11));
                    return;
                }
                if (!(tLObject instanceof TLRPC.TL_messages_forumTopics)) {
                    an.h3(new i2e(u2eVar, j6, (byte) 0));
                    return;
                }
                final TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
                while (i3 < tL_messages_forumTopics.messages.size()) {
                    fv6Var2.k(tL_messages_forumTopics.messages.get(i3).id, tL_messages_forumTopics.messages.get(i3));
                    i3++;
                }
                an.h3(new Runnable() { // from class: h2e
                    @Override // java.lang.Runnable
                    public final void run() {
                        u2e u2eVar2 = u2e.this;
                        fv6 fv6Var3 = u2eVar2.a;
                        at7 messagesStorage2 = u2eVar2.getMessagesStorage();
                        TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = tL_messages_forumTopics;
                        messagesStorage2.r1(tL_messages_forumTopics2.users, tL_messages_forumTopics2.chats, true, true);
                        u2eVar2.getMessagesController().q4(tL_messages_forumTopics2.users, false);
                        u2eVar2.getMessagesController().j4(tL_messages_forumTopics2.chats, false);
                        LongSparseIntArray longSparseIntArray2 = u2eVar2.c;
                        long j7 = j6;
                        longSparseIntArray2.put(j7, 0);
                        TLRPC.TL_messages_forumTopics tL_messages_forumTopics3 = tL_messages_forumTopics;
                        ArrayList<Long> arrayList = tL_messages_forumTopics3.top_icons;
                        if (arrayList != null) {
                            u2eVar2.f.k(j7, arrayList);
                            u2eVar2.h.put(j7, System.currentTimeMillis());
                        }
                        byte b4 = b;
                        if (b4 == 0 && tL_messages_forumTopics3.count == 0 && tL_messages_forumTopics3.topics.isEmpty()) {
                            fv6Var3.l(j7);
                            u2eVar2.b.l(j7);
                        }
                        ArrayList<TLRPC.TL_forumTopic> arrayList2 = tL_messages_forumTopics3.topics;
                        int i4 = tL_messages_forumTopics2.count;
                        fv6 fv6Var4 = fv6Var2;
                        u2eVar2.v(j7, arrayList2, fv6Var4, false, b4, i4);
                        u2eVar2.z(j7, true);
                        u2eVar2.getMessagesStorage().H1(u2eVar2.getConnectionsManager().getCurrentTime(), -j7, (List) fv6Var3.f(j7), true);
                        u2eVar2.getMessagesStorage().o1(tL_messages_forumTopics3.messages, false, true, false, 0, false, 0, 0L);
                        if (!tL_messages_forumTopics3.topics.isEmpty() && b4 == 1) {
                            TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) w50.g(1, tL_messages_forumTopics3.topics);
                            TLRPC.Message message2 = (TLRPC.Message) fv6Var4.f(tL_forumTopic2.top_message);
                            u2eVar2.y(tL_forumTopic2.top_message, message2 != null ? message2.date : 0, j7, tL_forumTopic2.id);
                        } else if (u2eVar2.m(j7) == null || u2eVar2.m(j7).size() < tL_messages_forumTopics3.count) {
                            u2eVar2.b(j7);
                            u2eVar2.p(j7);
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
        fv6 fv6Var = this.a;
        fv6 fv6Var2 = this.b;
        long j2 = -j;
        fv6 fv6Var3 = (fv6) fv6Var2.f(j2);
        if (g(j2, tL_forumTopic.id) != null) {
            return;
        }
        if (fv6Var3 == null) {
            fv6Var3 = new fv6();
            fv6Var2.k(j2, fv6Var3);
        }
        ArrayList arrayList = (ArrayList) fv6Var.f(j2);
        if (arrayList == null) {
            arrayList = qz6.r(fv6Var, j2);
        }
        fv6Var3.k(tL_forumTopic.id, tL_forumTopic);
        arrayList.add(tL_forumTopic);
        if (z) {
            getMessagesStorage().H1(getConnectionsManager().getCurrentTime(), j, Collections.singletonList(tL_forumTopic), false);
        }
        z(j2, true);
    }

    public final void s(long j, ubc ubcVar) {
        int i;
        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
        tL_forumTopic.id = ubcVar.topic_id;
        int i2 = ubcVar.flags;
        if ((i2 & 1) != 0) {
            tL_forumTopic.title = ubcVar.title;
            i = 1;
        } else {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            tL_forumTopic.icon_emoji_id = ubcVar.icon_emoji_id;
            i |= 2;
        }
        if ((i2 & 4) != 0) {
            tL_forumTopic.closed = ubcVar.closed;
            i |= 8;
        }
        if ((i2 & 8) != 0) {
            tL_forumTopic.hidden = ubcVar.hidden;
            i |= 32;
        }
        if (i == 0) {
            return;
        }
        E(j, tL_forumTopic, i);
        getMessagesStorage().m2(j, tL_forumTopic, i);
    }

    public final void t(long j, long j2) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(zs7.a(-j, j2));
        an.h3(new rud((Object) this, (Object) arrayList, (byte) 5));
    }

    public final void u(long j, int i, boolean z, e eVar) {
        jcd jcdVar = new jcd();
        jcdVar.peer = getMessagesController().n1(-j);
        jcdVar.topic_id = i;
        jcdVar.pinned = z;
        ArrayList h = h(j);
        ArrayList arrayList = new ArrayList(h);
        arrayList.remove(Integer.valueOf(i));
        if (z) {
            arrayList.add(0, Integer.valueOf(i));
        }
        a(j, arrayList, true);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(jcdVar, new wv0((Object) this, (Object) eVar, j, (Object) h, (byte) 8));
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
    public final void v(long j, ArrayList arrayList, fv6 fv6Var, boolean z, int i, int i2) {
        fv6 fv6Var2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        boolean z2;
        ArrayList arrayList4;
        ?? r1;
        fv6 fv6Var3;
        String str;
        TLRPC.TL_forumTopic tL_forumTopic;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList5 = arrayList;
        fv6 fv6Var4 = fv6Var;
        LongSparseIntArray longSparseIntArray = this.d;
        fv6 fv6Var5 = this.b;
        fv6 fv6Var6 = this.a;
        String str2 = "topics_end_reached_";
        if (i == 3 && getMessagesController().F2(-j)) {
            getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
            fv6Var6.l(j);
            fv6Var5.l(j);
            longSparseIntArray.delete(j);
            b(j);
        }
        if (a41.a) {
            StringBuilder sb = new StringBuilder("processTopics=new_topics_size=");
            sb.append(arrayList5 == null ? 0 : arrayList5.size());
            sb.append(" fromCache=");
            sb.append(z);
            sb.append(" load_type=");
            sb.append(i);
            sb.append(" totalCount=");
            sb.append(i2);
            mk4.b(sb.toString());
        }
        ArrayList arrayList6 = (ArrayList) fv6Var6.f(j);
        fv6 fv6Var7 = (fv6) fv6Var5.f(j);
        if (arrayList6 == null) {
            arrayList6 = qz6.r(fv6Var6, j);
        }
        if (fv6Var7 == null) {
            fv6Var7 = new fv6();
            fv6Var5.k(j, fv6Var7);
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
                    fv6Var3 = fv6Var6;
                    str = str2;
                    arrayList9.add(Long.valueOf(tL_forumTopic2.id));
                    arrayList7 = arrayList9;
                } else {
                    fv6Var3 = fv6Var6;
                    str = str2;
                    if (!fv6Var7.d(tL_forumTopic2.id)) {
                        if (fv6Var4 != null) {
                            tL_forumTopic2.topMessage = (TLRPC.Message) fv6Var4.f(tL_forumTopic2.top_message);
                            tL_forumTopic2.topicStartMessage = (TLRPC.Message) fv6Var4.f(tL_forumTopic2.id);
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
                        fv6Var7.k(tL_forumTopic2.id, tL_forumTopic2);
                        this.e.k(q(tL_forumTopic2.top_message, j), tL_forumTopic2);
                        i4 = i6;
                    } else if (!tL_forumTopic2.isShort && (tL_forumTopic = (TLRPC.TL_forumTopic) fv6Var7.f(tL_forumTopic2.id)) != null) {
                        boolean z3 = tL_forumTopic.closed;
                        boolean z4 = tL_forumTopic2.closed;
                        if (z3 != z4) {
                            tL_forumTopic.closed = z4;
                            getMessagesStorage().m2(-j, tL_forumTopic2, 8);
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
                                getMessagesStorage().m2(-j, tL_forumTopic2, i5);
                            } else {
                                i6 = i4 + 1;
                                arrayList5 = arrayList;
                                fv6Var4 = fv6Var;
                                fv6Var6 = fv6Var3;
                                str2 = str;
                            }
                        }
                    }
                    z2 = true;
                    i6 = i4 + 1;
                    arrayList5 = arrayList;
                    fv6Var4 = fv6Var;
                    fv6Var6 = fv6Var3;
                    str2 = str;
                }
                i4 = i6;
                i6 = i4 + 1;
                arrayList5 = arrayList;
                fv6Var4 = fv6Var;
                fv6Var6 = fv6Var3;
                str2 = str;
            }
            fv6Var2 = fv6Var6;
            arrayList2 = arrayList7;
            arrayList3 = arrayList8;
        } else {
            fv6Var2 = fv6Var6;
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
            at7 messagesStorage = getMessagesStorage();
            arrayList4 = arrayList6;
            messagesStorage.a.b(new hs7(messagesStorage, arrayList2, j, (byte) 5));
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
        if (fv6Var7.m() > arrayList4.size()) {
            mk4.d("[TopicsController]: cache desynchronization");
            HashSet hashSet = new HashSet(fv6Var7.m());
            for (int i13 = 0; i13 < fv6Var7.m(); i13++) {
                hashSet.add(Long.valueOf(fv6Var7.j(i13)));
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
                fv6Var7.l(((Long) it.next()).longValue());
            }
            z2 = true;
        }
        if (z2) {
            z(j, false);
        }
        getNotificationCenter().k(e38.z5, Long.valueOf(j), Boolean.TRUE);
        if ((i == 0 || (i == 0 && !z)) && z && ((ArrayList) fv6Var2.f(j)).isEmpty()) {
            an.h3(new i2e(this, j, (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w(long j, ArrayList arrayList, e60 e60Var) {
        r6d r6dVar;
        long j2 = -j;
        boolean F2 = getMessagesController().F2(j2);
        HashSet hashSet = new HashSet();
        int i = 0;
        if (F2) {
            y7d y7dVar = new y7d();
            while (i < arrayList.size()) {
                long n = dm3.n(((TLRPC.TL_forumTopic) arrayList.get(i)).from_id);
                hashSet.add(Long.valueOf(n));
                y7dVar.ids.add(getMessagesController().n1(n));
                i++;
            }
            y7dVar.parent_peer = getMessagesController().n1(j2);
            r6dVar = y7dVar;
        } else {
            r6d r6dVar2 = new r6d();
            while (i < arrayList.size()) {
                i = qz6.f(((TLRPC.TL_forumTopic) arrayList.get(i)).id, i, 1, r6dVar2.topics);
            }
            r6dVar2.peer = getMessagesController().n1(j2);
            r6dVar = r6dVar2;
        }
        getConnectionsManager().sendRequest(r6dVar, new jv0((Object) this, F2, j, (Object) hashSet, (Object) e60Var, (byte) 5));
    }

    public final void x(ArrayList arrayList, long j) {
        q9d q9dVar = new q9d();
        q9dVar.order = new ArrayList<>();
        q9dVar.peer = getMessagesController().n1(-j);
        q9dVar.order.addAll(arrayList);
        q9dVar.force = true;
        a(j, arrayList, false);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(q9dVar, null);
    }

    public final void y(int i, int i2, long j, long j2) {
        s2e s2eVar = new s2e();
        s2eVar.a = i;
        s2eVar.b = i2;
        s2eVar.c = j2;
        this.s.k(j, s2eVar);
    }

    public final void z(long j, boolean z) {
        ArrayList arrayList = (ArrayList) this.a.f(j);
        if (arrayList != null) {
            if (this.r.get(j, 0) > 0) {
                Collections.sort(arrayList, new rfa((byte) 23));
            }
            if (z) {
                getNotificationCenter().k(e38.z5, Long.valueOf(j), Boolean.TRUE);
            }
        }
    }
}
