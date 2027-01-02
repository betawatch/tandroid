// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.a;
import org.telegram.messenger.support.SparseLongArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class u5a implements Runnable {
    public final /* synthetic */ u6a a;
    public final /* synthetic */ h9e b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ xj6 h;
    public final /* synthetic */ ArrayList n;
    public final /* synthetic */ ArrayList r;
    public final /* synthetic */ n57 s;
    public final /* synthetic */ ylc w;

    public /* synthetic */ u5a(int i, long j, xj6 xj6Var, n57 n57Var, u6a u6aVar, ylc ylcVar, h9e h9eVar, ArrayList arrayList, ArrayList arrayList2, boolean z, boolean z2) {
        this.a = u6aVar;
        this.b = h9eVar;
        this.c = j;
        this.d = i;
        this.e = z;
        this.f = z2;
        this.h = xj6Var;
        this.n = arrayList;
        this.r = arrayList2;
        this.s = n57Var;
        this.w = ylcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final u6a u6aVar = this.a;
        ConnectionsManager connectionsManager = u6aVar.getConnectionsManager();
        final int i = this.d;
        final long j = this.c;
        final xj6 xj6Var = this.h;
        final n57 n57Var = this.s;
        final ylc ylcVar = this.w;
        final h9e h9eVar = this.b;
        final ArrayList arrayList = this.n;
        final ArrayList arrayList2 = this.r;
        final boolean z = this.e;
        final boolean z2 = this.f;
        connectionsManager.sendRequest(h9eVar, new RequestDelegate() { // from class: i6a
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
            public final void run(TLObject tLObject, bvb bvbVar) {
                int i2;
                ?? r5;
                ArrayList arrayList3;
                ArrayList arrayList4;
                int i3;
                String str;
                String str2;
                boolean z3;
                k8d k8dVar;
                a9c a9cVar;
                ArrayList arrayList5;
                int i4;
                a9c a9cVar2;
                int i5;
                long j2;
                SparseLongArray sparseLongArray;
                final int i6;
                ArrayList arrayList6;
                final long j3;
                k8d k8dVar2;
                ArrayList arrayList7;
                final a9c a9cVar3;
                int indexOf;
                final u6a u6aVar2 = u6aVar;
                int i7 = i;
                ArrayList arrayList8 = arrayList;
                ArrayList arrayList9 = arrayList2;
                h9e h9eVar2 = h9eVar;
                if (bvbVar == null) {
                    SparseLongArray sparseLongArray2 = new SparseLongArray();
                    k8d k8dVar3 = (k8d) tLObject;
                    int i8 = 0;
                    while (i8 < k8dVar3.updates.size()) {
                        e2d e2dVar = k8dVar3.updates.get(i8);
                        if (e2dVar instanceof z4d) {
                            z4d z4dVar = (z4d) e2dVar;
                            sparseLongArray2.put(z4dVar.id, z4dVar.random_id);
                            k8dVar3.updates.remove(i8);
                            i8--;
                        }
                        i8++;
                    }
                    u6aVar2.getNotificationCenter().m(jq7.q3, sparseLongArray2);
                    ConcurrentHashMap concurrentHashMap = u6aVar2.getMessagesController().V;
                    long j4 = j;
                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(j4));
                    if (num == null) {
                        num = Integer.valueOf(u6aVar2.getMessagesStorage().W(j4, true));
                        u6aVar2.getMessagesController().V.put(Long.valueOf(j4), num);
                    }
                    Integer num2 = num;
                    ArrayList arrayList10 = new ArrayList();
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < k8dVar3.updates.size()) {
                        e2d e2dVar2 = k8dVar3.updates.get(i9);
                        boolean z4 = e2dVar2 instanceof l5d;
                        long j5 = j4;
                        if (z4 || (e2dVar2 instanceof i5d) || (e2dVar2 instanceof n5d) || (e2dVar2 instanceof i6d)) {
                            int i11 = i7 != 0 ? 1 : 0;
                            k8dVar3.updates.remove(i9);
                            int i12 = i9 - 1;
                            if (z4) {
                                l5d l5dVar = (l5d) e2dVar2;
                                a9cVar = l5dVar.message;
                                k8dVar = k8dVar3;
                                u6aVar2.getMessagesController().b4(l5dVar.pts, -1, l5dVar.pts_count);
                            } else {
                                k8dVar = k8dVar3;
                                if (e2dVar2 instanceof n5d) {
                                    arrayList5 = arrayList10;
                                    i4 = i11;
                                    a9cVar2 = ((n5d) e2dVar2).message;
                                    i5 = 1;
                                    if (z && a9cVar2.date != 2147483646) {
                                        i5 = 0;
                                    }
                                    uo5.S(a9cVar2);
                                    if (i5 == 0) {
                                        a9cVar2.unread = num2.intValue() < a9cVar2.id;
                                    }
                                    if (z2) {
                                        a9cVar2.out = true;
                                        a9cVar2.unread = false;
                                        a9cVar2.media_unread = false;
                                    }
                                    j2 = sparseLongArray2.get(a9cVar2.id);
                                    if (j2 != 0 || (a9cVar3 = (a9c) xj6Var.f(j2)) == null || (indexOf = arrayList8.indexOf(a9cVar3)) == -1) {
                                        sparseLongArray = sparseLongArray2;
                                        i6 = i7;
                                        arrayList6 = arrayList9;
                                        j3 = j5;
                                        k8dVar2 = k8dVar;
                                        arrayList7 = arrayList8;
                                        i10 = i10;
                                        i9 = i12;
                                    } else {
                                        n57 n57Var2 = (n57) arrayList9.get(indexOf);
                                        arrayList8.remove(indexOf);
                                        arrayList9.remove(indexOf);
                                        final int i13 = a9cVar3.id;
                                        final ArrayList arrayList11 = new ArrayList();
                                        arrayList11.add(a9cVar2);
                                        a9c a9cVar4 = n57Var2.k;
                                        sparseLongArray = sparseLongArray2;
                                        a9cVar4.post_author = a9cVar2.post_author;
                                        if ((a9cVar2.flags & 33554432) != 0) {
                                            a9cVar4.ttl_period = a9cVar2.ttl_period;
                                            a9cVar4.flags |= 33554432;
                                        }
                                        u6a u6aVar3 = u6aVar2;
                                        arrayList6 = arrayList9;
                                        k8dVar2 = k8dVar;
                                        int i14 = i7;
                                        arrayList7 = arrayList8;
                                        int i15 = i4;
                                        j3 = j5;
                                        u6aVar3.y0(n57Var2, a9cVar2, a9cVar2.id, Collections.singletonList(null), true, -1, a9cVar2.params);
                                        final int t1 = n57Var2.t1();
                                        a9cVar3.id = a9cVar2.id;
                                        int i16 = i10 + 1;
                                        if (i15 != i5) {
                                            u6aVar2 = u6aVar3;
                                            pm.h3(new x4a(u6aVar2, arrayList11, i5, i13, a9cVar3, i15, a9cVar2, n57Var, i14, (byte) 0));
                                            i6 = i14;
                                        } else {
                                            u6aVar2 = u6aVar3;
                                            kp3 kp3Var = u6aVar2.getMessagesStorage().a;
                                            final ylc ylcVar2 = ylcVar;
                                            final a9c a9cVar5 = a9cVar2;
                                            i6 = i14;
                                            kp3Var.b(new Runnable() { // from class: y4a
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    final u6a u6aVar4;
                                                    final int i17 = i6;
                                                    int i18 = i17 != 0 ? 1 : 0;
                                                    final a9c a9cVar6 = a9cVar5;
                                                    if (n57.r5(a9cVar6)) {
                                                        i18 = 9;
                                                    } else if (a9cVar6.quick_reply_shortcut_id != 0 || a9cVar6.quick_reply_shortcut != null) {
                                                        i18 = 5;
                                                    }
                                                    int i19 = i18;
                                                    u6a u6aVar5 = u6a.this;
                                                    hg7 messagesStorage = u6aVar5.getMessagesStorage();
                                                    final a9c a9cVar7 = a9cVar3;
                                                    long j6 = a9cVar7.random_id;
                                                    long G1 = n57.G1(ylcVar2);
                                                    final int i20 = i13;
                                                    messagesStorage.h2(j6, G1, Integer.valueOf(i20), a9cVar7.id, 0, i17 != 0 ? 1 : 0, a9cVar6.quick_reply_shortcut_id);
                                                    u6aVar5.getMessagesStorage().p1(arrayList11, true, false, false, 0, false, i19, a9cVar6.quick_reply_shortcut_id);
                                                    if (n57.s3(a9cVar7)) {
                                                        long G12 = n57.G1(a9cVar7.peer_id);
                                                        ArrayList arrayList12 = new ArrayList(1);
                                                        arrayList12.add(Integer.valueOf(a9cVar7.id));
                                                        u6aVar5.getMessagesStorage().U0(G12, arrayList12, false, false, i19, (int) n57.h2(u6aVar5.currentAccount, a9cVar7, 0));
                                                        u6aVar5.getMessagesStorage().Y1(G12, -G12, arrayList12, null);
                                                        u6aVar4 = u6aVar5;
                                                        pm.h3(new m4a(u6aVar5, G12, arrayList12, (byte) 2));
                                                    } else {
                                                        u6aVar4 = u6aVar5;
                                                    }
                                                    final long j7 = j3;
                                                    final int i21 = t1;
                                                    pm.h3(new Runnable() { // from class: f5a
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            a9cVar7.send_state = 0;
                                                            u6a u6aVar6 = u6a.this;
                                                            ut6 mediaDataController = u6aVar6.getMediaDataController();
                                                            long j8 = j7;
                                                            mediaDataController.y0(j8);
                                                            jq7 notificationCenter = u6aVar6.getNotificationCenter();
                                                            int i22 = i20;
                                                            Integer valueOf = Integer.valueOf(i22);
                                                            a9c a9cVar8 = a9cVar6;
                                                            Integer valueOf2 = Integer.valueOf(a9cVar8.id);
                                                            Long valueOf3 = Long.valueOf(j8);
                                                            int i23 = i21;
                                                            Integer valueOf4 = Integer.valueOf(i23);
                                                            int i24 = i17;
                                                            notificationCenter.k(jq7.J, valueOf, valueOf2, a9cVar8, valueOf3, 0L, valueOf4, Boolean.valueOf(i24 != 0));
                                                            u6aVar6.getNotificationCenter().k(jq7.K, Integer.valueOf(i22), Integer.valueOf(a9cVar8.id), a9cVar8, Long.valueOf(j8), 0L, Integer.valueOf(i23), Boolean.valueOf(i24 != 0));
                                                            u6aVar6.c0(i22);
                                                            u6aVar6.h0(i22, i24 != 0);
                                                        }
                                                    });
                                                }
                                            });
                                        }
                                        i9 = i12;
                                        i10 = i16;
                                    }
                                } else if (e2dVar2 instanceof i6d) {
                                    p29.f(u6aVar2.currentAccount).j(e2dVar2, null, 0);
                                    a9cVar = ((i6d) e2dVar2).message;
                                } else if (e2dVar2 instanceof k5d) {
                                    k5d k5dVar = (k5d) e2dVar2;
                                    a9cVar = d44.b(k5dVar.message);
                                    arrayList10.add(k5dVar.message);
                                } else {
                                    i5d i5dVar = (i5d) e2dVar2;
                                    a9cVar = i5dVar.message;
                                    arrayList5 = arrayList10;
                                    i4 = i11;
                                    u6aVar2.getMessagesController().a4(i5dVar.pts, i5dVar.pts_count, a9cVar.peer_id.channel_id);
                                    a9cVar2 = a9cVar;
                                    i5 = 0;
                                    if (z) {
                                        i5 = 0;
                                    }
                                    uo5.S(a9cVar2);
                                    if (i5 == 0) {
                                    }
                                    if (z2) {
                                    }
                                    j2 = sparseLongArray2.get(a9cVar2.id);
                                    if (j2 != 0) {
                                    }
                                    sparseLongArray = sparseLongArray2;
                                    i6 = i7;
                                    arrayList6 = arrayList9;
                                    j3 = j5;
                                    k8dVar2 = k8dVar;
                                    arrayList7 = arrayList8;
                                    i10 = i10;
                                    i9 = i12;
                                }
                            }
                            arrayList5 = arrayList10;
                            i4 = i11;
                            a9cVar2 = a9cVar;
                            i5 = 0;
                            if (z) {
                            }
                            uo5.S(a9cVar2);
                            if (i5 == 0) {
                            }
                            if (z2) {
                            }
                            j2 = sparseLongArray2.get(a9cVar2.id);
                            if (j2 != 0) {
                            }
                            sparseLongArray = sparseLongArray2;
                            i6 = i7;
                            arrayList6 = arrayList9;
                            j3 = j5;
                            k8dVar2 = k8dVar;
                            arrayList7 = arrayList8;
                            i10 = i10;
                            i9 = i12;
                        } else {
                            sparseLongArray = sparseLongArray2;
                            arrayList5 = arrayList10;
                            arrayList6 = arrayList9;
                            j3 = j5;
                            k8dVar2 = k8dVar3;
                            i6 = i7;
                            arrayList7 = arrayList8;
                        }
                        i9++;
                        i7 = i6;
                        k8dVar3 = k8dVar2;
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
                    k8d k8dVar4 = k8dVar3;
                    i2 = i7;
                    if (!arrayList12.isEmpty()) {
                        u6aVar2.getMessagesStorage().l1(arrayList12, true);
                    }
                    if (k8dVar4.updates.isEmpty()) {
                        z3 = false;
                    } else {
                        z3 = false;
                        u6aVar2.getMessagesController().d4(k8dVar4, false);
                    }
                    i3 = 1;
                    u6aVar2.getStatsController().i(a.f(), 1, i17);
                    r5 = z3;
                } else {
                    i2 = i7;
                    r5 = 0;
                    arrayList3 = arrayList8;
                    arrayList4 = arrayList9;
                    i3 = 1;
                    pm.h3(new ar6(u6aVar2, bvbVar, h9eVar2, (byte) 4));
                }
                int i18 = r5;
                while (i18 < arrayList3.size()) {
                    ArrayList arrayList13 = arrayList3;
                    a9c a9cVar6 = (a9c) arrayList13.get(i18);
                    u6aVar2.getMessagesStorage().S0(i2 != 0 ? i3 : r5, a9cVar6);
                    if (bvbVar != null && (str2 = bvbVar.text) != null && str2.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                        nva.v(u6aVar2.currentAccount, r5);
                        a9cVar6.errorAllowedPriceStars = nva.l(h9eVar2);
                        a9cVar6.errorNewPriceStars = Long.parseLong(bvbVar.text.substring(23)) / h9eVar2.id.size();
                        u6aVar2.getMessagesStorage().e2(n57.E0(a9cVar6), a9cVar6);
                    }
                    pm.h3(new z4a(u6aVar2, a9cVar6, i2, r5));
                    i18++;
                    arrayList3 = arrayList13;
                }
                if (bvbVar == null || (str = bvbVar.text) == null || !str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                    return;
                }
                pm.h3(new he2(u6aVar2, arrayList4, (byte) 11));
            }
        }, 68);
    }
}
