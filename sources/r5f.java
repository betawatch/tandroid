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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class r5f extends jh0 {
    public static final int[] w = new int[5];
    public bm6 a;
    public bm6 b;
    public LongSparseIntArray c;
    public LongSparseIntArray d;
    public bm6 e;
    public bm6 f;
    public LongSparseLongArray h;
    public LongSparseIntArray n;
    public LongSparseIntArray r;
    public bm6 s;

    public static long q(int i, long j) {
        return j + (i << 12);
    }

    public final void A(int i, long j, boolean z) {
        fyb fybVar;
        x8e x8eVar = new x8e();
        long j2 = -j;
        x8eVar.peer = getMessagesController().n1(j2);
        x8eVar.topic_id = i;
        x8eVar.flags |= 4;
        x8eVar.closed = z;
        bm6 bm6Var = (bm6) this.b.f(j);
        if (bm6Var != null && (fybVar = (fyb) bm6Var.f(i)) != null) {
            fybVar.closed = z;
            getMessagesStorage().n2(j2, fybVar, 8);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(x8eVar, new r80((byte) 2));
    }

    public final void B(int i, long j, boolean z) {
        x8e x8eVar = new x8e();
        long j2 = -j;
        x8eVar.peer = getMessagesController().n1(j2);
        x8eVar.topic_id = i;
        x8eVar.flags = 8;
        x8eVar.hidden = !z;
        fyb g = g(j, i);
        if (g != null) {
            boolean z2 = x8eVar.hidden;
            g.hidden = z2;
            if (z2) {
                g.closed = true;
            }
            E(j2, g, 44);
            getMessagesStorage().n2(j2, g, 44);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(x8eVar, null);
    }

    public final int C(int i, long j, long j2, boolean z) {
        long j3 = -j;
        fyb g = g(j3, j2);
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
        fyb g = g(j3, j2);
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

    public final void E(long j, fyb fybVar, int i) {
        long j2 = -j;
        fyb g = g(j2, fybVar.id);
        if (g != null) {
            if ((i & 1) != 0) {
                g.title = fybVar.title;
            }
            if ((i & 2) != 0) {
                g.icon_emoji_id = fybVar.icon_emoji_id;
            }
            if ((i & 8) != 0) {
                g.closed = fybVar.closed;
            }
            if ((i & 4) != 0) {
                g.pinned = fybVar.pinned;
            }
            if ((i & 32) != 0) {
                g.hidden = fybVar.hidden;
            }
            z(j2, true);
        }
    }

    public final void F(ArrayList arrayList, long j) {
        if (j > 0) {
            return;
        }
        long j2 = -j;
        pm.h3(new i5f(this, j, arrayList, gd2.p0(getMessagesController().O0(Long.valueOf(j2))), j2, (byte) 0));
    }

    public final void a(long j, ArrayList arrayList, boolean z) {
        if (arrayList != null) {
            ArrayList m = m(j);
            byte b = 0;
            boolean z2 = true;
            if (m != null) {
                boolean z3 = false;
                for (int i = 0; i < m.size(); i++) {
                    fyb fybVar = (fyb) m.get(i);
                    if (fybVar != null) {
                        int indexOf = arrayList.indexOf(Integer.valueOf(fybVar.id));
                        boolean z4 = indexOf >= 0;
                        if (fybVar.pinned != z4 || (z4 && fybVar.pinnedOrder != indexOf)) {
                            fybVar.pinned = z4;
                            fybVar.pinnedOrder = indexOf;
                            getMessagesStorage().n2(j, fybVar, 4);
                            z3 = true;
                        }
                    }
                }
                z2 = z3;
            }
            if (z && z2) {
                pm.h3(new h5f(this, b));
            }
        }
    }

    public final void b(long j) {
        this.s.l(j);
    }

    public final void c() {
        pm.h3(new h5f(this, (byte) 1));
    }

    public final void d(int i, int i2, long j) {
        n8e n8eVar = new n8e();
        long j2 = -j;
        n8eVar.peer = getMessagesController().n1(j2);
        n8eVar.top_msg_id = i;
        if (i2 == 0) {
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new zg7(messagesStorage, j2, i, (byte) 2));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(n8eVar, new n5f(this, j, i));
    }

    public final void e(ArrayList arrayList, long j) {
        ArrayList arrayList2 = (ArrayList) this.a.f(j);
        bm6 bm6Var = (bm6) this.b.f(j);
        if (bm6Var != null && arrayList2 != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                long intValue = ((Integer) arrayList.get(i)).intValue();
                fyb fybVar = (fyb) bm6Var.f(intValue);
                bm6Var.l(intValue);
                if (fybVar != null) {
                    this.e.l(q(fybVar.top_message, j));
                    arrayList2.remove(fybVar);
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

    public final fyb g(long j, long j2) {
        bm6 bm6Var = (bm6) this.b.f(j);
        if (bm6Var == null) {
            return null;
        }
        fyb fybVar = (fyb) bm6Var.f(j2);
        if (fybVar != null || !getMessagesController().F2(-j)) {
            return fybVar;
        }
        int i = xq4.a;
        return (fyb) bm6Var.f((int) (j2 ^ (j2 >>> 32)));
    }

    public final ArrayList h(long j) {
        ArrayList m = m(j);
        ArrayList arrayList = new ArrayList();
        if (m != null) {
            for (int i = 0; i < m.size(); i++) {
                fyb fybVar = (fyb) m.get(i);
                if (fybVar != null && fybVar.pinned) {
                    arrayList.add(Integer.valueOf(fybVar.id));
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
                fyb fybVar = (fyb) arrayList.get(i);
                iArr[0] = iArr[0] + (fybVar.unread_count > 0 ? 1 : 0);
                iArr[1] = iArr[1] + (fybVar.unread_mentions_count > 0 ? 1 : 0);
                iArr[2] = iArr[2] + (fybVar.unread_reactions_count <= 0 ? 0 : 1);
                if (!getMessagesController().t2(-j, fybVar.id, null)) {
                    iArr[3] = iArr[3] + fybVar.unread_count;
                }
                iArr[4] = iArr[4] + fybVar.unread_poll_votes_count;
            }
        }
    }

    public final CharSequence j(iqb iqbVar, z77 z77Var, TextPaint textPaint) {
        return k(iqbVar, z77Var, textPaint, null);
    }

    public final CharSequence k(iqb iqbVar, z77 z77Var, TextPaint textPaint, Drawable[] drawableArr) {
        fyb g;
        ihc ihcVar = z77Var.k.reply_to;
        if (ihcVar == null) {
            return null;
        }
        int i = ihcVar.reply_to_top_id;
        if (i == 0) {
            i = ihcVar.reply_to_msg_id;
        }
        if (i == 0 || (g = g(iqbVar.id, i)) == null) {
            return null;
        }
        return xq4.j(g, textPaint, drawableArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(long j, long j2) {
        rbe rbeVar;
        fyb g = g(-j, j2);
        if (g == null || g.totalMessagesCount != 0) {
            return;
        }
        if (getMessagesController().F2(j)) {
            wbe wbeVar = new wbe();
            wbeVar.peer = getMessagesController().n1(j2);
            wbeVar.parent_peer = getMessagesController().n1(j);
            wbeVar.limit = 1;
            rbeVar = wbeVar;
        } else {
            rbe rbeVar2 = new rbe();
            rbeVar2.peer = getMessagesController().n1(j);
            rbeVar2.msg_id = (int) j2;
            rbeVar2.limit = 1;
            rbeVar = rbeVar2;
        }
        getConnectionsManager().sendRequest(rbeVar, new ws6(this, g, j, j2, (byte) 3));
    }

    public final ArrayList m(long j) {
        return (ArrayList) this.a.f(j);
    }

    public final void n(final long j, final long j2, final k50 k50Var) {
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new bf2((Object) messagesStorage, -j, (Object) new Consumer() { // from class: e5f
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void x(Object obj) {
                r5f r5fVar = r5f.this;
                r5fVar.getClass();
                pm.h3(new ky4(r5fVar, j, (ArrayList) obj, j2, k50Var));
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
        nae naeVar;
        bm6 bm6Var = this.s;
        LongSparseIntArray longSparseIntArray = this.c;
        int i2 = 0;
        if (longSparseIntArray.get(j, 0) != 0) {
            return;
        }
        if (n21.a) {
            qe4.b("load topics " + j + " fromCache=" + z + " loadType=" + i);
        }
        longSparseIntArray.put(j, 1);
        if (z) {
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new bf2((Object) messagesStorage, -j, (Object) new Consumer() { // from class: j5f
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void x(Object obj) {
                    final ArrayList arrayList = (ArrayList) obj;
                    final r5f r5fVar = r5f.this;
                    final long j2 = j;
                    final boolean z2 = z;
                    final byte b = i;
                    pm.h3(new Runnable() { // from class: l5f
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z3 = n21.a;
                            long j3 = j2;
                            ArrayList arrayList2 = arrayList;
                            if (z3) {
                                c50.q(arrayList2 == null ? 0 : arrayList2.size(), qp8.o(j3, "loaded from cache ", " topics_count="));
                            }
                            r5f r5fVar2 = r5f.this;
                            r5fVar2.c.put(j3, 0);
                            r5fVar2.v(j3, arrayList2, null, z2, b, -1);
                            r5fVar2.z(j3, true);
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
            tbe tbeVar = new tbe();
            tbeVar.parent_peer = gg7.w1(this.currentAccount).n1(j2);
            p5f p5fVar = (p5f) bm6Var.f(j);
            if (p5fVar == null) {
                p5fVar = new p5f();
            }
            long j3 = 0;
            if (i != 0 && i != 3) {
                if (i != 1) {
                    naeVar = tbeVar;
                } else {
                    tbeVar.limit = 100;
                    tbeVar.offset_date = p5fVar.b;
                    tbeVar.offset_id = p5fVar.a;
                    tbeVar.offset_peer = gg7.w1(this.currentAccount).n1(p5fVar.c);
                    naeVar = tbeVar;
                    if (n21.a) {
                        StringBuilder sb = new StringBuilder("offset_date=");
                        sb.append(p5fVar.b);
                        sb.append(" offset_id=");
                        sb.append(p5fVar.a);
                        sb.append(" offset_topic=");
                        qp8.r(p5fVar.c, sb);
                        naeVar = tbeVar;
                    }
                }
            }
            ArrayList m = m(j);
            tbeVar.limit = 20;
            tbeVar.offset_id = ConnectionsManager.DEFAULT_DATACENTER_ID;
            tbeVar.offset_date = 0;
            tbeVar.offset_peer = new p4c();
            if (m != null) {
                int min = Math.min(m.size(), 20);
                if (m.size() >= min) {
                    long j4 = 0;
                    while (i2 < min) {
                        fyb fybVar = (fyb) m.get(i2);
                        fac facVar = fybVar.topMessage;
                        if (facVar != null && facVar.id == fybVar.top_message) {
                            long j5 = (facVar.flags & 32768) != 0 ? facVar.edit_date : facVar.date;
                            if (fybVar.pinned) {
                                j3 = 1;
                            }
                            j4 = cw6.s(cw6.s(cw6.s(cw6.s(j4, j3), Math.abs(nth.n(fybVar.from_id))), fybVar.top_message), j5);
                            i2++;
                            j3 = 0;
                        }
                    }
                    j3 = j4;
                }
                tbeVar.hash = j3;
                naeVar = tbeVar;
            }
            j3 = 0;
            tbeVar.hash = j3;
            naeVar = tbeVar;
        } else {
            nae naeVar2 = new nae();
            naeVar2.peer = getMessagesController().n1(j2);
            naeVar = naeVar2;
            if (i == 0) {
                naeVar2.limit = 20;
                naeVar = naeVar2;
            } else if (i == 1) {
                naeVar2.limit = 100;
                p5f p5fVar2 = (p5f) bm6Var.f(j);
                if (p5fVar2 == null) {
                    p5fVar2 = new p5f();
                }
                naeVar2.offset_date = p5fVar2.b;
                naeVar2.offset_id = p5fVar2.a;
                naeVar2.offset_topic = (int) p5fVar2.c;
                naeVar = naeVar2;
                if (n21.a) {
                    StringBuilder sb2 = new StringBuilder("offset_date=");
                    sb2.append(p5fVar2.b);
                    sb2.append(" offset_id=");
                    sb2.append(p5fVar2.a);
                    sb2.append(" offset_topic=");
                    qp8.r(p5fVar2.c, sb2);
                    naeVar = naeVar2;
                }
            }
        }
        getConnectionsManager().sendRequest(naeVar, new RequestDelegate() { // from class: k5f
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, jxb jxbVar) {
                final bm6 bm6Var2 = new bm6();
                boolean z2 = tLObject instanceof lod;
                final r5f r5fVar = r5f.this;
                final long j6 = j;
                final byte b = i;
                int i3 = 0;
                if (z2) {
                    final lod lodVar = (lod) tLObject;
                    while (i3 < lodVar.messages.size()) {
                        bm6Var2.k(lodVar.messages.get(i3).id, lodVar.messages.get(i3));
                        i3++;
                    }
                    final byte b2 = 0;
                    pm.h3(new Runnable() { // from class: m5f
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            kod kodVar = lodVar;
                            switch (b3) {
                                case 0:
                                    lod lodVar2 = (lod) kodVar;
                                    r5f r5fVar2 = r5fVar;
                                    r5fVar2.getMessagesStorage().s1(lodVar2.users, lodVar2.chats, true, true);
                                    r5fVar2.getMessagesController().o4(lodVar2.users, false);
                                    r5fVar2.getMessagesController().h4(lodVar2.chats, false);
                                    LongSparseIntArray longSparseIntArray2 = r5fVar2.c;
                                    long j7 = j6;
                                    longSparseIntArray2.put(j7, 0);
                                    ArrayList l = xq4.l(lodVar2.dialogs);
                                    int size = lodVar2.dialogs.size();
                                    bm6 bm6Var3 = bm6Var2;
                                    byte b4 = b;
                                    r5fVar2.v(j7, l, bm6Var3, false, b4, size);
                                    r5fVar2.z(j7, true);
                                    r5fVar2.getMessagesStorage().I1(r5fVar2.getConnectionsManager().getCurrentTime(), -j7, (List) r5fVar2.a.f(j7), true);
                                    r5fVar2.getMessagesStorage().p1(lodVar2.messages, false, true, false, 0, false, 0, 0L);
                                    if (!lodVar2.dialogs.isEmpty() && b4 == 1) {
                                        btc btcVar = (btc) c50.g(1, lodVar2.dialogs);
                                        fac facVar2 = (fac) bm6Var3.f(btcVar.top_message);
                                        r5fVar2.y(btcVar.top_message, facVar2 != null ? facVar2.date : 0, j7, nth.n(btcVar.peer));
                                        break;
                                    } else if (r5fVar2.m(j7) == null || r5fVar2.m(j7).size() < lodVar2.dialogs.size()) {
                                        r5fVar2.b(j7);
                                        r5fVar2.p(j7);
                                        break;
                                    }
                                    break;
                                default:
                                    nod nodVar = (nod) kodVar;
                                    r5f r5fVar3 = r5fVar;
                                    r5fVar3.getMessagesStorage().s1(nodVar.users, nodVar.chats, true, true);
                                    r5fVar3.getMessagesController().o4(nodVar.users, false);
                                    r5fVar3.getMessagesController().h4(nodVar.chats, false);
                                    LongSparseIntArray longSparseIntArray3 = r5fVar3.c;
                                    long j8 = j6;
                                    longSparseIntArray3.put(j8, 0);
                                    ArrayList l2 = xq4.l(nodVar.dialogs);
                                    int i4 = nodVar.count;
                                    bm6 bm6Var4 = bm6Var2;
                                    byte b5 = b;
                                    r5fVar3.v(j8, l2, bm6Var4, false, b5, i4);
                                    r5fVar3.z(j8, true);
                                    r5fVar3.getMessagesStorage().I1(r5fVar3.getConnectionsManager().getCurrentTime(), -j8, (List) r5fVar3.a.f(j8), true);
                                    r5fVar3.getMessagesStorage().p1(nodVar.messages, false, true, false, 0, false, 0, 0L);
                                    if (!nodVar.dialogs.isEmpty() && b5 == 1) {
                                        btc btcVar2 = (btc) c50.g(1, nodVar.dialogs);
                                        fac facVar3 = (fac) bm6Var4.f(btcVar2.top_message);
                                        r5fVar3.y(btcVar2.top_message, facVar3 != null ? facVar3.date : 0, j8, nth.n(btcVar2.peer));
                                        break;
                                    } else if (r5fVar3.m(j8) == null || r5fVar3.m(j8).size() < nodVar.count) {
                                        r5fVar3.b(j8);
                                        r5fVar3.p(j8);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (tLObject instanceof nod) {
                    final nod nodVar = (nod) tLObject;
                    while (i3 < nodVar.messages.size()) {
                        bm6Var2.k(nodVar.messages.get(i3).id, nodVar.messages.get(i3));
                        i3++;
                    }
                    final byte b3 = 1;
                    pm.h3(new Runnable() { // from class: m5f
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            kod kodVar = nodVar;
                            switch (b32) {
                                case 0:
                                    lod lodVar2 = (lod) kodVar;
                                    r5f r5fVar2 = r5fVar;
                                    r5fVar2.getMessagesStorage().s1(lodVar2.users, lodVar2.chats, true, true);
                                    r5fVar2.getMessagesController().o4(lodVar2.users, false);
                                    r5fVar2.getMessagesController().h4(lodVar2.chats, false);
                                    LongSparseIntArray longSparseIntArray2 = r5fVar2.c;
                                    long j7 = j6;
                                    longSparseIntArray2.put(j7, 0);
                                    ArrayList l = xq4.l(lodVar2.dialogs);
                                    int size = lodVar2.dialogs.size();
                                    bm6 bm6Var3 = bm6Var2;
                                    byte b4 = b;
                                    r5fVar2.v(j7, l, bm6Var3, false, b4, size);
                                    r5fVar2.z(j7, true);
                                    r5fVar2.getMessagesStorage().I1(r5fVar2.getConnectionsManager().getCurrentTime(), -j7, (List) r5fVar2.a.f(j7), true);
                                    r5fVar2.getMessagesStorage().p1(lodVar2.messages, false, true, false, 0, false, 0, 0L);
                                    if (!lodVar2.dialogs.isEmpty() && b4 == 1) {
                                        btc btcVar = (btc) c50.g(1, lodVar2.dialogs);
                                        fac facVar2 = (fac) bm6Var3.f(btcVar.top_message);
                                        r5fVar2.y(btcVar.top_message, facVar2 != null ? facVar2.date : 0, j7, nth.n(btcVar.peer));
                                        break;
                                    } else if (r5fVar2.m(j7) == null || r5fVar2.m(j7).size() < lodVar2.dialogs.size()) {
                                        r5fVar2.b(j7);
                                        r5fVar2.p(j7);
                                        break;
                                    }
                                    break;
                                default:
                                    nod nodVar2 = (nod) kodVar;
                                    r5f r5fVar3 = r5fVar;
                                    r5fVar3.getMessagesStorage().s1(nodVar2.users, nodVar2.chats, true, true);
                                    r5fVar3.getMessagesController().o4(nodVar2.users, false);
                                    r5fVar3.getMessagesController().h4(nodVar2.chats, false);
                                    LongSparseIntArray longSparseIntArray3 = r5fVar3.c;
                                    long j8 = j6;
                                    longSparseIntArray3.put(j8, 0);
                                    ArrayList l2 = xq4.l(nodVar2.dialogs);
                                    int i4 = nodVar2.count;
                                    bm6 bm6Var4 = bm6Var2;
                                    byte b5 = b;
                                    r5fVar3.v(j8, l2, bm6Var4, false, b5, i4);
                                    r5fVar3.z(j8, true);
                                    r5fVar3.getMessagesStorage().I1(r5fVar3.getConnectionsManager().getCurrentTime(), -j8, (List) r5fVar3.a.f(j8), true);
                                    r5fVar3.getMessagesStorage().p1(nodVar2.messages, false, true, false, 0, false, 0, 0L);
                                    if (!nodVar2.dialogs.isEmpty() && b5 == 1) {
                                        btc btcVar2 = (btc) c50.g(1, nodVar2.dialogs);
                                        fac facVar3 = (fac) bm6Var4.f(btcVar2.top_message);
                                        r5fVar3.y(btcVar2.top_message, facVar3 != null ? facVar3.date : 0, j8, nth.n(btcVar2.peer));
                                        break;
                                    } else if (r5fVar3.m(j8) == null || r5fVar3.m(j8).size() < nodVar2.count) {
                                        r5fVar3.b(j8);
                                        r5fVar3.p(j8);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (tLObject instanceof mod) {
                    pm.h3(new nx9(r5fVar, j6, (mod) tLObject, (byte) 14));
                    return;
                }
                if (!(tLObject instanceof bnd)) {
                    pm.h3(new g5f(r5fVar, j6, (byte) 0));
                    return;
                }
                final bnd bndVar = (bnd) tLObject;
                while (i3 < bndVar.messages.size()) {
                    bm6Var2.k(bndVar.messages.get(i3).id, bndVar.messages.get(i3));
                    i3++;
                }
                pm.h3(new Runnable() { // from class: f5f
                    @Override // java.lang.Runnable
                    public final void run() {
                        r5f r5fVar2 = r5f.this;
                        bm6 bm6Var3 = r5fVar2.a;
                        wi7 messagesStorage2 = r5fVar2.getMessagesStorage();
                        bnd bndVar2 = bndVar;
                        messagesStorage2.s1(bndVar2.users, bndVar2.chats, true, true);
                        r5fVar2.getMessagesController().o4(bndVar2.users, false);
                        r5fVar2.getMessagesController().h4(bndVar2.chats, false);
                        LongSparseIntArray longSparseIntArray2 = r5fVar2.c;
                        long j7 = j6;
                        longSparseIntArray2.put(j7, 0);
                        bnd bndVar3 = bndVar;
                        ArrayList<Long> arrayList = bndVar3.top_icons;
                        if (arrayList != null) {
                            r5fVar2.f.k(j7, arrayList);
                            r5fVar2.h.put(j7, System.currentTimeMillis());
                        }
                        byte b4 = b;
                        if (b4 == 0 && bndVar3.count == 0 && bndVar3.topics.isEmpty()) {
                            bm6Var3.l(j7);
                            r5fVar2.b.l(j7);
                        }
                        ArrayList<fyb> arrayList2 = bndVar3.topics;
                        int i4 = bndVar2.count;
                        bm6 bm6Var4 = bm6Var2;
                        r5fVar2.v(j7, arrayList2, bm6Var4, false, b4, i4);
                        r5fVar2.z(j7, true);
                        r5fVar2.getMessagesStorage().I1(r5fVar2.getConnectionsManager().getCurrentTime(), -j7, (List) bm6Var3.f(j7), true);
                        r5fVar2.getMessagesStorage().p1(bndVar3.messages, false, true, false, 0, false, 0, 0L);
                        if (!bndVar3.topics.isEmpty() && b4 == 1) {
                            fyb fybVar2 = (fyb) c50.g(1, bndVar3.topics);
                            fac facVar2 = (fac) bm6Var4.f(fybVar2.top_message);
                            r5fVar2.y(fybVar2.top_message, facVar2 != null ? facVar2.date : 0, j7, fybVar2.id);
                        } else if (r5fVar2.m(j7) == null || r5fVar2.m(j7).size() < bndVar3.count) {
                            r5fVar2.b(j7);
                            r5fVar2.p(j7);
                        }
                    }
                });
            }
        });
    }

    public final void p(long j) {
        o(1, j, false);
    }

    public final void r(long j, gyb gybVar, boolean z) {
        bm6 bm6Var = this.a;
        bm6 bm6Var2 = this.b;
        long j2 = -j;
        bm6 bm6Var3 = (bm6) bm6Var2.f(j2);
        if (g(j2, gybVar.id) != null) {
            return;
        }
        if (bm6Var3 == null) {
            bm6Var3 = new bm6();
            bm6Var2.k(j2, bm6Var3);
        }
        ArrayList arrayList = (ArrayList) bm6Var.f(j2);
        if (arrayList == null) {
            arrayList = zo6.s(bm6Var, j2);
        }
        bm6Var3.k(gybVar.id, gybVar);
        arrayList.add(gybVar);
        if (z) {
            getMessagesStorage().I1(getConnectionsManager().getCurrentTime(), j, Collections.singletonList(gybVar), false);
        }
        z(j2, true);
    }

    public final void s(long j, x3d x3dVar) {
        int i;
        gyb gybVar = new gyb();
        gybVar.id = x3dVar.topic_id;
        int i2 = x3dVar.flags;
        if ((i2 & 1) != 0) {
            gybVar.title = x3dVar.title;
            i = 1;
        } else {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            gybVar.icon_emoji_id = x3dVar.icon_emoji_id;
            i |= 2;
        }
        if ((i2 & 4) != 0) {
            gybVar.closed = x3dVar.closed;
            i |= 8;
        }
        if ((i2 & 8) != 0) {
            gybVar.hidden = x3dVar.hidden;
            i |= 32;
        }
        if (i == 0) {
            return;
        }
        E(j, gybVar, i);
        getMessagesStorage().n2(j, gybVar, i);
    }

    public final void t(long j, long j2) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(vi7.a(-j, j2));
        pm.h3(new mwe((Object) this, (Object) arrayList, (byte) 7));
    }

    public final void u(long j, int i, boolean z, e eVar) {
        fge fgeVar = new fge();
        fgeVar.peer = getMessagesController().n1(-j);
        fgeVar.topic_id = i;
        fgeVar.pinned = z;
        ArrayList h = h(j);
        ArrayList arrayList = new ArrayList(h);
        arrayList.remove(Integer.valueOf(i));
        if (z) {
            arrayList.add(0, Integer.valueOf(i));
        }
        a(j, arrayList, true);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(fgeVar, new lu0((Object) this, (Object) eVar, j, (Object) h, (byte) 8));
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
    public final void v(long j, ArrayList arrayList, bm6 bm6Var, boolean z, int i, int i2) {
        bm6 bm6Var2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        boolean z2;
        ArrayList arrayList4;
        ?? r1;
        bm6 bm6Var3;
        String str;
        fyb fybVar;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList5 = arrayList;
        bm6 bm6Var4 = bm6Var;
        LongSparseIntArray longSparseIntArray = this.d;
        bm6 bm6Var5 = this.b;
        bm6 bm6Var6 = this.a;
        String str2 = "topics_end_reached_";
        if (i == 3 && getMessagesController().F2(-j)) {
            getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
            bm6Var6.l(j);
            bm6Var5.l(j);
            longSparseIntArray.delete(j);
            b(j);
        }
        if (n21.a) {
            StringBuilder sb = new StringBuilder("processTopics=new_topics_size=");
            sb.append(arrayList5 == null ? 0 : arrayList5.size());
            sb.append(" fromCache=");
            sb.append(z);
            sb.append(" load_type=");
            sb.append(i);
            sb.append(" totalCount=");
            sb.append(i2);
            qe4.b(sb.toString());
        }
        ArrayList arrayList6 = (ArrayList) bm6Var6.f(j);
        bm6 bm6Var7 = (bm6) bm6Var5.f(j);
        if (arrayList6 == null) {
            arrayList6 = zo6.s(bm6Var6, j);
        }
        if (bm6Var7 == null) {
            bm6Var7 = new bm6();
            bm6Var5.k(j, bm6Var7);
        }
        if (arrayList5 != null) {
            int i6 = 0;
            ArrayList arrayList7 = null;
            ArrayList arrayList8 = null;
            z2 = false;
            while (i6 < arrayList5.size()) {
                fyb fybVar2 = (fyb) arrayList5.get(i6);
                if (fybVar2 instanceof hyb) {
                    ArrayList arrayList9 = arrayList7 == null ? new ArrayList() : arrayList7;
                    bm6Var3 = bm6Var6;
                    str = str2;
                    arrayList9.add(Long.valueOf(fybVar2.id));
                    arrayList7 = arrayList9;
                } else {
                    bm6Var3 = bm6Var6;
                    str = str2;
                    if (!bm6Var7.d(fybVar2.id)) {
                        if (bm6Var4 != null) {
                            fybVar2.topMessage = (fac) bm6Var4.f(fybVar2.top_message);
                            fybVar2.topicStartMessage = (fac) bm6Var4.f(fybVar2.id);
                        }
                        if (fybVar2.topMessage == null && !fybVar2.isShort) {
                            ArrayList arrayList10 = arrayList8 == null ? new ArrayList() : arrayList8;
                            arrayList10.add(fybVar2);
                            arrayList8 = arrayList10;
                        }
                        if (fybVar2.topicStartMessage == null) {
                            thc thcVar = new thc();
                            fybVar2.topicStartMessage = thcVar;
                            thcVar.message = "";
                            thcVar.id = fybVar2.id;
                            thcVar.peer_id = getMessagesController().C1(-j);
                            fybVar2.topicStartMessage.action = new zdc();
                            fybVar2.topicStartMessage.action.title = fybVar2.title;
                        }
                        arrayList6.add(fybVar2);
                        bm6Var7.k(fybVar2.id, fybVar2);
                        this.e.k(q(fybVar2.top_message, j), fybVar2);
                        i4 = i6;
                    } else if (!fybVar2.isShort && (fybVar = (fyb) bm6Var7.f(fybVar2.id)) != null) {
                        boolean z3 = fybVar.closed;
                        boolean z4 = fybVar2.closed;
                        if (z3 != z4) {
                            fybVar.closed = z4;
                            getMessagesStorage().n2(-j, fybVar2, 8);
                            z2 = true;
                        }
                        if (!z) {
                            boolean z5 = fybVar.pinned;
                            boolean z6 = fybVar2.pinned;
                            if (z5 != z6) {
                                fybVar.pinned = z6;
                                z2 = true;
                            }
                        }
                        if (!z) {
                            if (TextUtils.equals(fybVar.title, fybVar2.title)) {
                                i3 = 0;
                            } else {
                                fybVar.title = fybVar2.title;
                                i3 = 1;
                            }
                            long j2 = fybVar.icon_emoji_id;
                            int i7 = i3;
                            i4 = i6;
                            long j3 = fybVar2.icon_emoji_id;
                            if (j2 == j3 && fybVar.icon_color == fybVar2.icon_color) {
                                i5 = i7;
                            } else {
                                fybVar.icon_emoji_id = j3;
                                fybVar.icon_color = fybVar2.icon_color;
                                i5 = i7 | 2;
                            }
                            boolean z7 = fybVar.hidden;
                            boolean z8 = fybVar2.hidden;
                            if (z7 != z8) {
                                fybVar.hidden = z8;
                                i5 |= 32;
                            }
                            if (i5 != 0) {
                                getMessagesStorage().n2(-j, fybVar2, i5);
                            } else {
                                i6 = i4 + 1;
                                arrayList5 = arrayList;
                                bm6Var4 = bm6Var;
                                bm6Var6 = bm6Var3;
                                str2 = str;
                            }
                        }
                    }
                    z2 = true;
                    i6 = i4 + 1;
                    arrayList5 = arrayList;
                    bm6Var4 = bm6Var;
                    bm6Var6 = bm6Var3;
                    str2 = str;
                }
                i4 = i6;
                i6 = i4 + 1;
                arrayList5 = arrayList;
                bm6Var4 = bm6Var;
                bm6Var6 = bm6Var3;
                str2 = str;
            }
            bm6Var2 = bm6Var6;
            arrayList2 = arrayList7;
            arrayList3 = arrayList8;
        } else {
            bm6Var2 = bm6Var6;
            arrayList2 = null;
            arrayList3 = null;
            z2 = false;
        }
        String str3 = str2;
        int i8 = 0;
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            fyb fybVar3 = (fyb) arrayList6.get(i9);
            if (fybVar3 != null && fybVar3.pinned) {
                int i10 = i8 + 1;
                if (fybVar3.pinnedOrder != i8) {
                    fybVar3.pinnedOrder = i8;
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
                    if (((fyb) arrayList6.get(i12)).id == ((Long) arrayList2.get(i11)).longValue()) {
                        arrayList6.remove(i12);
                        break;
                    }
                    i12++;
                }
            }
            wi7 messagesStorage = getMessagesStorage();
            arrayList4 = arrayList6;
            messagesStorage.a.b(new di7(messagesStorage, arrayList2, j, (byte) 5));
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
        if (bm6Var7.m() > arrayList4.size()) {
            qe4.d("[TopicsController]: cache desynchronization");
            HashSet hashSet = new HashSet(bm6Var7.m());
            for (int i13 = 0; i13 < bm6Var7.m(); i13++) {
                hashSet.add(Long.valueOf(bm6Var7.j(i13)));
            }
            int size = arrayList4.size();
            int i14 = 0;
            while (i14 < size) {
                Object obj = arrayList4.get(i14);
                i14++;
                if (((fyb) obj) != null) {
                    hashSet.remove(Long.valueOf(r6.id));
                }
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                bm6Var7.l(((Long) it.next()).longValue());
            }
            z2 = true;
        }
        if (z2) {
            z(j, false);
        }
        getNotificationCenter().k(ws7.z5, Long.valueOf(j), Boolean.TRUE);
        if ((i == 0 || (i == 0 && !z)) && z && ((ArrayList) bm6Var2.f(j)).isEmpty()) {
            pm.h3(new g5f(this, j, (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w(long j, ArrayList arrayList, k50 k50Var) {
        oae oaeVar;
        long j2 = -j;
        boolean F2 = getMessagesController().F2(j2);
        HashSet hashSet = new HashSet();
        int i = 0;
        if (F2) {
            ube ubeVar = new ube();
            while (i < arrayList.size()) {
                long n = nth.n(((fyb) arrayList.get(i)).from_id);
                hashSet.add(Long.valueOf(n));
                ubeVar.ids.add(getMessagesController().n1(n));
                i++;
            }
            ubeVar.parent_peer = getMessagesController().n1(j2);
            oaeVar = ubeVar;
        } else {
            oae oaeVar2 = new oae();
            while (i < arrayList.size()) {
                i = zo6.h(((fyb) arrayList.get(i)).id, i, 1, oaeVar2.topics);
            }
            oaeVar2.peer = getMessagesController().n1(j2);
            oaeVar = oaeVar2;
        }
        getConnectionsManager().sendRequest(oaeVar, new yt0((Object) this, F2, j, (Object) hashSet, (Object) k50Var, (byte) 5));
    }

    public final void x(ArrayList arrayList, long j) {
        mde mdeVar = new mde();
        mdeVar.order = new ArrayList<>();
        mdeVar.peer = getMessagesController().n1(-j);
        mdeVar.order.addAll(arrayList);
        mdeVar.force = true;
        a(j, arrayList, false);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(mdeVar, null);
    }

    public final void y(int i, int i2, long j, long j2) {
        p5f p5fVar = new p5f();
        p5fVar.a = i;
        p5fVar.b = i2;
        p5fVar.c = j2;
        this.s.k(j, p5fVar);
    }

    public final void z(long j, boolean z) {
        ArrayList arrayList = (ArrayList) this.a.f(j);
        if (arrayList != null) {
            if (this.r.get(j, 0) > 0) {
                Collections.sort(arrayList, new mx9((byte) 27));
            }
            if (z) {
                getNotificationCenter().k(ws7.z5, Long.valueOf(j), Boolean.TRUE);
            }
        }
    }
}
