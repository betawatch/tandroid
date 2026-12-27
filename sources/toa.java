// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.a;
import org.telegram.messenger.support.SparseLongArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class toa implements Runnable {
    public final /* synthetic */ wpa a;
    public final /* synthetic */ e5d b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ fv6 h;
    public final /* synthetic */ ArrayList n;
    public final /* synthetic */ ArrayList r;
    public final /* synthetic */ vh7 s;
    public final /* synthetic */ TLRPC.Peer w;

    public /* synthetic */ toa(int i, long j, fv6 fv6Var, vh7 vh7Var, wpa wpaVar, e5d e5dVar, ArrayList arrayList, ArrayList arrayList2, TLRPC.Peer peer, boolean z, boolean z2) {
        this.a = wpaVar;
        this.b = e5dVar;
        this.c = j;
        this.d = i;
        this.e = z;
        this.f = z2;
        this.h = fv6Var;
        this.n = arrayList;
        this.r = arrayList2;
        this.s = vh7Var;
        this.w = peer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final wpa wpaVar = this.a;
        ConnectionsManager connectionsManager = wpaVar.getConnectionsManager();
        final int i = this.d;
        final long j = this.c;
        final fv6 fv6Var = this.h;
        final vh7 vh7Var = this.s;
        final e5d e5dVar = this.b;
        final ArrayList arrayList = this.n;
        final ArrayList arrayList2 = this.r;
        final TLRPC.Peer peer = this.w;
        final boolean z = this.e;
        final boolean z2 = this.f;
        connectionsManager.sendRequest(e5dVar, new RequestDelegate() { // from class: hpa
            /* JADX WARN: Removed duplicated region for block: B:39:0x0131  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x013e  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x0150  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x0163  */
            /* JADX WARN: Type inference failed for: r5v0 */
            /* JADX WARN: Type inference failed for: r5v1, types: [boolean, byte] */
            /* JADX WARN: Type inference failed for: r5v37 */
            @Override // org.telegram.tgnet.RequestDelegate
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                int i2;
                ?? r5;
                ArrayList arrayList3;
                ArrayList arrayList4;
                int i3;
                String str;
                String str2;
                boolean z3;
                TLRPC.Updates updates;
                TLRPC.Message message;
                ArrayList arrayList5;
                int i4;
                TLRPC.Message message2;
                int i5;
                long j2;
                SparseLongArray sparseLongArray;
                final int i6;
                ArrayList arrayList6;
                final long j3;
                TLRPC.Updates updates2;
                ArrayList arrayList7;
                final TLRPC.Message message3;
                int indexOf;
                final wpa wpaVar2 = wpaVar;
                int i7 = i;
                ArrayList arrayList8 = arrayList;
                ArrayList arrayList9 = arrayList2;
                e5d e5dVar2 = e5dVar;
                if (tL_error == null) {
                    SparseLongArray sparseLongArray2 = new SparseLongArray();
                    TLRPC.Updates updates3 = (TLRPC.Updates) tLObject;
                    int i8 = 0;
                    while (i8 < updates3.updates.size()) {
                        x9c x9cVar = updates3.updates.get(i8);
                        if (x9cVar instanceof scc) {
                            scc sccVar = (scc) x9cVar;
                            sparseLongArray2.put(sccVar.id, sccVar.random_id);
                            updates3.updates.remove(i8);
                            i8--;
                        }
                        i8++;
                    }
                    wpaVar2.getNotificationCenter().m(e38.q3, sparseLongArray2);
                    ConcurrentHashMap concurrentHashMap = wpaVar2.getMessagesController().V;
                    long j4 = j;
                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(j4));
                    if (num == null) {
                        num = Integer.valueOf(wpaVar2.getMessagesStorage().V(j4, true));
                        wpaVar2.getMessagesController().V.put(Long.valueOf(j4), num);
                    }
                    Integer num2 = num;
                    ArrayList arrayList10 = new ArrayList();
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < updates3.updates.size()) {
                        x9c x9cVar2 = updates3.updates.get(i9);
                        boolean z4 = x9cVar2 instanceof edc;
                        long j5 = j4;
                        if (z4 || (x9cVar2 instanceof bdc) || (x9cVar2 instanceof gdc) || (x9cVar2 instanceof bec)) {
                            int i11 = i7 != 0 ? 1 : 0;
                            updates3.updates.remove(i9);
                            int i12 = i9 - 1;
                            if (z4) {
                                edc edcVar = (edc) x9cVar2;
                                message = edcVar.message;
                                updates = updates3;
                                wpaVar2.getMessagesController().d4(edcVar.pts, -1, edcVar.pts_count);
                            } else {
                                updates = updates3;
                                if (x9cVar2 instanceof gdc) {
                                    arrayList5 = arrayList10;
                                    i4 = i11;
                                    message2 = ((gdc) x9cVar2).message;
                                    i5 = 1;
                                    if (z && message2.date != 2147483646) {
                                        i5 = 0;
                                    }
                                    nz5.S(message2);
                                    if (i5 == 0) {
                                        message2.unread = num2.intValue() < message2.id;
                                    }
                                    if (z2) {
                                        message2.out = true;
                                        message2.unread = false;
                                        message2.media_unread = false;
                                    }
                                    j2 = sparseLongArray2.get(message2.id);
                                    if (j2 != 0 || (message3 = (TLRPC.Message) fv6Var.f(j2)) == null || (indexOf = arrayList8.indexOf(message3)) == -1) {
                                        sparseLongArray = sparseLongArray2;
                                        i6 = i7;
                                        arrayList6 = arrayList9;
                                        j3 = j5;
                                        updates2 = updates;
                                        arrayList7 = arrayList8;
                                        i10 = i10;
                                        i9 = i12;
                                    } else {
                                        vh7 vh7Var2 = (vh7) arrayList9.get(indexOf);
                                        arrayList8.remove(indexOf);
                                        arrayList9.remove(indexOf);
                                        final int i13 = message3.id;
                                        final ArrayList arrayList11 = new ArrayList();
                                        arrayList11.add(message2);
                                        TLRPC.Message message4 = vh7Var2.k;
                                        sparseLongArray = sparseLongArray2;
                                        message4.post_author = message2.post_author;
                                        if ((message2.flags & 33554432) != 0) {
                                            message4.ttl_period = message2.ttl_period;
                                            message4.flags |= 33554432;
                                        }
                                        wpa wpaVar3 = wpaVar2;
                                        arrayList6 = arrayList9;
                                        updates2 = updates;
                                        int i14 = i7;
                                        arrayList7 = arrayList8;
                                        int i15 = i4;
                                        j3 = j5;
                                        wpaVar3.y0(vh7Var2, message2, message2.id, Collections.singletonList(null), true, -1, message2.params);
                                        final int s1 = vh7Var2.s1();
                                        message3.id = message2.id;
                                        int i16 = i10 + 1;
                                        if (i15 != i5) {
                                            wpaVar2 = wpaVar3;
                                            an.h3(new una(wpaVar2, arrayList11, i5, i13, message3, i15, message2, vh7Var, i14, (byte) 0));
                                            i6 = i14;
                                        } else {
                                            wpaVar2 = wpaVar3;
                                            jv3 jv3Var = wpaVar2.getMessagesStorage().a;
                                            final TLRPC.Peer peer2 = peer;
                                            final TLRPC.Message message5 = message2;
                                            i6 = i14;
                                            jv3Var.b(new Runnable() { // from class: vna
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    final wpa wpaVar4;
                                                    final int i17 = i6;
                                                    int i18 = i17 != 0 ? 1 : 0;
                                                    final TLRPC.Message message6 = message5;
                                                    if (vh7.p5(message6)) {
                                                        i18 = 9;
                                                    } else if (message6.quick_reply_shortcut_id != 0 || message6.quick_reply_shortcut != null) {
                                                        i18 = 5;
                                                    }
                                                    int i19 = i18;
                                                    wpa wpaVar5 = wpa.this;
                                                    at7 messagesStorage = wpaVar5.getMessagesStorage();
                                                    final TLRPC.Message message7 = message3;
                                                    long j6 = message7.random_id;
                                                    long F1 = vh7.F1(peer2);
                                                    final int i20 = i13;
                                                    messagesStorage.g2(j6, F1, Integer.valueOf(i20), message7.id, 0, i17 != 0 ? 1 : 0, message6.quick_reply_shortcut_id);
                                                    wpaVar5.getMessagesStorage().o1(arrayList11, true, false, false, 0, false, i19, message6.quick_reply_shortcut_id);
                                                    if (vh7.q3(message7)) {
                                                        long F12 = vh7.F1(message7.peer_id);
                                                        ArrayList arrayList12 = new ArrayList(1);
                                                        arrayList12.add(Integer.valueOf(message7.id));
                                                        wpaVar5.getMessagesStorage().T0(F12, arrayList12, false, false, i19, (int) vh7.g2(wpaVar5.currentAccount, message7, 0));
                                                        wpaVar5.getMessagesStorage().X1(F12, -F12, arrayList12, null);
                                                        wpaVar4 = wpaVar5;
                                                        an.h3(new ina(wpaVar5, F12, arrayList12, (byte) 2));
                                                    } else {
                                                        wpaVar4 = wpaVar5;
                                                    }
                                                    final long j7 = j3;
                                                    final int i21 = s1;
                                                    an.h3(new Runnable() { // from class: eoa
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            message7.send_state = 0;
                                                            wpa wpaVar6 = wpa.this;
                                                            q57 mediaDataController = wpaVar6.getMediaDataController();
                                                            long j8 = j7;
                                                            mediaDataController.y0(j8);
                                                            e38 notificationCenter = wpaVar6.getNotificationCenter();
                                                            int i22 = i20;
                                                            Integer valueOf = Integer.valueOf(i22);
                                                            TLRPC.Message message8 = message6;
                                                            Integer valueOf2 = Integer.valueOf(message8.id);
                                                            Long valueOf3 = Long.valueOf(j8);
                                                            int i23 = i21;
                                                            Integer valueOf4 = Integer.valueOf(i23);
                                                            int i24 = i17;
                                                            notificationCenter.k(e38.J, valueOf, valueOf2, message8, valueOf3, 0L, valueOf4, Boolean.valueOf(i24 != 0));
                                                            wpaVar6.getNotificationCenter().k(e38.K, Integer.valueOf(i22), Integer.valueOf(message8.id), message8, Long.valueOf(j8), 0L, Integer.valueOf(i23), Boolean.valueOf(i24 != 0));
                                                            wpaVar6.c0(i22);
                                                            wpaVar6.h0(i22, i24 != 0);
                                                        }
                                                    });
                                                }
                                            });
                                        }
                                        i9 = i12;
                                        i10 = i16;
                                    }
                                } else if (x9cVar2 instanceof bec) {
                                    pi9.f(wpaVar2.currentAccount).j(x9cVar2, null, 0);
                                    message = ((bec) x9cVar2).message;
                                } else if (x9cVar2 instanceof ddc) {
                                    ddc ddcVar = (ddc) x9cVar2;
                                    message = kb4.b(ddcVar.message);
                                    arrayList10.add(ddcVar.message);
                                } else {
                                    bdc bdcVar = (bdc) x9cVar2;
                                    message = bdcVar.message;
                                    arrayList5 = arrayList10;
                                    i4 = i11;
                                    wpaVar2.getMessagesController().c4(bdcVar.pts, bdcVar.pts_count, message.peer_id.channel_id);
                                    message2 = message;
                                    i5 = 0;
                                    if (z) {
                                        i5 = 0;
                                    }
                                    nz5.S(message2);
                                    if (i5 == 0) {
                                    }
                                    if (z2) {
                                    }
                                    j2 = sparseLongArray2.get(message2.id);
                                    if (j2 != 0) {
                                    }
                                    sparseLongArray = sparseLongArray2;
                                    i6 = i7;
                                    arrayList6 = arrayList9;
                                    j3 = j5;
                                    updates2 = updates;
                                    arrayList7 = arrayList8;
                                    i10 = i10;
                                    i9 = i12;
                                }
                            }
                            arrayList5 = arrayList10;
                            i4 = i11;
                            message2 = message;
                            i5 = 0;
                            if (z) {
                            }
                            nz5.S(message2);
                            if (i5 == 0) {
                            }
                            if (z2) {
                            }
                            j2 = sparseLongArray2.get(message2.id);
                            if (j2 != 0) {
                            }
                            sparseLongArray = sparseLongArray2;
                            i6 = i7;
                            arrayList6 = arrayList9;
                            j3 = j5;
                            updates2 = updates;
                            arrayList7 = arrayList8;
                            i10 = i10;
                            i9 = i12;
                        } else {
                            sparseLongArray = sparseLongArray2;
                            arrayList5 = arrayList10;
                            arrayList6 = arrayList9;
                            j3 = j5;
                            updates2 = updates3;
                            i6 = i7;
                            arrayList7 = arrayList8;
                        }
                        i9++;
                        i7 = i6;
                        updates3 = updates2;
                        arrayList9 = arrayList6;
                        arrayList8 = arrayList7;
                        sparseLongArray2 = sparseLongArray;
                        arrayList10 = arrayList5;
                        j4 = j3;
                    }
                    ArrayList arrayList12 = arrayList10;
                    int i17 = i10;
                    arrayList3 = arrayList8;
                    arrayList4 = arrayList9;
                    TLRPC.Updates updates4 = updates3;
                    i2 = i7;
                    if (!arrayList12.isEmpty()) {
                        wpaVar2.getMessagesStorage().k1(arrayList12, true);
                    }
                    if (updates4.updates.isEmpty()) {
                        z3 = false;
                    } else {
                        z3 = false;
                        wpaVar2.getMessagesController().f4(updates4, false);
                    }
                    i3 = 1;
                    wpaVar2.getStatsController().i(a.f(), 1, i17);
                    r5 = z3;
                } else {
                    i2 = i7;
                    r5 = 0;
                    arrayList3 = arrayList8;
                    arrayList4 = arrayList9;
                    i3 = 1;
                    an.h3(new h57(wpaVar2, tL_error, e5dVar2, (byte) 4));
                }
                int i18 = r5;
                while (i18 < arrayList3.size()) {
                    ArrayList arrayList13 = arrayList3;
                    TLRPC.Message message6 = (TLRPC.Message) arrayList13.get(i18);
                    wpaVar2.getMessagesStorage().R0(i2 != 0 ? i3 : r5, message6);
                    if (tL_error != null && (str2 = tL_error.text) != null && str2.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                        sgb.v(wpaVar2.currentAccount, r5);
                        message6.errorAllowedPriceStars = sgb.l(e5dVar2);
                        message6.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23)) / e5dVar2.id.size();
                        wpaVar2.getMessagesStorage().d2(vh7.E0(message6), message6);
                    }
                    an.h3(new wna(wpaVar2, message6, i2, r5));
                    i18++;
                    arrayList3 = arrayList13;
                }
                if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                    return;
                }
                an.h3(new aj2(wpaVar2, arrayList4, (byte) 11));
            }
        }, 68);
    }
}
