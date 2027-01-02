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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class t5f extends ih0 {
    public static final int[] w = new int[5];
    public xj6 a;
    public xj6 b;
    public LongSparseIntArray c;
    public LongSparseIntArray d;
    public xj6 e;
    public xj6 f;
    public LongSparseLongArray h;
    public LongSparseIntArray n;
    public LongSparseIntArray r;
    public xj6 s;

    public static long q(int i, long j) {
        return j + (i << 12);
    }

    public final void A(int i, long j, boolean z) {
        xvb xvbVar;
        c9e c9eVar = new c9e();
        long j2 = -j;
        c9eVar.peer = getMessagesController().n1(j2);
        c9eVar.topic_id = i;
        c9eVar.flags |= 4;
        c9eVar.closed = z;
        xj6 xj6Var = (xj6) this.b.f(j);
        if (xj6Var != null && (xvbVar = (xvb) xj6Var.f(i)) != null) {
            xvbVar.closed = z;
            getMessagesStorage().n2(j2, xvbVar, 8);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(c9eVar, new q80((byte) 2));
    }

    public final void B(int i, long j, boolean z) {
        c9e c9eVar = new c9e();
        long j2 = -j;
        c9eVar.peer = getMessagesController().n1(j2);
        c9eVar.topic_id = i;
        c9eVar.flags = 8;
        c9eVar.hidden = !z;
        xvb g = g(j, i);
        if (g != null) {
            boolean z2 = c9eVar.hidden;
            g.hidden = z2;
            if (z2) {
                g.closed = true;
            }
            E(j2, g, 44);
            getMessagesStorage().n2(j2, g, 44);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(c9eVar, null);
    }

    public final int C(int i, long j, long j2, boolean z) {
        long j3 = -j;
        xvb g = g(j3, j2);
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
        xvb g = g(j3, j2);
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

    public final void E(long j, xvb xvbVar, int i) {
        long j2 = -j;
        xvb g = g(j2, xvbVar.id);
        if (g != null) {
            if ((i & 1) != 0) {
                g.title = xvbVar.title;
            }
            if ((i & 2) != 0) {
                g.icon_emoji_id = xvbVar.icon_emoji_id;
            }
            if ((i & 8) != 0) {
                g.closed = xvbVar.closed;
            }
            if ((i & 4) != 0) {
                g.pinned = xvbVar.pinned;
            }
            if ((i & 32) != 0) {
                g.hidden = xvbVar.hidden;
            }
            z(j2, true);
        }
    }

    public final void F(ArrayList arrayList, long j) {
        if (j > 0) {
            return;
        }
        long j2 = -j;
        pm.h3(new k5f(this, j, arrayList, lc2.p0(getMessagesController().O0(Long.valueOf(j2))), j2, (byte) 0));
    }

    public final void a(long j, ArrayList arrayList, boolean z) {
        if (arrayList != null) {
            ArrayList m = m(j);
            byte b = 0;
            boolean z2 = true;
            if (m != null) {
                boolean z3 = false;
                for (int i = 0; i < m.size(); i++) {
                    xvb xvbVar = (xvb) m.get(i);
                    if (xvbVar != null) {
                        int indexOf = arrayList.indexOf(Integer.valueOf(xvbVar.id));
                        boolean z4 = indexOf >= 0;
                        if (xvbVar.pinned != z4 || (z4 && xvbVar.pinnedOrder != indexOf)) {
                            xvbVar.pinned = z4;
                            xvbVar.pinnedOrder = indexOf;
                            getMessagesStorage().n2(j, xvbVar, 4);
                            z3 = true;
                        }
                    }
                }
                z2 = z3;
            }
            if (z && z2) {
                pm.h3(new j5f(this, b));
            }
        }
    }

    public final void b(long j) {
        this.s.l(j);
    }

    public final void c() {
        pm.h3(new j5f(this, (byte) 1));
    }

    public final void d(int i, int i2, long j) {
        s8e s8eVar = new s8e();
        long j2 = -j;
        s8eVar.peer = getMessagesController().n1(j2);
        s8eVar.top_msg_id = i;
        if (i2 == 0) {
            hg7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ke7(messagesStorage, j2, i, (byte) 2));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(s8eVar, new p5f(this, j, i));
    }

    public final void e(ArrayList arrayList, long j) {
        ArrayList arrayList2 = (ArrayList) this.a.f(j);
        xj6 xj6Var = (xj6) this.b.f(j);
        if (xj6Var != null && arrayList2 != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                long intValue = ((Integer) arrayList.get(i)).intValue();
                xvb xvbVar = (xvb) xj6Var.f(intValue);
                xj6Var.l(intValue);
                if (xvbVar != null) {
                    this.e.l(q(xvbVar.top_message, j));
                    arrayList2.remove(xvbVar);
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

    public final xvb g(long j, long j2) {
        xj6 xj6Var = (xj6) this.b.f(j);
        if (xj6Var == null) {
            return null;
        }
        xvb xvbVar = (xvb) xj6Var.f(j2);
        if (xvbVar != null || !getMessagesController().F2(-j)) {
            return xvbVar;
        }
        int i = dp4.a;
        return (xvb) xj6Var.f((int) (j2 ^ (j2 >>> 32)));
    }

    public final ArrayList h(long j) {
        ArrayList m = m(j);
        ArrayList arrayList = new ArrayList();
        if (m != null) {
            for (int i = 0; i < m.size(); i++) {
                xvb xvbVar = (xvb) m.get(i);
                if (xvbVar != null && xvbVar.pinned) {
                    arrayList.add(Integer.valueOf(xvbVar.id));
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
                xvb xvbVar = (xvb) arrayList.get(i);
                iArr[0] = iArr[0] + (xvbVar.unread_count > 0 ? 1 : 0);
                iArr[1] = iArr[1] + (xvbVar.unread_mentions_count > 0 ? 1 : 0);
                iArr[2] = iArr[2] + (xvbVar.unread_reactions_count <= 0 ? 0 : 1);
                if (!getMessagesController().t2(-j, xvbVar.id, null)) {
                    iArr[3] = iArr[3] + xvbVar.unread_count;
                }
                iArr[4] = iArr[4] + xvbVar.unread_poll_votes_count;
            }
        }
    }

    public final CharSequence j(jlb jlbVar, n57 n57Var, TextPaint textPaint) {
        return k(jlbVar, n57Var, textPaint, null);
    }

    public final CharSequence k(jlb jlbVar, n57 n57Var, TextPaint textPaint, Drawable[] drawableArr) {
        xvb g;
        agc agcVar = n57Var.k.reply_to;
        if (agcVar == null) {
            return null;
        }
        int i = agcVar.reply_to_top_id;
        if (i == 0) {
            i = agcVar.reply_to_msg_id;
        }
        if (i == 0 || (g = g(jlbVar.id, i)) == null) {
            return null;
        }
        return dp4.j(g, textPaint, drawableArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(long j, long j2) {
        wbe wbeVar;
        xvb g = g(-j, j2);
        if (g == null || g.totalMessagesCount != 0) {
            return;
        }
        if (getMessagesController().F2(j)) {
            bce bceVar = new bce();
            bceVar.peer = getMessagesController().n1(j2);
            bceVar.parent_peer = getMessagesController().n1(j);
            bceVar.limit = 1;
            wbeVar = bceVar;
        } else {
            wbe wbeVar2 = new wbe();
            wbeVar2.peer = getMessagesController().n1(j);
            wbeVar2.msg_id = (int) j2;
            wbeVar2.limit = 1;
            wbeVar = wbeVar2;
        }
        getConnectionsManager().sendRequest(wbeVar, new sq6(this, g, j, j2, (byte) 3));
    }

    public final ArrayList m(long j) {
        return (ArrayList) this.a.f(j);
    }

    public final void n(final long j, final long j2, final j50 j50Var) {
        hg7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new ge2((Object) messagesStorage, -j, (Object) new Consumer() { // from class: g5f
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void x(Object obj) {
                t5f t5fVar = t5f.this;
                t5fVar.getClass();
                pm.h3(new qw4(t5fVar, j, (ArrayList) obj, j2, j50Var));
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
        sae saeVar;
        xj6 xj6Var = this.s;
        LongSparseIntArray longSparseIntArray = this.c;
        int i2 = 0;
        if (longSparseIntArray.get(j, 0) != 0) {
            return;
        }
        if (i21.a) {
            xc4.b("load topics " + j + " fromCache=" + z + " loadType=" + i);
        }
        longSparseIntArray.put(j, 1);
        if (z) {
            hg7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ge2((Object) messagesStorage, -j, (Object) new Consumer() { // from class: l5f
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void x(Object obj) {
                    final ArrayList arrayList = (ArrayList) obj;
                    final t5f t5fVar = t5f.this;
                    final long j2 = j;
                    final boolean z2 = z;
                    final byte b = i;
                    pm.h3(new Runnable() { // from class: n5f
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z3 = i21.a;
                            long j3 = j2;
                            ArrayList arrayList2 = arrayList;
                            if (z3) {
                                b50.q(arrayList2 == null ? 0 : arrayList2.size(), qm8.o(j3, "loaded from cache ", " topics_count="));
                            }
                            t5f t5fVar2 = t5f.this;
                            t5fVar2.c.put(j3, 0);
                            t5fVar2.v(j3, arrayList2, null, z2, b, -1);
                            t5fVar2.z(j3, true);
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
            ybe ybeVar = new ybe();
            ybeVar.parent_peer = rd7.w1(this.currentAccount).n1(j2);
            r5f r5fVar = (r5f) xj6Var.f(j);
            if (r5fVar == null) {
                r5fVar = new r5f();
            }
            long j3 = 0;
            if (i != 0 && i != 3) {
                if (i != 1) {
                    saeVar = ybeVar;
                } else {
                    ybeVar.limit = 100;
                    ybeVar.offset_date = r5fVar.b;
                    ybeVar.offset_id = r5fVar.a;
                    ybeVar.offset_peer = rd7.w1(this.currentAccount).n1(r5fVar.c);
                    saeVar = ybeVar;
                    if (i21.a) {
                        StringBuilder sb = new StringBuilder("offset_date=");
                        sb.append(r5fVar.b);
                        sb.append(" offset_id=");
                        sb.append(r5fVar.a);
                        sb.append(" offset_topic=");
                        qm8.r(r5fVar.c, sb);
                        saeVar = ybeVar;
                    }
                }
            }
            ArrayList m = m(j);
            ybeVar.limit = 20;
            ybeVar.offset_id = ConnectionsManager.DEFAULT_DATACENTER_ID;
            ybeVar.offset_date = 0;
            ybeVar.offset_peer = new z2c();
            if (m != null) {
                int min = Math.min(m.size(), 20);
                if (m.size() >= min) {
                    long j4 = 0;
                    while (i2 < min) {
                        xvb xvbVar = (xvb) m.get(i2);
                        a9c a9cVar = xvbVar.topMessage;
                        if (a9cVar != null && a9cVar.id == xvbVar.top_message) {
                            long j5 = (a9cVar.flags & 32768) != 0 ? a9cVar.edit_date : a9cVar.date;
                            if (xvbVar.pinned) {
                                j3 = 1;
                            }
                            j4 = ut6.s(ut6.s(ut6.s(ut6.s(j4, j3), Math.abs(pth.n(xvbVar.from_id))), xvbVar.top_message), j5);
                            i2++;
                            j3 = 0;
                        }
                    }
                    j3 = j4;
                }
                ybeVar.hash = j3;
                saeVar = ybeVar;
            }
            j3 = 0;
            ybeVar.hash = j3;
            saeVar = ybeVar;
        } else {
            sae saeVar2 = new sae();
            saeVar2.peer = getMessagesController().n1(j2);
            saeVar = saeVar2;
            if (i == 0) {
                saeVar2.limit = 20;
                saeVar = saeVar2;
            } else if (i == 1) {
                saeVar2.limit = 100;
                r5f r5fVar2 = (r5f) xj6Var.f(j);
                if (r5fVar2 == null) {
                    r5fVar2 = new r5f();
                }
                saeVar2.offset_date = r5fVar2.b;
                saeVar2.offset_id = r5fVar2.a;
                saeVar2.offset_topic = (int) r5fVar2.c;
                saeVar = saeVar2;
                if (i21.a) {
                    StringBuilder sb2 = new StringBuilder("offset_date=");
                    sb2.append(r5fVar2.b);
                    sb2.append(" offset_id=");
                    sb2.append(r5fVar2.a);
                    sb2.append(" offset_topic=");
                    qm8.r(r5fVar2.c, sb2);
                    saeVar = saeVar2;
                }
            }
        }
        getConnectionsManager().sendRequest(saeVar, new RequestDelegate() { // from class: m5f
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                final xj6 xj6Var2 = new xj6();
                boolean z2 = tLObject instanceof qod;
                final t5f t5fVar = t5f.this;
                final long j6 = j;
                final byte b = i;
                int i3 = 0;
                if (z2) {
                    final qod qodVar = (qod) tLObject;
                    while (i3 < qodVar.messages.size()) {
                        xj6Var2.k(qodVar.messages.get(i3).id, qodVar.messages.get(i3));
                        i3++;
                    }
                    final byte b2 = 0;
                    pm.h3(new Runnable() { // from class: o5f
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            pod podVar = qodVar;
                            switch (b3) {
                                case 0:
                                    qod qodVar2 = (qod) podVar;
                                    t5f t5fVar2 = t5fVar;
                                    t5fVar2.getMessagesStorage().s1(qodVar2.users, qodVar2.chats, true, true);
                                    t5fVar2.getMessagesController().o4(qodVar2.users, false);
                                    t5fVar2.getMessagesController().h4(qodVar2.chats, false);
                                    LongSparseIntArray longSparseIntArray2 = t5fVar2.c;
                                    long j7 = j6;
                                    longSparseIntArray2.put(j7, 0);
                                    ArrayList l = dp4.l(qodVar2.dialogs);
                                    int size = qodVar2.dialogs.size();
                                    xj6 xj6Var3 = xj6Var2;
                                    byte b4 = b;
                                    t5fVar2.v(j7, l, xj6Var3, false, b4, size);
                                    t5fVar2.z(j7, true);
                                    t5fVar2.getMessagesStorage().I1(t5fVar2.getConnectionsManager().getCurrentTime(), -j7, (List) t5fVar2.a.f(j7), true);
                                    t5fVar2.getMessagesStorage().p1(qodVar2.messages, false, true, false, 0, false, 0, 0L);
                                    if (!qodVar2.dialogs.isEmpty() && b4 == 1) {
                                        ysc yscVar = (ysc) b50.g(1, qodVar2.dialogs);
                                        a9c a9cVar2 = (a9c) xj6Var3.f(yscVar.top_message);
                                        t5fVar2.y(yscVar.top_message, a9cVar2 != null ? a9cVar2.date : 0, j7, pth.n(yscVar.peer));
                                        break;
                                    } else if (t5fVar2.m(j7) == null || t5fVar2.m(j7).size() < qodVar2.dialogs.size()) {
                                        t5fVar2.b(j7);
                                        t5fVar2.p(j7);
                                        break;
                                    }
                                    break;
                                default:
                                    sod sodVar = (sod) podVar;
                                    t5f t5fVar3 = t5fVar;
                                    t5fVar3.getMessagesStorage().s1(sodVar.users, sodVar.chats, true, true);
                                    t5fVar3.getMessagesController().o4(sodVar.users, false);
                                    t5fVar3.getMessagesController().h4(sodVar.chats, false);
                                    LongSparseIntArray longSparseIntArray3 = t5fVar3.c;
                                    long j8 = j6;
                                    longSparseIntArray3.put(j8, 0);
                                    ArrayList l2 = dp4.l(sodVar.dialogs);
                                    int i4 = sodVar.count;
                                    xj6 xj6Var4 = xj6Var2;
                                    byte b5 = b;
                                    t5fVar3.v(j8, l2, xj6Var4, false, b5, i4);
                                    t5fVar3.z(j8, true);
                                    t5fVar3.getMessagesStorage().I1(t5fVar3.getConnectionsManager().getCurrentTime(), -j8, (List) t5fVar3.a.f(j8), true);
                                    t5fVar3.getMessagesStorage().p1(sodVar.messages, false, true, false, 0, false, 0, 0L);
                                    if (!sodVar.dialogs.isEmpty() && b5 == 1) {
                                        ysc yscVar2 = (ysc) b50.g(1, sodVar.dialogs);
                                        a9c a9cVar3 = (a9c) xj6Var4.f(yscVar2.top_message);
                                        t5fVar3.y(yscVar2.top_message, a9cVar3 != null ? a9cVar3.date : 0, j8, pth.n(yscVar2.peer));
                                        break;
                                    } else if (t5fVar3.m(j8) == null || t5fVar3.m(j8).size() < sodVar.count) {
                                        t5fVar3.b(j8);
                                        t5fVar3.p(j8);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (tLObject instanceof sod) {
                    final sod sodVar = (sod) tLObject;
                    while (i3 < sodVar.messages.size()) {
                        xj6Var2.k(sodVar.messages.get(i3).id, sodVar.messages.get(i3));
                        i3++;
                    }
                    final byte b3 = 1;
                    pm.h3(new Runnable() { // from class: o5f
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            pod podVar = sodVar;
                            switch (b32) {
                                case 0:
                                    qod qodVar2 = (qod) podVar;
                                    t5f t5fVar2 = t5fVar;
                                    t5fVar2.getMessagesStorage().s1(qodVar2.users, qodVar2.chats, true, true);
                                    t5fVar2.getMessagesController().o4(qodVar2.users, false);
                                    t5fVar2.getMessagesController().h4(qodVar2.chats, false);
                                    LongSparseIntArray longSparseIntArray2 = t5fVar2.c;
                                    long j7 = j6;
                                    longSparseIntArray2.put(j7, 0);
                                    ArrayList l = dp4.l(qodVar2.dialogs);
                                    int size = qodVar2.dialogs.size();
                                    xj6 xj6Var3 = xj6Var2;
                                    byte b4 = b;
                                    t5fVar2.v(j7, l, xj6Var3, false, b4, size);
                                    t5fVar2.z(j7, true);
                                    t5fVar2.getMessagesStorage().I1(t5fVar2.getConnectionsManager().getCurrentTime(), -j7, (List) t5fVar2.a.f(j7), true);
                                    t5fVar2.getMessagesStorage().p1(qodVar2.messages, false, true, false, 0, false, 0, 0L);
                                    if (!qodVar2.dialogs.isEmpty() && b4 == 1) {
                                        ysc yscVar = (ysc) b50.g(1, qodVar2.dialogs);
                                        a9c a9cVar2 = (a9c) xj6Var3.f(yscVar.top_message);
                                        t5fVar2.y(yscVar.top_message, a9cVar2 != null ? a9cVar2.date : 0, j7, pth.n(yscVar.peer));
                                        break;
                                    } else if (t5fVar2.m(j7) == null || t5fVar2.m(j7).size() < qodVar2.dialogs.size()) {
                                        t5fVar2.b(j7);
                                        t5fVar2.p(j7);
                                        break;
                                    }
                                    break;
                                default:
                                    sod sodVar2 = (sod) podVar;
                                    t5f t5fVar3 = t5fVar;
                                    t5fVar3.getMessagesStorage().s1(sodVar2.users, sodVar2.chats, true, true);
                                    t5fVar3.getMessagesController().o4(sodVar2.users, false);
                                    t5fVar3.getMessagesController().h4(sodVar2.chats, false);
                                    LongSparseIntArray longSparseIntArray3 = t5fVar3.c;
                                    long j8 = j6;
                                    longSparseIntArray3.put(j8, 0);
                                    ArrayList l2 = dp4.l(sodVar2.dialogs);
                                    int i4 = sodVar2.count;
                                    xj6 xj6Var4 = xj6Var2;
                                    byte b5 = b;
                                    t5fVar3.v(j8, l2, xj6Var4, false, b5, i4);
                                    t5fVar3.z(j8, true);
                                    t5fVar3.getMessagesStorage().I1(t5fVar3.getConnectionsManager().getCurrentTime(), -j8, (List) t5fVar3.a.f(j8), true);
                                    t5fVar3.getMessagesStorage().p1(sodVar2.messages, false, true, false, 0, false, 0, 0L);
                                    if (!sodVar2.dialogs.isEmpty() && b5 == 1) {
                                        ysc yscVar2 = (ysc) b50.g(1, sodVar2.dialogs);
                                        a9c a9cVar3 = (a9c) xj6Var4.f(yscVar2.top_message);
                                        t5fVar3.y(yscVar2.top_message, a9cVar3 != null ? a9cVar3.date : 0, j8, pth.n(yscVar2.peer));
                                        break;
                                    } else if (t5fVar3.m(j8) == null || t5fVar3.m(j8).size() < sodVar2.count) {
                                        t5fVar3.b(j8);
                                        t5fVar3.p(j8);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (tLObject instanceof rod) {
                    pm.h3(new ft9(t5fVar, j6, (rod) tLObject, (byte) 14));
                    return;
                }
                if (!(tLObject instanceof gnd)) {
                    pm.h3(new i5f(t5fVar, j6, (byte) 0));
                    return;
                }
                final gnd gndVar = (gnd) tLObject;
                while (i3 < gndVar.messages.size()) {
                    xj6Var2.k(gndVar.messages.get(i3).id, gndVar.messages.get(i3));
                    i3++;
                }
                pm.h3(new Runnable() { // from class: h5f
                    @Override // java.lang.Runnable
                    public final void run() {
                        t5f t5fVar2 = t5f.this;
                        xj6 xj6Var3 = t5fVar2.a;
                        hg7 messagesStorage2 = t5fVar2.getMessagesStorage();
                        gnd gndVar2 = gndVar;
                        messagesStorage2.s1(gndVar2.users, gndVar2.chats, true, true);
                        t5fVar2.getMessagesController().o4(gndVar2.users, false);
                        t5fVar2.getMessagesController().h4(gndVar2.chats, false);
                        LongSparseIntArray longSparseIntArray2 = t5fVar2.c;
                        long j7 = j6;
                        longSparseIntArray2.put(j7, 0);
                        gnd gndVar3 = gndVar;
                        ArrayList<Long> arrayList = gndVar3.top_icons;
                        if (arrayList != null) {
                            t5fVar2.f.k(j7, arrayList);
                            t5fVar2.h.put(j7, System.currentTimeMillis());
                        }
                        byte b4 = b;
                        if (b4 == 0 && gndVar3.count == 0 && gndVar3.topics.isEmpty()) {
                            xj6Var3.l(j7);
                            t5fVar2.b.l(j7);
                        }
                        ArrayList<xvb> arrayList2 = gndVar3.topics;
                        int i4 = gndVar2.count;
                        xj6 xj6Var4 = xj6Var2;
                        t5fVar2.v(j7, arrayList2, xj6Var4, false, b4, i4);
                        t5fVar2.z(j7, true);
                        t5fVar2.getMessagesStorage().I1(t5fVar2.getConnectionsManager().getCurrentTime(), -j7, (List) xj6Var3.f(j7), true);
                        t5fVar2.getMessagesStorage().p1(gndVar3.messages, false, true, false, 0, false, 0, 0L);
                        if (!gndVar3.topics.isEmpty() && b4 == 1) {
                            xvb xvbVar2 = (xvb) b50.g(1, gndVar3.topics);
                            a9c a9cVar2 = (a9c) xj6Var4.f(xvbVar2.top_message);
                            t5fVar2.y(xvbVar2.top_message, a9cVar2 != null ? a9cVar2.date : 0, j7, xvbVar2.id);
                        } else if (t5fVar2.m(j7) == null || t5fVar2.m(j7).size() < gndVar3.count) {
                            t5fVar2.b(j7);
                            t5fVar2.p(j7);
                        }
                    }
                });
            }
        });
    }

    public final void p(long j) {
        o(1, j, false);
    }

    public final void r(long j, yvb yvbVar, boolean z) {
        xj6 xj6Var = this.a;
        xj6 xj6Var2 = this.b;
        long j2 = -j;
        xj6 xj6Var3 = (xj6) xj6Var2.f(j2);
        if (g(j2, yvbVar.id) != null) {
            return;
        }
        if (xj6Var3 == null) {
            xj6Var3 = new xj6();
            xj6Var2.k(j2, xj6Var3);
        }
        ArrayList arrayList = (ArrayList) xj6Var.f(j2);
        if (arrayList == null) {
            arrayList = tm6.t(xj6Var, j2);
        }
        xj6Var3.k(yvbVar.id, yvbVar);
        arrayList.add(yvbVar);
        if (z) {
            getMessagesStorage().I1(getConnectionsManager().getCurrentTime(), j, Collections.singletonList(yvbVar), false);
        }
        z(j2, true);
    }

    public final void s(long j, b4d b4dVar) {
        int i;
        yvb yvbVar = new yvb();
        yvbVar.id = b4dVar.topic_id;
        int i2 = b4dVar.flags;
        if ((i2 & 1) != 0) {
            yvbVar.title = b4dVar.title;
            i = 1;
        } else {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            yvbVar.icon_emoji_id = b4dVar.icon_emoji_id;
            i |= 2;
        }
        if ((i2 & 4) != 0) {
            yvbVar.closed = b4dVar.closed;
            i |= 8;
        }
        if ((i2 & 8) != 0) {
            yvbVar.hidden = b4dVar.hidden;
            i |= 32;
        }
        if (i == 0) {
            return;
        }
        E(j, yvbVar, i);
        getMessagesStorage().n2(j, yvbVar, i);
    }

    public final void t(long j, long j2) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(gg7.a(-j, j2));
        pm.h3(new qwe((Object) this, (Object) arrayList, (byte) 7));
    }

    public final void u(long j, int i, boolean z, e eVar) {
        nge ngeVar = new nge();
        ngeVar.peer = getMessagesController().n1(-j);
        ngeVar.topic_id = i;
        ngeVar.pinned = z;
        ArrayList h = h(j);
        ArrayList arrayList = new ArrayList(h);
        arrayList.remove(Integer.valueOf(i));
        if (z) {
            arrayList.add(0, Integer.valueOf(i));
        }
        a(j, arrayList, true);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(ngeVar, new iu0((Object) this, (Object) eVar, j, (Object) h, (byte) 8));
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
    public final void v(long j, ArrayList arrayList, xj6 xj6Var, boolean z, int i, int i2) {
        xj6 xj6Var2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        boolean z2;
        ArrayList arrayList4;
        ?? r1;
        xj6 xj6Var3;
        String str;
        xvb xvbVar;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList5 = arrayList;
        xj6 xj6Var4 = xj6Var;
        LongSparseIntArray longSparseIntArray = this.d;
        xj6 xj6Var5 = this.b;
        xj6 xj6Var6 = this.a;
        String str2 = "topics_end_reached_";
        if (i == 3 && getMessagesController().F2(-j)) {
            getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
            xj6Var6.l(j);
            xj6Var5.l(j);
            longSparseIntArray.delete(j);
            b(j);
        }
        if (i21.a) {
            StringBuilder sb = new StringBuilder("processTopics=new_topics_size=");
            sb.append(arrayList5 == null ? 0 : arrayList5.size());
            sb.append(" fromCache=");
            sb.append(z);
            sb.append(" load_type=");
            sb.append(i);
            sb.append(" totalCount=");
            sb.append(i2);
            xc4.b(sb.toString());
        }
        ArrayList arrayList6 = (ArrayList) xj6Var6.f(j);
        xj6 xj6Var7 = (xj6) xj6Var5.f(j);
        if (arrayList6 == null) {
            arrayList6 = tm6.t(xj6Var6, j);
        }
        if (xj6Var7 == null) {
            xj6Var7 = new xj6();
            xj6Var5.k(j, xj6Var7);
        }
        if (arrayList5 != null) {
            int i6 = 0;
            ArrayList arrayList7 = null;
            ArrayList arrayList8 = null;
            z2 = false;
            while (i6 < arrayList5.size()) {
                xvb xvbVar2 = (xvb) arrayList5.get(i6);
                if (xvbVar2 instanceof zvb) {
                    ArrayList arrayList9 = arrayList7 == null ? new ArrayList() : arrayList7;
                    xj6Var3 = xj6Var6;
                    str = str2;
                    arrayList9.add(Long.valueOf(xvbVar2.id));
                    arrayList7 = arrayList9;
                } else {
                    xj6Var3 = xj6Var6;
                    str = str2;
                    if (!xj6Var7.d(xvbVar2.id)) {
                        if (xj6Var4 != null) {
                            xvbVar2.topMessage = (a9c) xj6Var4.f(xvbVar2.top_message);
                            xvbVar2.topicStartMessage = (a9c) xj6Var4.f(xvbVar2.id);
                        }
                        if (xvbVar2.topMessage == null && !xvbVar2.isShort) {
                            ArrayList arrayList10 = arrayList8 == null ? new ArrayList() : arrayList8;
                            arrayList10.add(xvbVar2);
                            arrayList8 = arrayList10;
                        }
                        if (xvbVar2.topicStartMessage == null) {
                            lgc lgcVar = new lgc();
                            xvbVar2.topicStartMessage = lgcVar;
                            lgcVar.message = "";
                            lgcVar.id = xvbVar2.id;
                            lgcVar.peer_id = getMessagesController().C1(-j);
                            xvbVar2.topicStartMessage.action = new qcc();
                            xvbVar2.topicStartMessage.action.title = xvbVar2.title;
                        }
                        arrayList6.add(xvbVar2);
                        xj6Var7.k(xvbVar2.id, xvbVar2);
                        this.e.k(q(xvbVar2.top_message, j), xvbVar2);
                        i4 = i6;
                    } else if (!xvbVar2.isShort && (xvbVar = (xvb) xj6Var7.f(xvbVar2.id)) != null) {
                        boolean z3 = xvbVar.closed;
                        boolean z4 = xvbVar2.closed;
                        if (z3 != z4) {
                            xvbVar.closed = z4;
                            getMessagesStorage().n2(-j, xvbVar2, 8);
                            z2 = true;
                        }
                        if (!z) {
                            boolean z5 = xvbVar.pinned;
                            boolean z6 = xvbVar2.pinned;
                            if (z5 != z6) {
                                xvbVar.pinned = z6;
                                z2 = true;
                            }
                        }
                        if (!z) {
                            if (TextUtils.equals(xvbVar.title, xvbVar2.title)) {
                                i3 = 0;
                            } else {
                                xvbVar.title = xvbVar2.title;
                                i3 = 1;
                            }
                            long j2 = xvbVar.icon_emoji_id;
                            int i7 = i3;
                            i4 = i6;
                            long j3 = xvbVar2.icon_emoji_id;
                            if (j2 == j3 && xvbVar.icon_color == xvbVar2.icon_color) {
                                i5 = i7;
                            } else {
                                xvbVar.icon_emoji_id = j3;
                                xvbVar.icon_color = xvbVar2.icon_color;
                                i5 = i7 | 2;
                            }
                            boolean z7 = xvbVar.hidden;
                            boolean z8 = xvbVar2.hidden;
                            if (z7 != z8) {
                                xvbVar.hidden = z8;
                                i5 |= 32;
                            }
                            if (i5 != 0) {
                                getMessagesStorage().n2(-j, xvbVar2, i5);
                            } else {
                                i6 = i4 + 1;
                                arrayList5 = arrayList;
                                xj6Var4 = xj6Var;
                                xj6Var6 = xj6Var3;
                                str2 = str;
                            }
                        }
                    }
                    z2 = true;
                    i6 = i4 + 1;
                    arrayList5 = arrayList;
                    xj6Var4 = xj6Var;
                    xj6Var6 = xj6Var3;
                    str2 = str;
                }
                i4 = i6;
                i6 = i4 + 1;
                arrayList5 = arrayList;
                xj6Var4 = xj6Var;
                xj6Var6 = xj6Var3;
                str2 = str;
            }
            xj6Var2 = xj6Var6;
            arrayList2 = arrayList7;
            arrayList3 = arrayList8;
        } else {
            xj6Var2 = xj6Var6;
            arrayList2 = null;
            arrayList3 = null;
            z2 = false;
        }
        String str3 = str2;
        int i8 = 0;
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            xvb xvbVar3 = (xvb) arrayList6.get(i9);
            if (xvbVar3 != null && xvbVar3.pinned) {
                int i10 = i8 + 1;
                if (xvbVar3.pinnedOrder != i8) {
                    xvbVar3.pinnedOrder = i8;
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
                    if (((xvb) arrayList6.get(i12)).id == ((Long) arrayList2.get(i11)).longValue()) {
                        arrayList6.remove(i12);
                        break;
                    }
                    i12++;
                }
            }
            hg7 messagesStorage = getMessagesStorage();
            arrayList4 = arrayList6;
            messagesStorage.a.b(new of7(messagesStorage, arrayList2, j, (byte) 5));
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
        if (xj6Var7.m() > arrayList4.size()) {
            xc4.d("[TopicsController]: cache desynchronization");
            HashSet hashSet = new HashSet(xj6Var7.m());
            for (int i13 = 0; i13 < xj6Var7.m(); i13++) {
                hashSet.add(Long.valueOf(xj6Var7.j(i13)));
            }
            int size = arrayList4.size();
            int i14 = 0;
            while (i14 < size) {
                Object obj = arrayList4.get(i14);
                i14++;
                if (((xvb) obj) != null) {
                    hashSet.remove(Long.valueOf(r6.id));
                }
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                xj6Var7.l(((Long) it.next()).longValue());
            }
            z2 = true;
        }
        if (z2) {
            z(j, false);
        }
        getNotificationCenter().k(jq7.z5, Long.valueOf(j), Boolean.TRUE);
        if ((i == 0 || (i == 0 && !z)) && z && ((ArrayList) xj6Var2.f(j)).isEmpty()) {
            pm.h3(new i5f(this, j, (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w(long j, ArrayList arrayList, j50 j50Var) {
        tae taeVar;
        long j2 = -j;
        boolean F2 = getMessagesController().F2(j2);
        HashSet hashSet = new HashSet();
        int i = 0;
        if (F2) {
            zbe zbeVar = new zbe();
            while (i < arrayList.size()) {
                long n = pth.n(((xvb) arrayList.get(i)).from_id);
                hashSet.add(Long.valueOf(n));
                zbeVar.ids.add(getMessagesController().n1(n));
                i++;
            }
            zbeVar.parent_peer = getMessagesController().n1(j2);
            taeVar = zbeVar;
        } else {
            tae taeVar2 = new tae();
            while (i < arrayList.size()) {
                i = tm6.i(((xvb) arrayList.get(i)).id, i, 1, taeVar2.topics);
            }
            taeVar2.peer = getMessagesController().n1(j2);
            taeVar = taeVar2;
        }
        getConnectionsManager().sendRequest(taeVar, new vt0((Object) this, F2, j, (Object) hashSet, (Object) j50Var, (byte) 5));
    }

    public final void x(ArrayList arrayList, long j) {
        sde sdeVar = new sde();
        sdeVar.order = new ArrayList<>();
        sdeVar.peer = getMessagesController().n1(-j);
        sdeVar.order.addAll(arrayList);
        sdeVar.force = true;
        a(j, arrayList, false);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(sdeVar, null);
    }

    public final void y(int i, int i2, long j, long j2) {
        r5f r5fVar = new r5f();
        r5fVar.a = i;
        r5fVar.b = i2;
        r5fVar.c = j2;
        this.s.k(j, r5fVar);
    }

    public final void z(long j, boolean z) {
        ArrayList arrayList = (ArrayList) this.a.f(j);
        if (arrayList != null) {
            if (this.r.get(j, 0) > 0) {
                Collections.sort(arrayList, new et9((byte) 27));
            }
            if (z) {
                getNotificationCenter().k(jq7.z5, Long.valueOf(j), Boolean.TRUE);
            }
        }
    }
}
