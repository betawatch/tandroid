// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.a;
import org.telegram.messenger.support.SparseLongArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class gaa implements Runnable {
    public final /* synthetic */ hba a;
    public final /* synthetic */ c9e b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ bm6 h;
    public final /* synthetic */ ArrayList n;
    public final /* synthetic */ ArrayList r;
    public final /* synthetic */ z77 s;
    public final /* synthetic */ bnc w;

    public /* synthetic */ gaa(int i, long j, bm6 bm6Var, z77 z77Var, hba hbaVar, bnc bncVar, c9e c9eVar, ArrayList arrayList, ArrayList arrayList2, boolean z, boolean z2) {
        this.a = hbaVar;
        this.b = c9eVar;
        this.c = j;
        this.d = i;
        this.e = z;
        this.f = z2;
        this.h = bm6Var;
        this.n = arrayList;
        this.r = arrayList2;
        this.s = z77Var;
        this.w = bncVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final hba hbaVar = this.a;
        ConnectionsManager connectionsManager = hbaVar.getConnectionsManager();
        final int i = this.d;
        final long j = this.c;
        final bm6 bm6Var = this.h;
        final z77 z77Var = this.s;
        final bnc bncVar = this.w;
        final c9e c9eVar = this.b;
        final ArrayList arrayList = this.n;
        final ArrayList arrayList2 = this.r;
        final boolean z = this.e;
        final boolean z2 = this.f;
        connectionsManager.sendRequest(c9eVar, new RequestDelegate() { // from class: uaa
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
            public final void run(TLObject tLObject, jxb jxbVar) {
                int i2;
                ?? r5;
                ArrayList arrayList3;
                ArrayList arrayList4;
                int i3;
                String str;
                String str2;
                boolean z3;
                g8d g8dVar;
                fac facVar;
                ArrayList arrayList5;
                int i4;
                fac facVar2;
                int i5;
                long j2;
                SparseLongArray sparseLongArray;
                final int i6;
                ArrayList arrayList6;
                final long j3;
                g8d g8dVar2;
                ArrayList arrayList7;
                final fac facVar3;
                int indexOf;
                final hba hbaVar2 = hbaVar;
                int i7 = i;
                ArrayList arrayList8 = arrayList;
                ArrayList arrayList9 = arrayList2;
                c9e c9eVar2 = c9eVar;
                if (jxbVar == null) {
                    SparseLongArray sparseLongArray2 = new SparseLongArray();
                    g8d g8dVar3 = (g8d) tLObject;
                    int i8 = 0;
                    while (i8 < g8dVar3.updates.size()) {
                        a2d a2dVar = g8dVar3.updates.get(i8);
                        if (a2dVar instanceof v4d) {
                            v4d v4dVar = (v4d) a2dVar;
                            sparseLongArray2.put(v4dVar.id, v4dVar.random_id);
                            g8dVar3.updates.remove(i8);
                            i8--;
                        }
                        i8++;
                    }
                    hbaVar2.getNotificationCenter().m(ws7.q3, sparseLongArray2);
                    ConcurrentHashMap concurrentHashMap = hbaVar2.getMessagesController().V;
                    long j4 = j;
                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(j4));
                    if (num == null) {
                        num = Integer.valueOf(hbaVar2.getMessagesStorage().W(j4, true));
                        hbaVar2.getMessagesController().V.put(Long.valueOf(j4), num);
                    }
                    Integer num2 = num;
                    ArrayList arrayList10 = new ArrayList();
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < g8dVar3.updates.size()) {
                        a2d a2dVar2 = g8dVar3.updates.get(i9);
                        boolean z4 = a2dVar2 instanceof h5d;
                        long j5 = j4;
                        if (z4 || (a2dVar2 instanceof e5d) || (a2dVar2 instanceof j5d) || (a2dVar2 instanceof e6d)) {
                            int i11 = i7 != 0 ? 1 : 0;
                            g8dVar3.updates.remove(i9);
                            int i12 = i9 - 1;
                            if (z4) {
                                h5d h5dVar = (h5d) a2dVar2;
                                facVar = h5dVar.message;
                                g8dVar = g8dVar3;
                                hbaVar2.getMessagesController().b4(h5dVar.pts, -1, h5dVar.pts_count);
                            } else {
                                g8dVar = g8dVar3;
                                if (a2dVar2 instanceof j5d) {
                                    arrayList5 = arrayList10;
                                    i4 = i11;
                                    facVar2 = ((j5d) a2dVar2).message;
                                    i5 = 1;
                                    if (z && facVar2.date != 2147483646) {
                                        i5 = 0;
                                    }
                                    sq5.S(facVar2);
                                    if (i5 == 0) {
                                        facVar2.unread = num2.intValue() < facVar2.id;
                                    }
                                    if (z2) {
                                        facVar2.out = true;
                                        facVar2.unread = false;
                                        facVar2.media_unread = false;
                                    }
                                    j2 = sparseLongArray2.get(facVar2.id);
                                    if (j2 != 0 || (facVar3 = (fac) bm6Var.f(j2)) == null || (indexOf = arrayList8.indexOf(facVar3)) == -1) {
                                        sparseLongArray = sparseLongArray2;
                                        i6 = i7;
                                        arrayList6 = arrayList9;
                                        j3 = j5;
                                        g8dVar2 = g8dVar;
                                        arrayList7 = arrayList8;
                                        i10 = i10;
                                        i9 = i12;
                                    } else {
                                        z77 z77Var2 = (z77) arrayList9.get(indexOf);
                                        arrayList8.remove(indexOf);
                                        arrayList9.remove(indexOf);
                                        final int i13 = facVar3.id;
                                        final ArrayList arrayList11 = new ArrayList();
                                        arrayList11.add(facVar2);
                                        fac facVar4 = z77Var2.k;
                                        sparseLongArray = sparseLongArray2;
                                        facVar4.post_author = facVar2.post_author;
                                        if ((facVar2.flags & 33554432) != 0) {
                                            facVar4.ttl_period = facVar2.ttl_period;
                                            facVar4.flags |= 33554432;
                                        }
                                        hba hbaVar3 = hbaVar2;
                                        arrayList6 = arrayList9;
                                        g8dVar2 = g8dVar;
                                        int i14 = i7;
                                        arrayList7 = arrayList8;
                                        int i15 = i4;
                                        j3 = j5;
                                        hbaVar3.y0(z77Var2, facVar2, facVar2.id, Collections.singletonList(null), true, -1, facVar2.params);
                                        final int t1 = z77Var2.t1();
                                        facVar3.id = facVar2.id;
                                        int i16 = i10 + 1;
                                        if (i15 != i5) {
                                            hbaVar2 = hbaVar3;
                                            pm.h3(new j9a(hbaVar2, arrayList11, i5, i13, facVar3, i15, facVar2, z77Var, i14, (byte) 0));
                                            i6 = i14;
                                        } else {
                                            hbaVar2 = hbaVar3;
                                            tq3 tq3Var = hbaVar2.getMessagesStorage().a;
                                            final bnc bncVar2 = bncVar;
                                            final fac facVar5 = facVar2;
                                            i6 = i14;
                                            tq3Var.b(new Runnable() { // from class: k9a
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    final hba hbaVar4;
                                                    final int i17 = i6;
                                                    int i18 = i17 != 0 ? 1 : 0;
                                                    final fac facVar6 = facVar5;
                                                    if (z77.r5(facVar6)) {
                                                        i18 = 9;
                                                    } else if (facVar6.quick_reply_shortcut_id != 0 || facVar6.quick_reply_shortcut != null) {
                                                        i18 = 5;
                                                    }
                                                    int i19 = i18;
                                                    hba hbaVar5 = hba.this;
                                                    wi7 messagesStorage = hbaVar5.getMessagesStorage();
                                                    final fac facVar7 = facVar3;
                                                    long j6 = facVar7.random_id;
                                                    long G1 = z77.G1(bncVar2);
                                                    final int i20 = i13;
                                                    messagesStorage.h2(j6, G1, Integer.valueOf(i20), facVar7.id, 0, i17 != 0 ? 1 : 0, facVar6.quick_reply_shortcut_id);
                                                    hbaVar5.getMessagesStorage().p1(arrayList11, true, false, false, 0, false, i19, facVar6.quick_reply_shortcut_id);
                                                    if (z77.s3(facVar7)) {
                                                        long G12 = z77.G1(facVar7.peer_id);
                                                        ArrayList arrayList12 = new ArrayList(1);
                                                        arrayList12.add(Integer.valueOf(facVar7.id));
                                                        hbaVar5.getMessagesStorage().U0(G12, arrayList12, false, false, i19, (int) z77.h2(hbaVar5.currentAccount, facVar7, 0));
                                                        hbaVar5.getMessagesStorage().Y1(G12, -G12, arrayList12, null);
                                                        hbaVar4 = hbaVar5;
                                                        pm.h3(new y8a(hbaVar5, G12, arrayList12, (byte) 2));
                                                    } else {
                                                        hbaVar4 = hbaVar5;
                                                    }
                                                    final long j7 = j3;
                                                    final int i21 = t1;
                                                    pm.h3(new Runnable() { // from class: r9a
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            facVar7.send_state = 0;
                                                            hba hbaVar6 = hba.this;
                                                            cw6 mediaDataController = hbaVar6.getMediaDataController();
                                                            long j8 = j7;
                                                            mediaDataController.y0(j8);
                                                            ws7 notificationCenter = hbaVar6.getNotificationCenter();
                                                            int i22 = i20;
                                                            Integer valueOf = Integer.valueOf(i22);
                                                            fac facVar8 = facVar6;
                                                            Integer valueOf2 = Integer.valueOf(facVar8.id);
                                                            Long valueOf3 = Long.valueOf(j8);
                                                            int i23 = i21;
                                                            Integer valueOf4 = Integer.valueOf(i23);
                                                            int i24 = i17;
                                                            notificationCenter.k(ws7.J, valueOf, valueOf2, facVar8, valueOf3, 0L, valueOf4, Boolean.valueOf(i24 != 0));
                                                            hbaVar6.getNotificationCenter().k(ws7.K, Integer.valueOf(i22), Integer.valueOf(facVar8.id), facVar8, Long.valueOf(j8), 0L, Integer.valueOf(i23), Boolean.valueOf(i24 != 0));
                                                            hbaVar6.c0(i22);
                                                            hbaVar6.h0(i22, i24 != 0);
                                                        }
                                                    });
                                                }
                                            });
                                        }
                                        i9 = i12;
                                        i10 = i16;
                                    }
                                } else if (a2dVar2 instanceof e6d) {
                                    c69.f(hbaVar2.currentAccount).j(a2dVar2, null, 0);
                                    facVar = ((e6d) a2dVar2).message;
                                } else if (a2dVar2 instanceof g5d) {
                                    g5d g5dVar = (g5d) a2dVar2;
                                    facVar = u54.b(g5dVar.message);
                                    arrayList10.add(g5dVar.message);
                                } else {
                                    e5d e5dVar = (e5d) a2dVar2;
                                    facVar = e5dVar.message;
                                    arrayList5 = arrayList10;
                                    i4 = i11;
                                    hbaVar2.getMessagesController().a4(e5dVar.pts, e5dVar.pts_count, facVar.peer_id.channel_id);
                                    facVar2 = facVar;
                                    i5 = 0;
                                    if (z) {
                                        i5 = 0;
                                    }
                                    sq5.S(facVar2);
                                    if (i5 == 0) {
                                    }
                                    if (z2) {
                                    }
                                    j2 = sparseLongArray2.get(facVar2.id);
                                    if (j2 != 0) {
                                    }
                                    sparseLongArray = sparseLongArray2;
                                    i6 = i7;
                                    arrayList6 = arrayList9;
                                    j3 = j5;
                                    g8dVar2 = g8dVar;
                                    arrayList7 = arrayList8;
                                    i10 = i10;
                                    i9 = i12;
                                }
                            }
                            arrayList5 = arrayList10;
                            i4 = i11;
                            facVar2 = facVar;
                            i5 = 0;
                            if (z) {
                            }
                            sq5.S(facVar2);
                            if (i5 == 0) {
                            }
                            if (z2) {
                            }
                            j2 = sparseLongArray2.get(facVar2.id);
                            if (j2 != 0) {
                            }
                            sparseLongArray = sparseLongArray2;
                            i6 = i7;
                            arrayList6 = arrayList9;
                            j3 = j5;
                            g8dVar2 = g8dVar;
                            arrayList7 = arrayList8;
                            i10 = i10;
                            i9 = i12;
                        } else {
                            sparseLongArray = sparseLongArray2;
                            arrayList5 = arrayList10;
                            arrayList6 = arrayList9;
                            j3 = j5;
                            g8dVar2 = g8dVar3;
                            i6 = i7;
                            arrayList7 = arrayList8;
                        }
                        i9++;
                        i7 = i6;
                        g8dVar3 = g8dVar2;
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
                    g8d g8dVar4 = g8dVar3;
                    i2 = i7;
                    if (!arrayList12.isEmpty()) {
                        hbaVar2.getMessagesStorage().l1(arrayList12, true);
                    }
                    if (g8dVar4.updates.isEmpty()) {
                        z3 = false;
                    } else {
                        z3 = false;
                        hbaVar2.getMessagesController().d4(g8dVar4, false);
                    }
                    i3 = 1;
                    hbaVar2.getStatsController().i(a.f(), 1, i17);
                    r5 = z3;
                } else {
                    i2 = i7;
                    r5 = 0;
                    arrayList3 = arrayList8;
                    arrayList4 = arrayList9;
                    i3 = 1;
                    pm.h3(new ft6(hbaVar2, jxbVar, c9eVar2, (byte) 4));
                }
                int i18 = r5;
                while (i18 < arrayList3.size()) {
                    ArrayList arrayList13 = arrayList3;
                    fac facVar6 = (fac) arrayList13.get(i18);
                    hbaVar2.getMessagesStorage().S0(i2 != 0 ? i3 : r5, facVar6);
                    if (jxbVar != null && (str2 = jxbVar.text) != null && str2.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                        l0b.v(hbaVar2.currentAccount, r5);
                        facVar6.errorAllowedPriceStars = l0b.l(c9eVar2);
                        facVar6.errorNewPriceStars = Long.parseLong(jxbVar.text.substring(23)) / c9eVar2.id.size();
                        hbaVar2.getMessagesStorage().e2(z77.E0(facVar6), facVar6);
                    }
                    pm.h3(new l9a(hbaVar2, facVar6, i2, r5));
                    i18++;
                    arrayList3 = arrayList13;
                }
                if (jxbVar == null || (str = jxbVar.text) == null || !str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                    return;
                }
                pm.h3(new cf2(hbaVar2, arrayList4, (byte) 11));
            }
        }, 68);
    }
}
