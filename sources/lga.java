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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class lga implements Runnable {
    public final /* synthetic */ oha a;
    public final /* synthetic */ b0e b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ sp6 h;
    public final /* synthetic */ ArrayList n;
    public final /* synthetic */ ArrayList r;
    public final /* synthetic */ dc7 s;
    public final /* synthetic */ ukc w;

    public /* synthetic */ lga(int i, long j, sp6 sp6Var, dc7 dc7Var, oha ohaVar, ukc ukcVar, b0e b0eVar, ArrayList arrayList, ArrayList arrayList2, boolean z, boolean z2) {
        this.a = ohaVar;
        this.b = b0eVar;
        this.c = j;
        this.d = i;
        this.e = z;
        this.f = z2;
        this.h = sp6Var;
        this.n = arrayList;
        this.r = arrayList2;
        this.s = dc7Var;
        this.w = ukcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final oha ohaVar = this.a;
        ConnectionsManager connectionsManager = ohaVar.getConnectionsManager();
        final int i = this.d;
        final long j = this.c;
        final sp6 sp6Var = this.h;
        final dc7 dc7Var = this.s;
        final ukc ukcVar = this.w;
        final b0e b0eVar = this.b;
        final ArrayList arrayList = this.n;
        final ArrayList arrayList2 = this.r;
        final boolean z = this.e;
        final boolean z2 = this.f;
        connectionsManager.sendRequest(b0eVar, new RequestDelegate() { // from class: zga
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
                y1d y1dVar;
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
                y1d y1dVar2;
                ArrayList arrayList7;
                final TLRPC.Message message3;
                int indexOf;
                final oha ohaVar2 = ohaVar;
                int i7 = i;
                ArrayList arrayList8 = arrayList;
                ArrayList arrayList9 = arrayList2;
                b0e b0eVar2 = b0eVar;
                if (tL_error == null) {
                    SparseLongArray sparseLongArray2 = new SparseLongArray();
                    y1d y1dVar3 = (y1d) tLObject;
                    int i8 = 0;
                    while (i8 < y1dVar3.updates.size()) {
                        rvc rvcVar = y1dVar3.updates.get(i8);
                        if (rvcVar instanceof nyc) {
                            nyc nycVar = (nyc) rvcVar;
                            sparseLongArray2.put(nycVar.id, nycVar.random_id);
                            y1dVar3.updates.remove(i8);
                            i8--;
                        }
                        i8++;
                    }
                    ohaVar2.getNotificationCenter().m(ex7.q3, sparseLongArray2);
                    ConcurrentHashMap concurrentHashMap = ohaVar2.getMessagesController().V;
                    long j4 = j;
                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(j4));
                    if (num == null) {
                        num = Integer.valueOf(ohaVar2.getMessagesStorage().W(j4, true));
                        ohaVar2.getMessagesController().V.put(Long.valueOf(j4), num);
                    }
                    Integer num2 = num;
                    ArrayList arrayList10 = new ArrayList();
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < y1dVar3.updates.size()) {
                        rvc rvcVar2 = y1dVar3.updates.get(i9);
                        boolean z4 = rvcVar2 instanceof zyc;
                        long j5 = j4;
                        if (z4 || (rvcVar2 instanceof wyc) || (rvcVar2 instanceof bzc) || (rvcVar2 instanceof wzc)) {
                            int i11 = i7 != 0 ? 1 : 0;
                            y1dVar3.updates.remove(i9);
                            int i12 = i9 - 1;
                            if (z4) {
                                zyc zycVar = (zyc) rvcVar2;
                                message = zycVar.message;
                                y1dVar = y1dVar3;
                                ohaVar2.getMessagesController().b4(zycVar.pts, -1, zycVar.pts_count);
                            } else {
                                y1dVar = y1dVar3;
                                if (rvcVar2 instanceof bzc) {
                                    arrayList5 = arrayList10;
                                    i4 = i11;
                                    message2 = ((bzc) rvcVar2).message;
                                    i5 = 1;
                                    if (z && message2.date != 2147483646) {
                                        i5 = 0;
                                    }
                                    zt5.S(message2);
                                    if (i5 == 0) {
                                        message2.unread = num2.intValue() < message2.id;
                                    }
                                    if (z2) {
                                        message2.out = true;
                                        message2.unread = false;
                                        message2.media_unread = false;
                                    }
                                    j2 = sparseLongArray2.get(message2.id);
                                    if (j2 != 0 || (message3 = (TLRPC.Message) sp6Var.f(j2)) == null || (indexOf = arrayList8.indexOf(message3)) == -1) {
                                        sparseLongArray = sparseLongArray2;
                                        i6 = i7;
                                        arrayList6 = arrayList9;
                                        j3 = j5;
                                        y1dVar2 = y1dVar;
                                        arrayList7 = arrayList8;
                                        i10 = i10;
                                        i9 = i12;
                                    } else {
                                        dc7 dc7Var2 = (dc7) arrayList9.get(indexOf);
                                        arrayList8.remove(indexOf);
                                        arrayList9.remove(indexOf);
                                        final int i13 = message3.id;
                                        final ArrayList arrayList11 = new ArrayList();
                                        arrayList11.add(message2);
                                        TLRPC.Message message4 = dc7Var2.k;
                                        sparseLongArray = sparseLongArray2;
                                        message4.post_author = message2.post_author;
                                        if ((message2.flags & 33554432) != 0) {
                                            message4.ttl_period = message2.ttl_period;
                                            message4.flags |= 33554432;
                                        }
                                        oha ohaVar3 = ohaVar2;
                                        arrayList6 = arrayList9;
                                        y1dVar2 = y1dVar;
                                        int i14 = i7;
                                        arrayList7 = arrayList8;
                                        int i15 = i4;
                                        j3 = j5;
                                        ohaVar3.y0(dc7Var2, message2, message2.id, Collections.singletonList(null), true, -1, message2.params);
                                        final int t1 = dc7Var2.t1();
                                        message3.id = message2.id;
                                        int i16 = i10 + 1;
                                        if (i15 != i5) {
                                            ohaVar2 = ohaVar3;
                                            nm.h3(new mfa(ohaVar2, arrayList11, i5, i13, message3, i15, message2, dc7Var, i14, (byte) 0));
                                            i6 = i14;
                                        } else {
                                            ohaVar2 = ohaVar3;
                                            js3 js3Var = ohaVar2.getMessagesStorage().a;
                                            final ukc ukcVar2 = ukcVar;
                                            final TLRPC.Message message5 = message2;
                                            i6 = i14;
                                            js3Var.b(new Runnable() { // from class: nfa
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    final oha ohaVar4;
                                                    final int i17 = i6;
                                                    int i18 = i17 != 0 ? 1 : 0;
                                                    final TLRPC.Message message6 = message5;
                                                    if (dc7.r5(message6)) {
                                                        i18 = 9;
                                                    } else if (message6.quick_reply_shortcut_id != 0 || message6.quick_reply_shortcut != null) {
                                                        i18 = 5;
                                                    }
                                                    int i19 = i18;
                                                    oha ohaVar5 = oha.this;
                                                    cn7 messagesStorage = ohaVar5.getMessagesStorage();
                                                    final TLRPC.Message message7 = message3;
                                                    long j6 = message7.random_id;
                                                    long G1 = dc7.G1(ukcVar2);
                                                    final int i20 = i13;
                                                    messagesStorage.h2(j6, G1, Integer.valueOf(i20), message7.id, 0, i17 != 0 ? 1 : 0, message6.quick_reply_shortcut_id);
                                                    ohaVar5.getMessagesStorage().p1(arrayList11, true, false, false, 0, false, i19, message6.quick_reply_shortcut_id);
                                                    if (dc7.s3(message7)) {
                                                        long G12 = dc7.G1(message7.peer_id);
                                                        ArrayList arrayList12 = new ArrayList(1);
                                                        arrayList12.add(Integer.valueOf(message7.id));
                                                        ohaVar5.getMessagesStorage().U0(G12, arrayList12, false, false, i19, (int) dc7.h2(ohaVar5.currentAccount, message7, 0));
                                                        ohaVar5.getMessagesStorage().Y1(G12, -G12, arrayList12, null);
                                                        ohaVar4 = ohaVar5;
                                                        nm.h3(new afa(ohaVar5, G12, arrayList12, (byte) 2));
                                                    } else {
                                                        ohaVar4 = ohaVar5;
                                                    }
                                                    final long j7 = j3;
                                                    final int i21 = t1;
                                                    nm.h3(new Runnable() { // from class: xfa
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            message7.send_state = 0;
                                                            oha ohaVar6 = oha.this;
                                                            zz6 mediaDataController = ohaVar6.getMediaDataController();
                                                            long j8 = j7;
                                                            mediaDataController.y0(j8);
                                                            ex7 notificationCenter = ohaVar6.getNotificationCenter();
                                                            int i22 = i20;
                                                            Integer valueOf = Integer.valueOf(i22);
                                                            TLRPC.Message message8 = message6;
                                                            Integer valueOf2 = Integer.valueOf(message8.id);
                                                            Long valueOf3 = Long.valueOf(j8);
                                                            int i23 = i21;
                                                            Integer valueOf4 = Integer.valueOf(i23);
                                                            int i24 = i17;
                                                            notificationCenter.k(ex7.J, valueOf, valueOf2, message8, valueOf3, 0L, valueOf4, Boolean.valueOf(i24 != 0));
                                                            ohaVar6.getNotificationCenter().k(ex7.K, Integer.valueOf(i22), Integer.valueOf(message8.id), message8, Long.valueOf(j8), 0L, Integer.valueOf(i23), Boolean.valueOf(i24 != 0));
                                                            ohaVar6.c0(i22);
                                                            ohaVar6.h0(i22, i24 != 0);
                                                        }
                                                    });
                                                }
                                            });
                                        }
                                        i9 = i12;
                                        i10 = i16;
                                    }
                                } else if (rvcVar2 instanceof wzc) {
                                    jb9.f(ohaVar2.currentAccount).j(rvcVar2, null, 0);
                                    message = ((wzc) rvcVar2).message;
                                } else if (rvcVar2 instanceof yyc) {
                                    yyc yycVar = (yyc) rvcVar2;
                                    message = v74.b(yycVar.message);
                                    arrayList10.add(yycVar.message);
                                } else {
                                    wyc wycVar = (wyc) rvcVar2;
                                    message = wycVar.message;
                                    arrayList5 = arrayList10;
                                    i4 = i11;
                                    ohaVar2.getMessagesController().a4(wycVar.pts, wycVar.pts_count, message.peer_id.channel_id);
                                    message2 = message;
                                    i5 = 0;
                                    if (z) {
                                        i5 = 0;
                                    }
                                    zt5.S(message2);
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
                                    y1dVar2 = y1dVar;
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
                            zt5.S(message2);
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
                            y1dVar2 = y1dVar;
                            arrayList7 = arrayList8;
                            i10 = i10;
                            i9 = i12;
                        } else {
                            sparseLongArray = sparseLongArray2;
                            arrayList5 = arrayList10;
                            arrayList6 = arrayList9;
                            j3 = j5;
                            y1dVar2 = y1dVar3;
                            i6 = i7;
                            arrayList7 = arrayList8;
                        }
                        i9++;
                        i7 = i6;
                        y1dVar3 = y1dVar2;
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
                    y1d y1dVar4 = y1dVar3;
                    i2 = i7;
                    if (!arrayList12.isEmpty()) {
                        ohaVar2.getMessagesStorage().l1(arrayList12, true);
                    }
                    if (y1dVar4.updates.isEmpty()) {
                        z3 = false;
                    } else {
                        z3 = false;
                        ohaVar2.getMessagesController().d4(y1dVar4, false);
                    }
                    i3 = 1;
                    ohaVar2.getStatsController().i(a.f(), 1, i17);
                    r5 = z3;
                } else {
                    i2 = i7;
                    r5 = 0;
                    arrayList3 = arrayList8;
                    arrayList4 = arrayList9;
                    i3 = 1;
                    nm.h3(new qz6(ohaVar2, tL_error, b0eVar2, (byte) 4));
                }
                int i18 = r5;
                while (i18 < arrayList3.size()) {
                    ArrayList arrayList13 = arrayList3;
                    TLRPC.Message message6 = (TLRPC.Message) arrayList13.get(i18);
                    ohaVar2.getMessagesStorage().S0(i2 != 0 ? i3 : r5, message6);
                    if (tL_error != null && (str2 = tL_error.text) != null && str2.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                        h7b.v(ohaVar2.currentAccount, r5);
                        message6.errorAllowedPriceStars = h7b.l(b0eVar2);
                        message6.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23)) / b0eVar2.id.size();
                        ohaVar2.getMessagesStorage().e2(dc7.E0(message6), message6);
                    }
                    nm.h3(new ofa(ohaVar2, message6, i2, r5));
                    i18++;
                    arrayList3 = arrayList13;
                }
                if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                    return;
                }
                nm.h3(new pg2(ohaVar2, arrayList4, (byte) 11));
            }
        }, 68);
    }
}
