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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class una implements Runnable {
    public final /* synthetic */ xoa a;
    public final /* synthetic */ w3d b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ dv6 h;
    public final /* synthetic */ ArrayList n;
    public final /* synthetic */ ArrayList r;
    public final /* synthetic */ hh7 s;
    public final /* synthetic */ TLRPC.Peer w;

    public /* synthetic */ una(int i, long j, dv6 dv6Var, hh7 hh7Var, xoa xoaVar, w3d w3dVar, ArrayList arrayList, ArrayList arrayList2, TLRPC.Peer peer, boolean z, boolean z2) {
        this.a = xoaVar;
        this.b = w3dVar;
        this.c = j;
        this.d = i;
        this.e = z;
        this.f = z2;
        this.h = dv6Var;
        this.n = arrayList;
        this.r = arrayList2;
        this.s = hh7Var;
        this.w = peer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final xoa xoaVar = this.a;
        ConnectionsManager connectionsManager = xoaVar.getConnectionsManager();
        final int i = this.d;
        final long j = this.c;
        final dv6 dv6Var = this.h;
        final hh7 hh7Var = this.s;
        final w3d w3dVar = this.b;
        final ArrayList arrayList = this.n;
        final ArrayList arrayList2 = this.r;
        final TLRPC.Peer peer = this.w;
        final boolean z = this.e;
        final boolean z2 = this.f;
        connectionsManager.sendRequest(w3dVar, new RequestDelegate() { // from class: ioa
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
                final xoa xoaVar2 = xoaVar;
                int i7 = i;
                ArrayList arrayList8 = arrayList;
                ArrayList arrayList9 = arrayList2;
                w3d w3dVar2 = w3dVar;
                if (tL_error == null) {
                    SparseLongArray sparseLongArray2 = new SparseLongArray();
                    TLRPC.Updates updates3 = (TLRPC.Updates) tLObject;
                    int i8 = 0;
                    while (i8 < updates3.updates.size()) {
                        p8c p8cVar = updates3.updates.get(i8);
                        if (p8cVar instanceof kbc) {
                            kbc kbcVar = (kbc) p8cVar;
                            sparseLongArray2.put(kbcVar.id, kbcVar.random_id);
                            updates3.updates.remove(i8);
                            i8--;
                        }
                        i8++;
                    }
                    xoaVar2.getNotificationCenter().m(q28.q3, sparseLongArray2);
                    ConcurrentHashMap concurrentHashMap = xoaVar2.getMessagesController().V;
                    long j4 = j;
                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(j4));
                    if (num == null) {
                        num = Integer.valueOf(xoaVar2.getMessagesStorage().V(j4, true));
                        xoaVar2.getMessagesController().V.put(Long.valueOf(j4), num);
                    }
                    Integer num2 = num;
                    ArrayList arrayList10 = new ArrayList();
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < updates3.updates.size()) {
                        p8c p8cVar2 = updates3.updates.get(i9);
                        boolean z4 = p8cVar2 instanceof wbc;
                        long j5 = j4;
                        if (z4 || (p8cVar2 instanceof tbc) || (p8cVar2 instanceof ybc) || (p8cVar2 instanceof tcc)) {
                            int i11 = i7 != 0 ? 1 : 0;
                            updates3.updates.remove(i9);
                            int i12 = i9 - 1;
                            if (z4) {
                                wbc wbcVar = (wbc) p8cVar2;
                                message = wbcVar.message;
                                updates = updates3;
                                xoaVar2.getMessagesController().d4(wbcVar.pts, -1, wbcVar.pts_count);
                            } else {
                                updates = updates3;
                                if (p8cVar2 instanceof ybc) {
                                    arrayList5 = arrayList10;
                                    i4 = i11;
                                    message2 = ((ybc) p8cVar2).message;
                                    i5 = 1;
                                    if (z && message2.date != 2147483646) {
                                        i5 = 0;
                                    }
                                    lz5.S(message2);
                                    if (i5 == 0) {
                                        message2.unread = num2.intValue() < message2.id;
                                    }
                                    if (z2) {
                                        message2.out = true;
                                        message2.unread = false;
                                        message2.media_unread = false;
                                    }
                                    j2 = sparseLongArray2.get(message2.id);
                                    if (j2 != 0 || (message3 = (TLRPC.Message) dv6Var.f(j2)) == null || (indexOf = arrayList8.indexOf(message3)) == -1) {
                                        sparseLongArray = sparseLongArray2;
                                        i6 = i7;
                                        arrayList6 = arrayList9;
                                        j3 = j5;
                                        updates2 = updates;
                                        arrayList7 = arrayList8;
                                        i10 = i10;
                                        i9 = i12;
                                    } else {
                                        hh7 hh7Var2 = (hh7) arrayList9.get(indexOf);
                                        arrayList8.remove(indexOf);
                                        arrayList9.remove(indexOf);
                                        final int i13 = message3.id;
                                        final ArrayList arrayList11 = new ArrayList();
                                        arrayList11.add(message2);
                                        TLRPC.Message message4 = hh7Var2.k;
                                        sparseLongArray = sparseLongArray2;
                                        message4.post_author = message2.post_author;
                                        if ((message2.flags & 33554432) != 0) {
                                            message4.ttl_period = message2.ttl_period;
                                            message4.flags |= 33554432;
                                        }
                                        xoa xoaVar3 = xoaVar2;
                                        arrayList6 = arrayList9;
                                        updates2 = updates;
                                        int i14 = i7;
                                        arrayList7 = arrayList8;
                                        int i15 = i4;
                                        j3 = j5;
                                        xoaVar3.y0(hh7Var2, message2, message2.id, Collections.singletonList(null), true, -1, message2.params);
                                        final int s1 = hh7Var2.s1();
                                        message3.id = message2.id;
                                        int i16 = i10 + 1;
                                        if (i15 != i5) {
                                            xoaVar2 = xoaVar3;
                                            an.h3(new vma(xoaVar2, arrayList11, i5, i13, message3, i15, message2, hh7Var, i14, (byte) 0));
                                            i6 = i14;
                                        } else {
                                            xoaVar2 = xoaVar3;
                                            iv3 iv3Var = xoaVar2.getMessagesStorage().a;
                                            final TLRPC.Peer peer2 = peer;
                                            final TLRPC.Message message5 = message2;
                                            i6 = i14;
                                            iv3Var.b(new Runnable() { // from class: wma
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    final xoa xoaVar4;
                                                    final int i17 = i6;
                                                    int i18 = i17 != 0 ? 1 : 0;
                                                    final TLRPC.Message message6 = message5;
                                                    if (hh7.p5(message6)) {
                                                        i18 = 9;
                                                    } else if (message6.quick_reply_shortcut_id != 0 || message6.quick_reply_shortcut != null) {
                                                        i18 = 5;
                                                    }
                                                    int i19 = i18;
                                                    xoa xoaVar5 = xoa.this;
                                                    ms7 messagesStorage = xoaVar5.getMessagesStorage();
                                                    final TLRPC.Message message7 = message3;
                                                    long j6 = message7.random_id;
                                                    long F1 = hh7.F1(peer2);
                                                    final int i20 = i13;
                                                    messagesStorage.g2(j6, F1, Integer.valueOf(i20), message7.id, 0, i17 != 0 ? 1 : 0, message6.quick_reply_shortcut_id);
                                                    xoaVar5.getMessagesStorage().o1(arrayList11, true, false, false, 0, false, i19, message6.quick_reply_shortcut_id);
                                                    if (hh7.q3(message7)) {
                                                        long F12 = hh7.F1(message7.peer_id);
                                                        ArrayList arrayList12 = new ArrayList(1);
                                                        arrayList12.add(Integer.valueOf(message7.id));
                                                        xoaVar5.getMessagesStorage().T0(F12, arrayList12, false, false, i19, (int) hh7.g2(xoaVar5.currentAccount, message7, 0));
                                                        xoaVar5.getMessagesStorage().X1(F12, -F12, arrayList12, null);
                                                        xoaVar4 = xoaVar5;
                                                        an.h3(new ima(xoaVar5, F12, arrayList12, (byte) 2));
                                                    } else {
                                                        xoaVar4 = xoaVar5;
                                                    }
                                                    final long j7 = j3;
                                                    final int i21 = s1;
                                                    an.h3(new Runnable() { // from class: fna
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            message7.send_state = 0;
                                                            xoa xoaVar6 = xoa.this;
                                                            c57 mediaDataController = xoaVar6.getMediaDataController();
                                                            long j8 = j7;
                                                            mediaDataController.y0(j8);
                                                            q28 notificationCenter = xoaVar6.getNotificationCenter();
                                                            int i22 = i20;
                                                            Integer valueOf = Integer.valueOf(i22);
                                                            TLRPC.Message message8 = message6;
                                                            Integer valueOf2 = Integer.valueOf(message8.id);
                                                            Long valueOf3 = Long.valueOf(j8);
                                                            int i23 = i21;
                                                            Integer valueOf4 = Integer.valueOf(i23);
                                                            int i24 = i17;
                                                            notificationCenter.k(q28.J, valueOf, valueOf2, message8, valueOf3, 0L, valueOf4, Boolean.valueOf(i24 != 0));
                                                            xoaVar6.getNotificationCenter().k(q28.K, Integer.valueOf(i22), Integer.valueOf(message8.id), message8, Long.valueOf(j8), 0L, Integer.valueOf(i23), Boolean.valueOf(i24 != 0));
                                                            xoaVar6.c0(i22);
                                                            xoaVar6.h0(i22, i24 != 0);
                                                        }
                                                    });
                                                }
                                            });
                                        }
                                        i9 = i12;
                                        i10 = i16;
                                    }
                                } else if (p8cVar2 instanceof tcc) {
                                    qh9.f(xoaVar2.currentAccount).j(p8cVar2, null, 0);
                                    message = ((tcc) p8cVar2).message;
                                } else if (p8cVar2 instanceof vbc) {
                                    vbc vbcVar = (vbc) p8cVar2;
                                    message = jb4.b(vbcVar.message);
                                    arrayList10.add(vbcVar.message);
                                } else {
                                    tbc tbcVar = (tbc) p8cVar2;
                                    message = tbcVar.message;
                                    arrayList5 = arrayList10;
                                    i4 = i11;
                                    xoaVar2.getMessagesController().c4(tbcVar.pts, tbcVar.pts_count, message.peer_id.channel_id);
                                    message2 = message;
                                    i5 = 0;
                                    if (z) {
                                        i5 = 0;
                                    }
                                    lz5.S(message2);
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
                            lz5.S(message2);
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
                        xoaVar2.getMessagesStorage().k1(arrayList12, true);
                    }
                    if (updates4.updates.isEmpty()) {
                        z3 = false;
                    } else {
                        z3 = false;
                        xoaVar2.getMessagesController().f4(updates4, false);
                    }
                    i3 = 1;
                    xoaVar2.getStatsController().i(a.f(), 1, i17);
                    r5 = z3;
                } else {
                    i2 = i7;
                    r5 = 0;
                    arrayList3 = arrayList8;
                    arrayList4 = arrayList9;
                    i3 = 1;
                    an.h3(new t47((Object) xoaVar2, (Object) tL_error, (Object) w3dVar2, (byte) 4));
                }
                int i18 = r5;
                while (i18 < arrayList3.size()) {
                    ArrayList arrayList13 = arrayList3;
                    TLRPC.Message message6 = (TLRPC.Message) arrayList13.get(i18);
                    xoaVar2.getMessagesStorage().R0(i2 != 0 ? i3 : r5, message6);
                    if (tL_error != null && (str2 = tL_error.text) != null && str2.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                        tfb.v(xoaVar2.currentAccount, r5);
                        message6.errorAllowedPriceStars = tfb.l(w3dVar2);
                        message6.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23)) / w3dVar2.id.size();
                        xoaVar2.getMessagesStorage().d2(hh7.E0(message6), message6);
                    }
                    an.h3(new xma(xoaVar2, message6, i2, r5));
                    i18++;
                    arrayList3 = arrayList13;
                }
                if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                    return;
                }
                an.h3(new zi2(xoaVar2, arrayList4, (byte) 11));
            }
        }, 68);
    }
}
