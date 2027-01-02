// default package

import android.graphics.Typeface;
import android.util.SparseArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class hb7 implements Runnable {
    public final /* synthetic */ rd7 a;
    public final /* synthetic */ lmd b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ lmd d;
    public final /* synthetic */ byte e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ ArrayList h;
    public final /* synthetic */ ArrayList n;
    public final /* synthetic */ Runnable r;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hb7(rd7 rd7Var, lmd lmdVar, ArrayList arrayList, lmd lmdVar2, int i, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, Runnable runnable) {
        this.a = rd7Var;
        this.b = lmdVar;
        this.c = arrayList;
        this.d = lmdVar2;
        this.e = i;
        this.f = arrayList2;
        this.h = arrayList3;
        this.n = arrayList4;
        this.r = runnable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b7, code lost:
    
        if (r10 != (-r5.id)) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d5, code lost:
    
        r6 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d3, code lost:
    
        if (r5.migrated_to != null) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fe  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        lmd lmdVar;
        SparseArray sparseArray;
        w8d w8dVar;
        int i;
        jlb jlbVar;
        Integer num;
        Integer num2;
        ArrayList arrayList;
        a9c a9cVar;
        int i2;
        ArrayList arrayList2;
        int i3;
        ArrayList arrayList3;
        long E0;
        final rd7 rd7Var = this.a;
        ConcurrentHashMap concurrentHashMap = rd7Var.V;
        ConcurrentHashMap concurrentHashMap2 = rd7Var.U;
        final xj6 xj6Var = new xj6();
        final xj6 xj6Var2 = new xj6();
        xj6 xj6Var3 = new xj6();
        xj6 xj6Var4 = new xj6();
        Integer num3 = 0;
        int i4 = 0;
        while (true) {
            lmdVar = this.b;
            if (i4 >= lmdVar.users.size()) {
                break;
            }
            w8d w8dVar2 = lmdVar.users.get(i4);
            xj6Var3.k(w8dVar2.id, w8dVar2);
            i4++;
        }
        for (int i5 = 0; i5 < lmdVar.chats.size(); i5++) {
            jlb jlbVar2 = lmdVar.chats.get(i5);
            xj6Var4.k(jlbVar2.id, jlbVar2);
        }
        ArrayList arrayList4 = this.c;
        if (arrayList4 != null) {
            sparseArray = new SparseArray();
            int size = arrayList4.size();
            for (int i6 = 0; i6 < size; i6++) {
                eub eubVar = (eub) arrayList4.get(i6);
                sparseArray.put(eubVar.id, eubVar);
            }
        } else {
            sparseArray = null;
        }
        SparseArray sparseArray2 = sparseArray;
        ArrayList arrayList5 = new ArrayList();
        int i7 = 0;
        while (i7 < lmdVar.messages.size()) {
            a9c a9cVar2 = lmdVar.messages.get(i7);
            ylc ylcVar = a9cVar2.peer_id;
            Integer num4 = num3;
            ArrayList arrayList6 = arrayList4;
            long j = ylcVar.channel_id;
            if (j != 0) {
                jlb jlbVar3 = (jlb) xj6Var4.f(j);
                if (jlbVar3 == null || !jlbVar3.left) {
                    arrayList2 = arrayList5;
                    i3 = i7;
                } else {
                    arrayList3 = arrayList5;
                    i3 = i7;
                    long j2 = rd7Var.x2;
                    if (j2 != 0) {
                        arrayList2 = arrayList3;
                    }
                }
                arrayList3 = arrayList2;
                n57 n57Var = new n57(rd7Var.currentAccount, a9cVar2, xj6Var3, xj6Var4, false, false);
                arrayList3.add(n57Var);
                E0 = n57.E0(n57Var.k);
                if (xj6Var2.d(E0)) {
                    ArrayList arrayList7 = new ArrayList(1);
                    arrayList7.add(n57Var);
                    xj6Var2.k(E0, arrayList7);
                } else {
                    ((ArrayList) xj6Var2.f(E0)).add(n57Var);
                }
            } else {
                arrayList2 = arrayList5;
                i3 = i7;
                long j3 = ylcVar.chat_id;
                if (j3 != 0) {
                    jlb jlbVar4 = (jlb) xj6Var4.f(j3);
                    if (jlbVar4 != null) {
                    }
                }
                arrayList3 = arrayList2;
                n57 n57Var2 = new n57(rd7Var.currentAccount, a9cVar2, xj6Var3, xj6Var4, false, false);
                arrayList3.add(n57Var2);
                E0 = n57.E0(n57Var2.k);
                if (xj6Var2.d(E0)) {
                }
            }
            i7 = i3 + 1;
            arrayList5 = arrayList3;
            num3 = num4;
            arrayList4 = arrayList6;
        }
        Integer num5 = num3;
        final ArrayList arrayList8 = arrayList4;
        for (int i8 = 0; i8 < lmdVar.dialogs.size(); i8 = i + 1) {
            krb krbVar = lmdVar.dialogs.get(i8);
            pth.w(krbVar);
            long j4 = krbVar.id;
            if (j4 == 0 || (pth.B(j4) && sparseArray2 != null && sparseArray2.get((int) (krbVar.id & 4294967295L)) == null)) {
                i = i8;
            } else {
                long j5 = rd7Var.x2;
                if (j5 != 0) {
                    i = i8;
                    if (j5 == krbVar.id) {
                        rd7Var.v2 = krbVar;
                    }
                } else {
                    i = i8;
                }
                if (krbVar.last_message_date == 0 && (arrayList = (ArrayList) xj6Var2.f(krbVar.id)) != null) {
                    int i9 = TLObject.FLAG_31;
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        n57 n57Var3 = (n57) arrayList.get(i10);
                        if (n57Var3 != null && (a9cVar = n57Var3.k) != null && i9 < (i2 = a9cVar.date)) {
                            i9 = i2;
                        }
                    }
                    if (i9 > Integer.MIN_VALUE) {
                        krbVar.last_message_date = i9;
                    }
                }
                boolean x = pth.x(krbVar);
                long j6 = krbVar.id;
                if (x) {
                    jlb jlbVar5 = (jlb) xj6Var4.f(-j6);
                    if (jlbVar5 != null && jlbVar5.left) {
                        long j7 = rd7Var.x2;
                        if (j7 != 0) {
                            if (j7 != krbVar.id) {
                            }
                        }
                    }
                    rd7Var.U0.put(-krbVar.id, krbVar.pts);
                    xj6Var.k(krbVar.id, krbVar);
                    num = (Integer) concurrentHashMap2.get(Long.valueOf(krbVar.id));
                    if (num == null) {
                        num = num5;
                    }
                    concurrentHashMap2.put(Long.valueOf(krbVar.id), Integer.valueOf(Math.max(num.intValue(), krbVar.read_inbox_max_id)));
                    num2 = (Integer) concurrentHashMap.get(Long.valueOf(krbVar.id));
                    if (num2 == null) {
                        num2 = num5;
                    }
                    concurrentHashMap.put(Long.valueOf(krbVar.id), Integer.valueOf(Math.max(num2.intValue(), krbVar.read_outbox_max_id)));
                } else {
                    if (j6 < 0 && (jlbVar = (jlb) xj6Var4.f(-j6)) != null && jlbVar.migrated_to != null) {
                    }
                    xj6Var.k(krbVar.id, krbVar);
                    num = (Integer) concurrentHashMap2.get(Long.valueOf(krbVar.id));
                    if (num == null) {
                    }
                    concurrentHashMap2.put(Long.valueOf(krbVar.id), Integer.valueOf(Math.max(num.intValue(), krbVar.read_inbox_max_id)));
                    num2 = (Integer) concurrentHashMap.get(Long.valueOf(krbVar.id));
                    if (num2 == null) {
                    }
                    concurrentHashMap.put(Long.valueOf(krbVar.id), Integer.valueOf(Math.max(num2.intValue(), krbVar.read_outbox_max_id)));
                }
            }
        }
        final lmd lmdVar2 = this.d;
        if (lmdVar2 != null && !lmdVar2.dialogs.isEmpty()) {
            uo5.T(lmdVar2.messages);
            for (int i11 = 0; i11 < lmdVar2.messages.size(); i11++) {
                a9c a9cVar3 = lmdVar2.messages.get(i11);
                b9c b9cVar = a9cVar3.action;
                if ((b9cVar instanceof r9c) && (w8dVar = (w8d) xj6Var3.f(b9cVar.user_id)) != null && w8dVar.bot) {
                    a9cVar3.reply_markup = new wqc();
                    a9cVar3.flags |= 64;
                }
                b9c b9cVar2 = a9cVar3.action;
                if ((b9cVar2 instanceof z9c) || (b9cVar2 instanceof j9c)) {
                    a9cVar3.unread = false;
                    a9cVar3.media_unread = false;
                } else {
                    ConcurrentHashMap concurrentHashMap3 = a9cVar3.out ? concurrentHashMap : concurrentHashMap2;
                    Integer num6 = (Integer) concurrentHashMap3.get(Long.valueOf(a9cVar3.dialog_id));
                    if (num6 == null) {
                        num6 = Integer.valueOf(rd7Var.getMessagesStorage().W(a9cVar3.dialog_id, a9cVar3.out));
                        concurrentHashMap3.put(Long.valueOf(a9cVar3.dialog_id), num6);
                    }
                    a9cVar3.unread = num6.intValue() < a9cVar3.id;
                }
            }
            rd7Var.getMessagesStorage().j1(lmdVar2, 0);
        }
        final byte b = this.e;
        final ArrayList arrayList9 = this.f;
        final ArrayList arrayList10 = this.h;
        final ArrayList arrayList11 = this.n;
        final Runnable runnable = this.r;
        pm.h3(new Runnable() { // from class: wb7
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v4 */
            @Override // java.lang.Runnable
            public final void run() {
                rd7 rd7Var2;
                byte b2;
                int i12;
                lmd lmdVar3;
                byte b3;
                rd7 rd7Var3;
                int i13;
                rd7 rd7Var4;
                wb7 wb7Var = this;
                rd7 rd7Var5 = rd7.this;
                ArrayList arrayList12 = rd7Var5.y;
                fcf fcfVar = rd7Var5.o4;
                SparseArray sparseArray3 = rd7Var5.O0;
                xj6 xj6Var5 = rd7Var5.X;
                xj6 xj6Var6 = rd7Var5.Y;
                SparseArray sparseArray4 = rd7Var5.a0;
                xj6 xj6Var7 = rd7Var5.W;
                byte b4 = b;
                boolean z = true;
                if (b4 != 2) {
                    rd7Var5.L0 = arrayList9;
                    sparseArray3.clear();
                    int size2 = rd7Var5.L0.size();
                    for (int i14 = 0; i14 < size2; i14++) {
                        xc7 xc7Var = (xc7) rd7Var5.L0.get(i14);
                        sparseArray3.put(xc7Var.a, xc7Var);
                    }
                    Iterator it = rd7Var5.u4.iterator();
                    boolean z2 = false;
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        if (intValue != 0 && sparseArray3.get(intValue) == null) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        rd7Var5.P4();
                    }
                    Collections.sort(rd7Var5.L0, new ia6((byte) 26));
                    rd7Var5.o4(arrayList10, true);
                    rd7Var5.h4(arrayList11, true);
                    rd7Var5.Q0 = true;
                    rd7Var5.getNotificationCenter().k(jq7.P2, new Object[0]);
                    if (b4 == 0) {
                        rd7Var5.n3(false, null);
                    }
                    lmd lmdVar4 = lmdVar2;
                    if (lmdVar4 != null && !lmdVar4.dialogs.isEmpty()) {
                        rd7Var5.n(lmdVar4.dialogs);
                    }
                    ArrayList arrayList13 = arrayList8;
                    if (arrayList13 != null) {
                        int i15 = 0;
                        while (i15 < arrayList13.size()) {
                            eub eubVar2 = (eub) arrayList13.get(i15);
                            if (eubVar2 instanceof fub) {
                                int i16 = eubVar2.layer;
                                Typeface typeface = pm.a;
                                if ((i16 & 65535) < 151) {
                                    rd7Var5.getSecretChatHelper().w(eubVar2, null);
                                }
                                z = true;
                            }
                            rd7Var5.k4(eubVar2, z);
                            i15++;
                            z = true;
                        }
                    }
                    int i17 = 0;
                    while (true) {
                        xj6 xj6Var8 = xj6Var;
                        if (i17 >= xj6Var8.m()) {
                            break;
                        }
                        long j8 = xj6Var8.j(i17);
                        krb krbVar2 = (krb) xj6Var8.n(i17);
                        krb krbVar3 = (krb) xj6Var7.f(j8);
                        if (lmdVar4 == null || !lmdVar4.dialogs.contains(krbVar2)) {
                            lmdVar3 = lmdVar4;
                            b3 = b4;
                        } else {
                            lmdVar3 = lmdVar4;
                            b3 = b4;
                            rd7Var5.getMediaDataController().D1(krbVar2.id, 0L, krbVar2.draft);
                            if (krbVar2.draft instanceof zsb) {
                                rd7Var5.getMediaDataController().V1(krbVar2.id, 0L, krbVar2.draft, null, false);
                            }
                            if (krbVar3 != null) {
                                krbVar3.notify_settings = krbVar2.notify_settings;
                            }
                        }
                        ArrayList arrayList14 = (ArrayList) xj6Var2.f(krbVar2.id);
                        if (krbVar3 == null) {
                            xj6Var7.k(j8, krbVar2);
                            xj6Var5.k(j8, arrayList14);
                            if (arrayList14 != null) {
                                for (int i18 = 0; i18 < arrayList14.size(); i18++) {
                                    n57 n57Var4 = (n57) arrayList14.get(i18);
                                    if (n57Var4 != null && n57Var4.k.peer_id.channel_id == 0) {
                                        sparseArray4.put(n57Var4.j1(), n57Var4);
                                        long j9 = n57Var4.k.random_id;
                                        if (j9 != 0) {
                                            xj6Var6.k(j9, n57Var4);
                                        }
                                    }
                                }
                            }
                            fcfVar.f(j8);
                            rd7Var3 = rd7Var5;
                            i13 = i17;
                        } else {
                            krbVar3.pinned = krbVar2.pinned;
                            krbVar3.pinnedNum = krbVar2.pinnedNum;
                            ArrayList arrayList15 = (ArrayList) xj6Var5.f(j8);
                            int i19 = 0;
                            while (arrayList15 != null) {
                                i13 = i17;
                                if (i19 < arrayList15.size()) {
                                    if (arrayList15.get(i19) == null || !((n57) arrayList15.get(i19)).Z) {
                                        i19++;
                                        i17 = i13;
                                    }
                                } else if (krbVar3.top_message <= 0) {
                                    xj6Var7.k(j8, krbVar2);
                                    xj6Var5.k(j8, arrayList14);
                                    int i20 = 0;
                                    while (i20 < arrayList15.size()) {
                                        n57 n57Var5 = (n57) arrayList15.get(i20);
                                        if (n57Var5 == null) {
                                            rd7Var4 = rd7Var5;
                                        } else {
                                            rd7Var4 = rd7Var5;
                                            if (n57Var5.k.peer_id.channel_id == 0) {
                                                sparseArray4.remove(n57Var5.j1());
                                            }
                                            long j10 = n57Var5.k.random_id;
                                            if (j10 != 0) {
                                                xj6Var6.l(j10);
                                            }
                                        }
                                        i20++;
                                        rd7Var5 = rd7Var4;
                                    }
                                    rd7Var3 = rd7Var5;
                                    if (arrayList14 != null) {
                                        for (int i21 = 0; i21 < arrayList14.size(); i21++) {
                                            n57 n57Var6 = (n57) arrayList14.get(i21);
                                            if (n57Var6 != null && n57Var6.k.peer_id.channel_id == 0) {
                                                int i22 = 0;
                                                while (true) {
                                                    if (i22 >= arrayList15.size()) {
                                                        break;
                                                    }
                                                    n57 n57Var7 = (n57) arrayList15.get(i22);
                                                    if (n57Var7 != null && n57Var7.j1() == n57Var6.j1()) {
                                                        n57Var6.Z = n57Var7.Z;
                                                        break;
                                                    }
                                                    i22++;
                                                }
                                                sparseArray4.put(n57Var6.j1(), n57Var6);
                                                long j11 = n57Var6.k.random_id;
                                                if (j11 != 0) {
                                                    xj6Var6.k(j11, n57Var6);
                                                }
                                            }
                                        }
                                    }
                                    fcfVar.f(j8);
                                }
                                rd7Var3 = rd7Var5;
                                break;
                            }
                            rd7Var3 = rd7Var5;
                            i13 = i17;
                            if (krbVar2.top_message < krbVar3.top_message) {
                                if ((arrayList15 == null) == (arrayList14 == null)) {
                                    if (arrayList15 != null) {
                                        if (arrayList14 != null) {
                                            if (arrayList15.size() == arrayList14.size()) {
                                            }
                                        }
                                    }
                                }
                            }
                            xj6Var7.k(j8, krbVar2);
                            xj6Var5.k(j8, arrayList14);
                            if (arrayList15 != null) {
                                for (int i23 = 0; i23 < arrayList15.size(); i23++) {
                                    n57 n57Var8 = (n57) arrayList15.get(i23);
                                    if (n57Var8 != null) {
                                        if (n57Var8.k.peer_id.channel_id == 0) {
                                            sparseArray4.remove(n57Var8.j1());
                                        }
                                        long j12 = n57Var8.k.random_id;
                                        if (j12 != 0) {
                                            xj6Var6.l(j12);
                                        }
                                    }
                                }
                            }
                            if (arrayList14 != null) {
                                for (int i24 = 0; i24 < arrayList14.size(); i24++) {
                                    n57 n57Var9 = (n57) arrayList14.get(i24);
                                    if (n57Var9 != null && n57Var9.k.peer_id.channel_id == 0) {
                                        int i25 = 0;
                                        while (true) {
                                            if (arrayList15 == null || i25 >= arrayList15.size()) {
                                                break;
                                            }
                                            n57 n57Var10 = (n57) arrayList15.get(i25);
                                            if (n57Var10 != null && n57Var10.j1() == n57Var9.j1()) {
                                                n57Var9.Z = n57Var10.Z;
                                                break;
                                            }
                                            i25++;
                                        }
                                        sparseArray4.put(n57Var9.j1(), n57Var9);
                                        long j13 = n57Var9.k.random_id;
                                        if (j13 != 0) {
                                            xj6Var6.k(j13, n57Var9);
                                        }
                                    }
                                }
                            }
                            fcfVar.f(j8);
                        }
                        i17 = i13 + 1;
                        wb7Var = this;
                        rd7Var5 = rd7Var3;
                        lmdVar4 = lmdVar3;
                        b4 = b3;
                    }
                    rd7 rd7Var6 = rd7Var5;
                    b2 = b4;
                    arrayList12.clear();
                    int m = xj6Var7.m();
                    int i26 = 0;
                    while (i26 < m) {
                        krb krbVar4 = (krb) xj6Var7.n(i26);
                        rd7 rd7Var7 = rd7Var6;
                        if (rd7Var7.z0.h(krbVar4.id) < 0) {
                            arrayList12.add(krbVar4);
                        }
                        i26++;
                        rd7Var6 = rd7Var7;
                    }
                    rd7Var2 = rd7Var6;
                    rd7Var2.m5(null);
                    i12 = 0;
                    rd7Var2.getNotificationCenter().k(jq7.r, new Object[0]);
                } else {
                    rd7Var2 = rd7Var5;
                    b2 = b4;
                    i12 = 0;
                }
                if (b2 != 0) {
                    rd7Var2.getUserConfig().T = true;
                    rd7Var2.getUserConfig().u(i12);
                    rd7Var2.getNotificationCenter().k(jq7.S2, new Object[i12]);
                }
                rd7Var2.t3();
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }
}
