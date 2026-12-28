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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class sea implements Runnable {
    public final /* synthetic */ vfa a;
    public final /* synthetic */ gxd b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ xo6 h;
    public final /* synthetic */ ArrayList n;
    public final /* synthetic */ ArrayList r;
    public final /* synthetic */ xa7 s;
    public final /* synthetic */ cic w;

    public /* synthetic */ sea(int i, long j, xo6 xo6Var, xa7 xa7Var, vfa vfaVar, cic cicVar, gxd gxdVar, ArrayList arrayList, ArrayList arrayList2, boolean z, boolean z2) {
        this.a = vfaVar;
        this.b = gxdVar;
        this.c = j;
        this.d = i;
        this.e = z;
        this.f = z2;
        this.h = xo6Var;
        this.n = arrayList;
        this.r = arrayList2;
        this.s = xa7Var;
        this.w = cicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final vfa vfaVar = this.a;
        ConnectionsManager connectionsManager = vfaVar.getConnectionsManager();
        final int i = this.d;
        final long j = this.c;
        final xo6 xo6Var = this.h;
        final xa7 xa7Var = this.s;
        final cic cicVar = this.w;
        final gxd gxdVar = this.b;
        final ArrayList arrayList = this.n;
        final ArrayList arrayList2 = this.r;
        final boolean z = this.e;
        final boolean z2 = this.f;
        connectionsManager.sendRequest(gxdVar, new RequestDelegate() { // from class: gfa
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
                ezc ezcVar;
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
                ezc ezcVar2;
                ArrayList arrayList7;
                final TLRPC.Message message3;
                int indexOf;
                final vfa vfaVar2 = vfaVar;
                int i7 = i;
                ArrayList arrayList8 = arrayList;
                ArrayList arrayList9 = arrayList2;
                gxd gxdVar2 = gxdVar;
                if (tL_error == null) {
                    SparseLongArray sparseLongArray2 = new SparseLongArray();
                    ezc ezcVar3 = (ezc) tLObject;
                    int i8 = 0;
                    while (i8 < ezcVar3.updates.size()) {
                        zsc zscVar = ezcVar3.updates.get(i8);
                        if (zscVar instanceof uvc) {
                            uvc uvcVar = (uvc) zscVar;
                            sparseLongArray2.put(uvcVar.id, uvcVar.random_id);
                            ezcVar3.updates.remove(i8);
                            i8--;
                        }
                        i8++;
                    }
                    vfaVar2.getNotificationCenter().m(yv7.q3, sparseLongArray2);
                    ConcurrentHashMap concurrentHashMap = vfaVar2.getMessagesController().V;
                    long j4 = j;
                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(j4));
                    if (num == null) {
                        num = Integer.valueOf(vfaVar2.getMessagesStorage().V(j4, true));
                        vfaVar2.getMessagesController().V.put(Long.valueOf(j4), num);
                    }
                    Integer num2 = num;
                    ArrayList arrayList10 = new ArrayList();
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < ezcVar3.updates.size()) {
                        zsc zscVar2 = ezcVar3.updates.get(i9);
                        boolean z4 = zscVar2 instanceof gwc;
                        long j5 = j4;
                        if (z4 || (zscVar2 instanceof dwc) || (zscVar2 instanceof iwc) || (zscVar2 instanceof dxc)) {
                            int i11 = i7 != 0 ? 1 : 0;
                            ezcVar3.updates.remove(i9);
                            int i12 = i9 - 1;
                            if (z4) {
                                gwc gwcVar = (gwc) zscVar2;
                                message = gwcVar.message;
                                ezcVar = ezcVar3;
                                vfaVar2.getMessagesController().d4(gwcVar.pts, -1, gwcVar.pts_count);
                            } else {
                                ezcVar = ezcVar3;
                                if (zscVar2 instanceof iwc) {
                                    arrayList5 = arrayList10;
                                    i4 = i11;
                                    message2 = ((iwc) zscVar2).message;
                                    i5 = 1;
                                    if (z && message2.date != 2147483646) {
                                        i5 = 0;
                                    }
                                    xt5.S(message2);
                                    if (i5 == 0) {
                                        message2.unread = num2.intValue() < message2.id;
                                    }
                                    if (z2) {
                                        message2.out = true;
                                        message2.unread = false;
                                        message2.media_unread = false;
                                    }
                                    j2 = sparseLongArray2.get(message2.id);
                                    if (j2 != 0 || (message3 = (TLRPC.Message) xo6Var.f(j2)) == null || (indexOf = arrayList8.indexOf(message3)) == -1) {
                                        sparseLongArray = sparseLongArray2;
                                        i6 = i7;
                                        arrayList6 = arrayList9;
                                        j3 = j5;
                                        ezcVar2 = ezcVar;
                                        arrayList7 = arrayList8;
                                        i10 = i10;
                                        i9 = i12;
                                    } else {
                                        xa7 xa7Var2 = (xa7) arrayList9.get(indexOf);
                                        arrayList8.remove(indexOf);
                                        arrayList9.remove(indexOf);
                                        final int i13 = message3.id;
                                        final ArrayList arrayList11 = new ArrayList();
                                        arrayList11.add(message2);
                                        TLRPC.Message message4 = xa7Var2.k;
                                        sparseLongArray = sparseLongArray2;
                                        message4.post_author = message2.post_author;
                                        if ((message2.flags & 33554432) != 0) {
                                            message4.ttl_period = message2.ttl_period;
                                            message4.flags |= 33554432;
                                        }
                                        vfa vfaVar3 = vfaVar2;
                                        arrayList6 = arrayList9;
                                        ezcVar2 = ezcVar;
                                        int i14 = i7;
                                        arrayList7 = arrayList8;
                                        int i15 = i4;
                                        j3 = j5;
                                        vfaVar3.y0(xa7Var2, message2, message2.id, Collections.singletonList(null), true, -1, message2.params);
                                        final int t1 = xa7Var2.t1();
                                        message3.id = message2.id;
                                        int i16 = i10 + 1;
                                        if (i15 != i5) {
                                            vfaVar2 = vfaVar3;
                                            nm.h3(new tda(vfaVar2, arrayList11, i5, i13, message3, i15, message2, xa7Var, i14, (byte) 0));
                                            i6 = i14;
                                        } else {
                                            vfaVar2 = vfaVar3;
                                            is3 is3Var = vfaVar2.getMessagesStorage().a;
                                            final cic cicVar2 = cicVar;
                                            final TLRPC.Message message5 = message2;
                                            i6 = i14;
                                            is3Var.b(new Runnable() { // from class: uda
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    final vfa vfaVar4;
                                                    final int i17 = i6;
                                                    int i18 = i17 != 0 ? 1 : 0;
                                                    final TLRPC.Message message6 = message5;
                                                    if (xa7.q5(message6)) {
                                                        i18 = 9;
                                                    } else if (message6.quick_reply_shortcut_id != 0 || message6.quick_reply_shortcut != null) {
                                                        i18 = 5;
                                                    }
                                                    int i19 = i18;
                                                    vfa vfaVar5 = vfa.this;
                                                    xl7 messagesStorage = vfaVar5.getMessagesStorage();
                                                    final TLRPC.Message message7 = message3;
                                                    long j6 = message7.random_id;
                                                    long G1 = xa7.G1(cicVar2);
                                                    final int i20 = i13;
                                                    messagesStorage.g2(j6, G1, Integer.valueOf(i20), message7.id, 0, i17 != 0 ? 1 : 0, message6.quick_reply_shortcut_id);
                                                    vfaVar5.getMessagesStorage().o1(arrayList11, true, false, false, 0, false, i19, message6.quick_reply_shortcut_id);
                                                    if (xa7.r3(message7)) {
                                                        long G12 = xa7.G1(message7.peer_id);
                                                        ArrayList arrayList12 = new ArrayList(1);
                                                        arrayList12.add(Integer.valueOf(message7.id));
                                                        vfaVar5.getMessagesStorage().T0(G12, arrayList12, false, false, i19, (int) xa7.h2(vfaVar5.currentAccount, message7, 0));
                                                        vfaVar5.getMessagesStorage().X1(G12, -G12, arrayList12, null);
                                                        vfaVar4 = vfaVar5;
                                                        nm.h3(new gda(vfaVar5, G12, arrayList12, (byte) 2));
                                                    } else {
                                                        vfaVar4 = vfaVar5;
                                                    }
                                                    final long j7 = j3;
                                                    final int i21 = t1;
                                                    nm.h3(new Runnable() { // from class: eea
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            message7.send_state = 0;
                                                            vfa vfaVar6 = vfa.this;
                                                            sy6 mediaDataController = vfaVar6.getMediaDataController();
                                                            long j8 = j7;
                                                            mediaDataController.y0(j8);
                                                            yv7 notificationCenter = vfaVar6.getNotificationCenter();
                                                            int i22 = i20;
                                                            Integer valueOf = Integer.valueOf(i22);
                                                            TLRPC.Message message8 = message6;
                                                            Integer valueOf2 = Integer.valueOf(message8.id);
                                                            Long valueOf3 = Long.valueOf(j8);
                                                            int i23 = i21;
                                                            Integer valueOf4 = Integer.valueOf(i23);
                                                            int i24 = i17;
                                                            notificationCenter.k(yv7.J, valueOf, valueOf2, message8, valueOf3, 0L, valueOf4, Boolean.valueOf(i24 != 0));
                                                            vfaVar6.getNotificationCenter().k(yv7.K, Integer.valueOf(i22), Integer.valueOf(message8.id), message8, Long.valueOf(j8), 0L, Integer.valueOf(i23), Boolean.valueOf(i24 != 0));
                                                            vfaVar6.c0(i22);
                                                            vfaVar6.h0(i22, i24 != 0);
                                                        }
                                                    });
                                                }
                                            });
                                        }
                                        i9 = i12;
                                        i10 = i16;
                                    }
                                } else if (zscVar2 instanceof dxc) {
                                    q99.f(vfaVar2.currentAccount).j(zscVar2, null, 0);
                                    message = ((dxc) zscVar2).message;
                                } else if (zscVar2 instanceof fwc) {
                                    fwc fwcVar = (fwc) zscVar2;
                                    message = u74.b(fwcVar.message);
                                    arrayList10.add(fwcVar.message);
                                } else {
                                    dwc dwcVar = (dwc) zscVar2;
                                    message = dwcVar.message;
                                    arrayList5 = arrayList10;
                                    i4 = i11;
                                    vfaVar2.getMessagesController().c4(dwcVar.pts, dwcVar.pts_count, message.peer_id.channel_id);
                                    message2 = message;
                                    i5 = 0;
                                    if (z) {
                                        i5 = 0;
                                    }
                                    xt5.S(message2);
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
                                    ezcVar2 = ezcVar;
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
                            xt5.S(message2);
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
                            ezcVar2 = ezcVar;
                            arrayList7 = arrayList8;
                            i10 = i10;
                            i9 = i12;
                        } else {
                            sparseLongArray = sparseLongArray2;
                            arrayList5 = arrayList10;
                            arrayList6 = arrayList9;
                            j3 = j5;
                            ezcVar2 = ezcVar3;
                            i6 = i7;
                            arrayList7 = arrayList8;
                        }
                        i9++;
                        i7 = i6;
                        ezcVar3 = ezcVar2;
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
                    ezc ezcVar4 = ezcVar3;
                    i2 = i7;
                    if (!arrayList12.isEmpty()) {
                        vfaVar2.getMessagesStorage().k1(arrayList12, true);
                    }
                    if (ezcVar4.updates.isEmpty()) {
                        z3 = false;
                    } else {
                        z3 = false;
                        vfaVar2.getMessagesController().f4(ezcVar4, false);
                    }
                    i3 = 1;
                    vfaVar2.getStatsController().i(a.f(), 1, i17);
                    r5 = z3;
                } else {
                    i2 = i7;
                    r5 = 0;
                    arrayList3 = arrayList8;
                    arrayList4 = arrayList9;
                    i3 = 1;
                    nm.h3(new jy6((Object) vfaVar2, (Object) tL_error, (Object) gxdVar2, (byte) 4));
                }
                int i18 = r5;
                while (i18 < arrayList3.size()) {
                    ArrayList arrayList13 = arrayList3;
                    TLRPC.Message message6 = (TLRPC.Message) arrayList13.get(i18);
                    vfaVar2.getMessagesStorage().R0(i2 != 0 ? i3 : r5, message6);
                    if (tL_error != null && (str2 = tL_error.text) != null && str2.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                        o5b.v(vfaVar2.currentAccount, r5);
                        message6.errorAllowedPriceStars = o5b.l(gxdVar2);
                        message6.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23)) / gxdVar2.id.size();
                        vfaVar2.getMessagesStorage().d2(xa7.E0(message6), message6);
                    }
                    nm.h3(new vda(vfaVar2, message6, i2, r5));
                    i18++;
                    arrayList3 = arrayList13;
                }
                if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                    return;
                }
                nm.h3(new og2(vfaVar2, arrayList4, (byte) 11));
            }
        }, 68);
    }
}
