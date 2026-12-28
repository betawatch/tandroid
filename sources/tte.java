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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class tte extends ph0 {
    public static final int[] w = new int[5];
    public xo6 a;
    public xo6 b;
    public LongSparseIntArray c;
    public LongSparseIntArray d;
    public xo6 e;
    public xo6 f;
    public LongSparseLongArray h;
    public LongSparseIntArray n;
    public LongSparseIntArray r;
    public xo6 s;

    public static long q(int i, long j) {
        return j + (i << 12);
    }

    public final void A(int i, long j, boolean z) {
        TLRPC.TL_forumTopic tL_forumTopic;
        bxd bxdVar = new bxd();
        long j2 = -j;
        bxdVar.peer = getMessagesController().n1(j2);
        bxdVar.topic_id = i;
        bxdVar.flags |= 4;
        bxdVar.closed = z;
        xo6 xo6Var = (xo6) this.b.f(j);
        if (xo6Var != null && (tL_forumTopic = (TLRPC.TL_forumTopic) xo6Var.f(i)) != null) {
            tL_forumTopic.closed = z;
            getMessagesStorage().m2(j2, tL_forumTopic, 8);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(bxdVar, new pte());
    }

    public final void B(int i, long j, boolean z) {
        bxd bxdVar = new bxd();
        long j2 = -j;
        bxdVar.peer = getMessagesController().n1(j2);
        bxdVar.topic_id = i;
        bxdVar.flags = 8;
        bxdVar.hidden = !z;
        TLRPC.TL_forumTopic g = g(j, i);
        if (g != null) {
            boolean z2 = bxdVar.hidden;
            g.hidden = z2;
            if (z2) {
                g.closed = true;
            }
            E(j2, g, 44);
            getMessagesStorage().m2(j2, g, 44);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(bxdVar, null);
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
        nm.h3(new jte(this, j, arrayList, pe2.p0(getMessagesController().O0(Long.valueOf(j2))), j2, (byte) 0));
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
                nm.h3(new ite(this, b));
            }
        }
    }

    public final void b(long j) {
        this.s.l(j);
    }

    public final void c() {
        nm.h3(new ite(this, (byte) 1));
    }

    public final void d(int i, int i2, long j) {
        rwd rwdVar = new rwd();
        long j2 = -j;
        rwdVar.peer = getMessagesController().n1(j2);
        rwdVar.top_msg_id = i;
        if (i2 == 0) {
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new xj7(messagesStorage, j2, i, (byte) 2));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(rwdVar, new ote(this, j, i));
    }

    public final void e(ArrayList arrayList, long j) {
        ArrayList arrayList2 = (ArrayList) this.a.f(j);
        xo6 xo6Var = (xo6) this.b.f(j);
        if (xo6Var != null && arrayList2 != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                long intValue = ((Integer) arrayList.get(i)).intValue();
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) xo6Var.f(intValue);
                xo6Var.l(intValue);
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
        xo6 xo6Var = (xo6) this.b.f(j);
        if (xo6Var == null) {
            return null;
        }
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) xo6Var.f(j2);
        if (tL_forumTopic != null || !getMessagesController().F2(-j)) {
            return tL_forumTopic;
        }
        int i = kt4.a;
        return (TLRPC.TL_forumTopic) xo6Var.f((int) (j2 ^ (j2 >>> 32)));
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

    public final CharSequence j(tub tubVar, xa7 xa7Var, TextPaint textPaint) {
        return k(tubVar, xa7Var, textPaint, null);
    }

    public final CharSequence k(tub tubVar, xa7 xa7Var, TextPaint textPaint, Drawable[] drawableArr) {
        TLRPC.TL_forumTopic g;
        TLRPC.MessageReplyHeader messageReplyHeader = xa7Var.k.reply_to;
        if (messageReplyHeader == null) {
            return null;
        }
        int i = messageReplyHeader.reply_to_top_id;
        if (i == 0) {
            i = messageReplyHeader.reply_to_msg_id;
        }
        if (i == 0 || (g = g(tubVar.id, i)) == null) {
            return null;
        }
        return kt4.j(g, textPaint, drawableArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(long j, long j2) {
        tzd tzdVar;
        TLRPC.TL_forumTopic g = g(-j, j2);
        if (g == null || g.totalMessagesCount != 0) {
            return;
        }
        if (getMessagesController().F2(j)) {
            yzd yzdVar = new yzd();
            yzdVar.peer = getMessagesController().n1(j2);
            yzdVar.parent_peer = getMessagesController().n1(j);
            yzdVar.limit = 1;
            tzdVar = yzdVar;
        } else {
            tzd tzdVar2 = new tzd();
            tzdVar2.peer = getMessagesController().n1(j);
            tzdVar2.msg_id = (int) j2;
            tzdVar2.limit = 1;
            tzdVar = tzdVar2;
        }
        getConnectionsManager().sendRequest(tzdVar, new yv6(this, g, j, j2, (byte) 3));
    }

    public final ArrayList m(long j) {
        return (ArrayList) this.a.f(j);
    }

    public final void n(final long j, final long j2, final p50 p50Var) {
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new ng2((Object) messagesStorage, -j, (Object) new Consumer() { // from class: fte
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void x(Object obj) {
                tte tteVar = tte.this;
                tteVar.getClass();
                nm.h3(new z05(tteVar, j, (ArrayList) obj, j2, p50Var));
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
        ryd rydVar;
        xo6 xo6Var = this.s;
        LongSparseIntArray longSparseIntArray = this.c;
        int i2 = 0;
        if (longSparseIntArray.get(j, 0) != 0) {
            return;
        }
        if (y21.a) {
            tg4.b("load topics " + j + " fromCache=" + z + " loadType=" + i);
        }
        longSparseIntArray.put(j, 1);
        if (z) {
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ng2((Object) messagesStorage, -j, (Object) new Consumer() { // from class: kte
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void x(Object obj) {
                    final ArrayList arrayList = (ArrayList) obj;
                    final tte tteVar = tte.this;
                    final long j2 = j;
                    final boolean z2 = z;
                    final byte b = i;
                    nm.h3(new Runnable() { // from class: mte
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z3 = y21.a;
                            long j3 = j2;
                            ArrayList arrayList2 = arrayList;
                            if (z3) {
                                h50.q(arrayList2 == null ? 0 : arrayList2.size(), vs8.o(j3, "loaded from cache ", " topics_count="));
                            }
                            tte tteVar2 = tte.this;
                            tteVar2.c.put(j3, 0);
                            tteVar2.v(j3, arrayList2, null, z2, b, -1);
                            tteVar2.z(j3, true);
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
            vzd vzdVar = new vzd();
            vzdVar.parent_peer = gj7.w1(this.currentAccount).n1(j2);
            rte rteVar = (rte) xo6Var.f(j);
            if (rteVar == null) {
                rteVar = new rte();
            }
            long j3 = 0;
            if (i != 0 && i != 3) {
                if (i != 1) {
                    rydVar = vzdVar;
                } else {
                    vzdVar.limit = 100;
                    vzdVar.offset_date = rteVar.b;
                    vzdVar.offset_id = rteVar.a;
                    vzdVar.offset_peer = gj7.w1(this.currentAccount).n1(rteVar.c);
                    rydVar = vzdVar;
                    if (y21.a) {
                        StringBuilder sb = new StringBuilder("offset_date=");
                        sb.append(rteVar.b);
                        sb.append(" offset_id=");
                        sb.append(rteVar.a);
                        sb.append(" offset_topic=");
                        vs8.r(rteVar.c, sb);
                        rydVar = vzdVar;
                    }
                }
            }
            ArrayList m = m(j);
            vzdVar.limit = 20;
            vzdVar.offset_id = ConnectionsManager.DEFAULT_DATACENTER_ID;
            vzdVar.offset_date = 0;
            vzdVar.offset_peer = new x5c();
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
                            j4 = sy6.s(sy6.s(sy6.s(sy6.s(j4, j3), Math.abs(fj3.n(tL_forumTopic.from_id))), tL_forumTopic.top_message), j5);
                            i2++;
                            j3 = 0;
                        }
                    }
                    j3 = j4;
                }
                vzdVar.hash = j3;
                rydVar = vzdVar;
            }
            j3 = 0;
            vzdVar.hash = j3;
            rydVar = vzdVar;
        } else {
            ryd rydVar2 = new ryd();
            rydVar2.peer = getMessagesController().n1(j2);
            rydVar = rydVar2;
            if (i == 0) {
                rydVar2.limit = 20;
                rydVar = rydVar2;
            } else if (i == 1) {
                rydVar2.limit = 100;
                rte rteVar2 = (rte) xo6Var.f(j);
                if (rteVar2 == null) {
                    rteVar2 = new rte();
                }
                rydVar2.offset_date = rteVar2.b;
                rydVar2.offset_id = rteVar2.a;
                rydVar2.offset_topic = (int) rteVar2.c;
                rydVar = rydVar2;
                if (y21.a) {
                    StringBuilder sb2 = new StringBuilder("offset_date=");
                    sb2.append(rteVar2.b);
                    sb2.append(" offset_id=");
                    sb2.append(rteVar2.a);
                    sb2.append(" offset_topic=");
                    vs8.r(rteVar2.c, sb2);
                    rydVar = rydVar2;
                }
            }
        }
        getConnectionsManager().sendRequest(rydVar, new RequestDelegate() { // from class: lte
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final xo6 xo6Var2 = new xo6();
                boolean z2 = tLObject instanceof idd;
                final tte tteVar = tte.this;
                final long j6 = j;
                final byte b = i;
                int i3 = 0;
                if (z2) {
                    final idd iddVar = (idd) tLObject;
                    while (i3 < iddVar.messages.size()) {
                        xo6Var2.k(iddVar.messages.get(i3).id, iddVar.messages.get(i3));
                        i3++;
                    }
                    final byte b2 = 0;
                    nm.h3(new Runnable() { // from class: nte
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            hdd hddVar = iddVar;
                            switch (b3) {
                                case 0:
                                    idd iddVar2 = (idd) hddVar;
                                    tte tteVar2 = tteVar;
                                    tteVar2.getMessagesStorage().r1(iddVar2.users, iddVar2.chats, true, true);
                                    tteVar2.getMessagesController().q4(iddVar2.users, false);
                                    tteVar2.getMessagesController().j4(iddVar2.chats, false);
                                    LongSparseIntArray longSparseIntArray2 = tteVar2.c;
                                    long j7 = j6;
                                    longSparseIntArray2.put(j7, 0);
                                    ArrayList l = kt4.l(iddVar2.dialogs);
                                    int size = iddVar2.dialogs.size();
                                    xo6 xo6Var3 = xo6Var2;
                                    byte b4 = b;
                                    tteVar2.v(j7, l, xo6Var3, false, b4, size);
                                    tteVar2.z(j7, true);
                                    tteVar2.getMessagesStorage().H1(tteVar2.getConnectionsManager().getCurrentTime(), -j7, (List) tteVar2.a.f(j7), true);
                                    tteVar2.getMessagesStorage().o1(iddVar2.messages, false, true, false, 0, false, 0, 0L);
                                    if (!iddVar2.dialogs.isEmpty() && b4 == 1) {
                                        amc amcVar = (amc) h50.g(1, iddVar2.dialogs);
                                        TLRPC.Message message2 = (TLRPC.Message) xo6Var3.f(amcVar.top_message);
                                        tteVar2.y(amcVar.top_message, message2 != null ? message2.date : 0, j7, fj3.n(amcVar.peer));
                                        break;
                                    } else if (tteVar2.m(j7) == null || tteVar2.m(j7).size() < iddVar2.dialogs.size()) {
                                        tteVar2.b(j7);
                                        tteVar2.p(j7);
                                        break;
                                    }
                                    break;
                                default:
                                    kdd kddVar = (kdd) hddVar;
                                    tte tteVar3 = tteVar;
                                    tteVar3.getMessagesStorage().r1(kddVar.users, kddVar.chats, true, true);
                                    tteVar3.getMessagesController().q4(kddVar.users, false);
                                    tteVar3.getMessagesController().j4(kddVar.chats, false);
                                    LongSparseIntArray longSparseIntArray3 = tteVar3.c;
                                    long j8 = j6;
                                    longSparseIntArray3.put(j8, 0);
                                    ArrayList l2 = kt4.l(kddVar.dialogs);
                                    int i4 = kddVar.count;
                                    xo6 xo6Var4 = xo6Var2;
                                    byte b5 = b;
                                    tteVar3.v(j8, l2, xo6Var4, false, b5, i4);
                                    tteVar3.z(j8, true);
                                    tteVar3.getMessagesStorage().H1(tteVar3.getConnectionsManager().getCurrentTime(), -j8, (List) tteVar3.a.f(j8), true);
                                    tteVar3.getMessagesStorage().o1(kddVar.messages, false, true, false, 0, false, 0, 0L);
                                    if (!kddVar.dialogs.isEmpty() && b5 == 1) {
                                        amc amcVar2 = (amc) h50.g(1, kddVar.dialogs);
                                        TLRPC.Message message3 = (TLRPC.Message) xo6Var4.f(amcVar2.top_message);
                                        tteVar3.y(amcVar2.top_message, message3 != null ? message3.date : 0, j8, fj3.n(amcVar2.peer));
                                        break;
                                    } else if (tteVar3.m(j8) == null || tteVar3.m(j8).size() < kddVar.count) {
                                        tteVar3.b(j8);
                                        tteVar3.p(j8);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (tLObject instanceof kdd) {
                    final kdd kddVar = (kdd) tLObject;
                    while (i3 < kddVar.messages.size()) {
                        xo6Var2.k(kddVar.messages.get(i3).id, kddVar.messages.get(i3));
                        i3++;
                    }
                    final byte b3 = 1;
                    nm.h3(new Runnable() { // from class: nte
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            hdd hddVar = kddVar;
                            switch (b32) {
                                case 0:
                                    idd iddVar2 = (idd) hddVar;
                                    tte tteVar2 = tteVar;
                                    tteVar2.getMessagesStorage().r1(iddVar2.users, iddVar2.chats, true, true);
                                    tteVar2.getMessagesController().q4(iddVar2.users, false);
                                    tteVar2.getMessagesController().j4(iddVar2.chats, false);
                                    LongSparseIntArray longSparseIntArray2 = tteVar2.c;
                                    long j7 = j6;
                                    longSparseIntArray2.put(j7, 0);
                                    ArrayList l = kt4.l(iddVar2.dialogs);
                                    int size = iddVar2.dialogs.size();
                                    xo6 xo6Var3 = xo6Var2;
                                    byte b4 = b;
                                    tteVar2.v(j7, l, xo6Var3, false, b4, size);
                                    tteVar2.z(j7, true);
                                    tteVar2.getMessagesStorage().H1(tteVar2.getConnectionsManager().getCurrentTime(), -j7, (List) tteVar2.a.f(j7), true);
                                    tteVar2.getMessagesStorage().o1(iddVar2.messages, false, true, false, 0, false, 0, 0L);
                                    if (!iddVar2.dialogs.isEmpty() && b4 == 1) {
                                        amc amcVar = (amc) h50.g(1, iddVar2.dialogs);
                                        TLRPC.Message message2 = (TLRPC.Message) xo6Var3.f(amcVar.top_message);
                                        tteVar2.y(amcVar.top_message, message2 != null ? message2.date : 0, j7, fj3.n(amcVar.peer));
                                        break;
                                    } else if (tteVar2.m(j7) == null || tteVar2.m(j7).size() < iddVar2.dialogs.size()) {
                                        tteVar2.b(j7);
                                        tteVar2.p(j7);
                                        break;
                                    }
                                    break;
                                default:
                                    kdd kddVar2 = (kdd) hddVar;
                                    tte tteVar3 = tteVar;
                                    tteVar3.getMessagesStorage().r1(kddVar2.users, kddVar2.chats, true, true);
                                    tteVar3.getMessagesController().q4(kddVar2.users, false);
                                    tteVar3.getMessagesController().j4(kddVar2.chats, false);
                                    LongSparseIntArray longSparseIntArray3 = tteVar3.c;
                                    long j8 = j6;
                                    longSparseIntArray3.put(j8, 0);
                                    ArrayList l2 = kt4.l(kddVar2.dialogs);
                                    int i4 = kddVar2.count;
                                    xo6 xo6Var4 = xo6Var2;
                                    byte b5 = b;
                                    tteVar3.v(j8, l2, xo6Var4, false, b5, i4);
                                    tteVar3.z(j8, true);
                                    tteVar3.getMessagesStorage().H1(tteVar3.getConnectionsManager().getCurrentTime(), -j8, (List) tteVar3.a.f(j8), true);
                                    tteVar3.getMessagesStorage().o1(kddVar2.messages, false, true, false, 0, false, 0, 0L);
                                    if (!kddVar2.dialogs.isEmpty() && b5 == 1) {
                                        amc amcVar2 = (amc) h50.g(1, kddVar2.dialogs);
                                        TLRPC.Message message3 = (TLRPC.Message) xo6Var4.f(amcVar2.top_message);
                                        tteVar3.y(amcVar2.top_message, message3 != null ? message3.date : 0, j8, fj3.n(amcVar2.peer));
                                        break;
                                    } else if (tteVar3.m(j8) == null || tteVar3.m(j8).size() < kddVar2.count) {
                                        tteVar3.b(j8);
                                        tteVar3.p(j8);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (tLObject instanceof jdd) {
                    nm.h3(new eoa(tteVar, j6, (jdd) tLObject, (byte) 11));
                    return;
                }
                if (!(tLObject instanceof acd)) {
                    nm.h3(new hte(tteVar, j6, (byte) 0));
                    return;
                }
                final acd acdVar = (acd) tLObject;
                while (i3 < acdVar.messages.size()) {
                    xo6Var2.k(acdVar.messages.get(i3).id, acdVar.messages.get(i3));
                    i3++;
                }
                nm.h3(new Runnable() { // from class: gte
                    @Override // java.lang.Runnable
                    public final void run() {
                        tte tteVar2 = tte.this;
                        xo6 xo6Var3 = tteVar2.a;
                        xl7 messagesStorage2 = tteVar2.getMessagesStorage();
                        acd acdVar2 = acdVar;
                        messagesStorage2.r1(acdVar2.users, acdVar2.chats, true, true);
                        tteVar2.getMessagesController().q4(acdVar2.users, false);
                        tteVar2.getMessagesController().j4(acdVar2.chats, false);
                        LongSparseIntArray longSparseIntArray2 = tteVar2.c;
                        long j7 = j6;
                        longSparseIntArray2.put(j7, 0);
                        acd acdVar3 = acdVar;
                        ArrayList<Long> arrayList = acdVar3.top_icons;
                        if (arrayList != null) {
                            tteVar2.f.k(j7, arrayList);
                            tteVar2.h.put(j7, System.currentTimeMillis());
                        }
                        byte b4 = b;
                        if (b4 == 0 && acdVar3.count == 0 && acdVar3.topics.isEmpty()) {
                            xo6Var3.l(j7);
                            tteVar2.b.l(j7);
                        }
                        ArrayList<TLRPC.TL_forumTopic> arrayList2 = acdVar3.topics;
                        int i4 = acdVar2.count;
                        xo6 xo6Var4 = xo6Var2;
                        tteVar2.v(j7, arrayList2, xo6Var4, false, b4, i4);
                        tteVar2.z(j7, true);
                        tteVar2.getMessagesStorage().H1(tteVar2.getConnectionsManager().getCurrentTime(), -j7, (List) xo6Var3.f(j7), true);
                        tteVar2.getMessagesStorage().o1(acdVar3.messages, false, true, false, 0, false, 0, 0L);
                        if (!acdVar3.topics.isEmpty() && b4 == 1) {
                            TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) h50.g(1, acdVar3.topics);
                            TLRPC.Message message2 = (TLRPC.Message) xo6Var4.f(tL_forumTopic2.top_message);
                            tteVar2.y(tL_forumTopic2.top_message, message2 != null ? message2.date : 0, j7, tL_forumTopic2.id);
                        } else if (tteVar2.m(j7) == null || tteVar2.m(j7).size() < acdVar3.count) {
                            tteVar2.b(j7);
                            tteVar2.p(j7);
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
        xo6 xo6Var = this.a;
        xo6 xo6Var2 = this.b;
        long j2 = -j;
        xo6 xo6Var3 = (xo6) xo6Var2.f(j2);
        if (g(j2, tL_forumTopic.id) != null) {
            return;
        }
        if (xo6Var3 == null) {
            xo6Var3 = new xo6();
            xo6Var2.k(j2, xo6Var3);
        }
        ArrayList arrayList = (ArrayList) xo6Var.f(j2);
        if (arrayList == null) {
            arrayList = ss6.s(xo6Var, j2);
        }
        xo6Var3.k(tL_forumTopic.id, tL_forumTopic);
        arrayList.add(tL_forumTopic);
        if (z) {
            getMessagesStorage().H1(getConnectionsManager().getCurrentTime(), j, Collections.singletonList(tL_forumTopic), false);
        }
        z(j2, true);
    }

    public final void s(long j, wuc wucVar) {
        int i;
        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
        tL_forumTopic.id = wucVar.topic_id;
        int i2 = wucVar.flags;
        if ((i2 & 1) != 0) {
            tL_forumTopic.title = wucVar.title;
            i = 1;
        } else {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            tL_forumTopic.icon_emoji_id = wucVar.icon_emoji_id;
            i |= 2;
        }
        if ((i2 & 4) != 0) {
            tL_forumTopic.closed = wucVar.closed;
            i |= 8;
        }
        if ((i2 & 8) != 0) {
            tL_forumTopic.hidden = wucVar.hidden;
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
        arrayList.add(wl7.a(-j, j2));
        nm.h3(new joe((Object) this, (Object) arrayList, (byte) 2));
    }

    public final void u(long j, int i, boolean z, e eVar) {
        h4e h4eVar = new h4e();
        h4eVar.peer = getMessagesController().n1(-j);
        h4eVar.topic_id = i;
        h4eVar.pinned = z;
        ArrayList h = h(j);
        ArrayList arrayList = new ArrayList(h);
        arrayList.remove(Integer.valueOf(i));
        if (z) {
            arrayList.add(0, Integer.valueOf(i));
        }
        a(j, arrayList, true);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(h4eVar, new wu0((Object) this, (Object) eVar, j, (Object) h, (byte) 7));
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
    public final void v(long j, ArrayList arrayList, xo6 xo6Var, boolean z, int i, int i2) {
        xo6 xo6Var2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        boolean z2;
        ArrayList arrayList4;
        ?? r1;
        xo6 xo6Var3;
        String str;
        TLRPC.TL_forumTopic tL_forumTopic;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList5 = arrayList;
        xo6 xo6Var4 = xo6Var;
        LongSparseIntArray longSparseIntArray = this.d;
        xo6 xo6Var5 = this.b;
        xo6 xo6Var6 = this.a;
        String str2 = "topics_end_reached_";
        if (i == 3 && getMessagesController().F2(-j)) {
            getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
            xo6Var6.l(j);
            xo6Var5.l(j);
            longSparseIntArray.delete(j);
            b(j);
        }
        if (y21.a) {
            StringBuilder sb = new StringBuilder("processTopics=new_topics_size=");
            sb.append(arrayList5 == null ? 0 : arrayList5.size());
            sb.append(" fromCache=");
            sb.append(z);
            sb.append(" load_type=");
            sb.append(i);
            sb.append(" totalCount=");
            sb.append(i2);
            tg4.b(sb.toString());
        }
        ArrayList arrayList6 = (ArrayList) xo6Var6.f(j);
        xo6 xo6Var7 = (xo6) xo6Var5.f(j);
        if (arrayList6 == null) {
            arrayList6 = ss6.s(xo6Var6, j);
        }
        if (xo6Var7 == null) {
            xo6Var7 = new xo6();
            xo6Var5.k(j, xo6Var7);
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
                    xo6Var3 = xo6Var6;
                    str = str2;
                    arrayList9.add(Long.valueOf(tL_forumTopic2.id));
                    arrayList7 = arrayList9;
                } else {
                    xo6Var3 = xo6Var6;
                    str = str2;
                    if (!xo6Var7.d(tL_forumTopic2.id)) {
                        if (xo6Var4 != null) {
                            tL_forumTopic2.topMessage = (TLRPC.Message) xo6Var4.f(tL_forumTopic2.top_message);
                            tL_forumTopic2.topicStartMessage = (TLRPC.Message) xo6Var4.f(tL_forumTopic2.id);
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
                            tL_forumTopic2.topicStartMessage.action = new yec();
                            tL_forumTopic2.topicStartMessage.action.title = tL_forumTopic2.title;
                        }
                        arrayList6.add(tL_forumTopic2);
                        xo6Var7.k(tL_forumTopic2.id, tL_forumTopic2);
                        this.e.k(q(tL_forumTopic2.top_message, j), tL_forumTopic2);
                        i4 = i6;
                    } else if (!tL_forumTopic2.isShort && (tL_forumTopic = (TLRPC.TL_forumTopic) xo6Var7.f(tL_forumTopic2.id)) != null) {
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
                                xo6Var4 = xo6Var;
                                xo6Var6 = xo6Var3;
                                str2 = str;
                            }
                        }
                    }
                    z2 = true;
                    i6 = i4 + 1;
                    arrayList5 = arrayList;
                    xo6Var4 = xo6Var;
                    xo6Var6 = xo6Var3;
                    str2 = str;
                }
                i4 = i6;
                i6 = i4 + 1;
                arrayList5 = arrayList;
                xo6Var4 = xo6Var;
                xo6Var6 = xo6Var3;
                str2 = str;
            }
            xo6Var2 = xo6Var6;
            arrayList2 = arrayList7;
            arrayList3 = arrayList8;
        } else {
            xo6Var2 = xo6Var6;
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
            xl7 messagesStorage = getMessagesStorage();
            arrayList4 = arrayList6;
            messagesStorage.a.b(new dl7(messagesStorage, arrayList2, j, (byte) 5));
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
        if (xo6Var7.m() > arrayList4.size()) {
            tg4.d("[TopicsController]: cache desynchronization");
            HashSet hashSet = new HashSet(xo6Var7.m());
            for (int i13 = 0; i13 < xo6Var7.m(); i13++) {
                hashSet.add(Long.valueOf(xo6Var7.j(i13)));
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
                xo6Var7.l(((Long) it.next()).longValue());
            }
            z2 = true;
        }
        if (z2) {
            z(j, false);
        }
        getNotificationCenter().k(yv7.z5, Long.valueOf(j), Boolean.TRUE);
        if ((i == 0 || (i == 0 && !z)) && z && ((ArrayList) xo6Var2.f(j)).isEmpty()) {
            nm.h3(new hte(this, j, (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w(long j, ArrayList arrayList, p50 p50Var) {
        syd sydVar;
        long j2 = -j;
        boolean F2 = getMessagesController().F2(j2);
        HashSet hashSet = new HashSet();
        int i = 0;
        if (F2) {
            wzd wzdVar = new wzd();
            while (i < arrayList.size()) {
                long n = fj3.n(((TLRPC.TL_forumTopic) arrayList.get(i)).from_id);
                hashSet.add(Long.valueOf(n));
                wzdVar.ids.add(getMessagesController().n1(n));
                i++;
            }
            wzdVar.parent_peer = getMessagesController().n1(j2);
            sydVar = wzdVar;
        } else {
            syd sydVar2 = new syd();
            while (i < arrayList.size()) {
                i = ss6.g(((TLRPC.TL_forumTopic) arrayList.get(i)).id, i, 1, sydVar2.topics);
            }
            sydVar2.peer = getMessagesController().n1(j2);
            sydVar = sydVar2;
        }
        getConnectionsManager().sendRequest(sydVar, new ju0((Object) this, F2, j, (Object) hashSet, (Object) p50Var, (byte) 5));
    }

    public final void x(ArrayList arrayList, long j) {
        o1e o1eVar = new o1e();
        o1eVar.order = new ArrayList<>();
        o1eVar.peer = getMessagesController().n1(-j);
        o1eVar.order.addAll(arrayList);
        o1eVar.force = true;
        a(j, arrayList, false);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(o1eVar, null);
    }

    public final void y(int i, int i2, long j, long j2) {
        rte rteVar = new rte();
        rteVar.a = i;
        rteVar.b = i2;
        rteVar.c = j2;
        this.s.k(j, rteVar);
    }

    public final void z(long j, boolean z) {
        ArrayList arrayList = (ArrayList) this.a.f(j);
        if (arrayList != null) {
            if (this.r.get(j, 0) > 0) {
                Collections.sort(arrayList, new v5a((byte) 22));
            }
            if (z) {
                getNotificationCenter().k(yv7.z5, Long.valueOf(j), Boolean.TRUE);
            }
        }
    }
}
