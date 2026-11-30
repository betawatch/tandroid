// default package

import android.text.Spannable;
import android.util.SparseArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class mk2 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ mk2(vk2 vk2Var, long j, sk2 sk2Var, int i, int i2, boolean z, wn4 wn4Var) {
        this.f = vk2Var;
        this.d = j;
        this.h = sk2Var;
        this.c = i;
        this.e = i2;
        this.b = z;
        this.n = wn4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:196:0x0198, code lost:
    
        if (r5 == 0) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0191, code lost:
    
        if (java.lang.Math.abs((java.lang.System.currentTimeMillis() / 1000) - r10) < 3600) goto L103;
     */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03a4 A[Catch: all -> 0x03c6, TryCatch #1 {, blocks: (B:200:0x0349, B:202:0x0353, B:204:0x035f, B:206:0x0367, B:209:0x0370, B:211:0x0376, B:213:0x0382, B:219:0x038c, B:220:0x0393, B:222:0x03a4, B:224:0x03ad, B:226:0x03b4, B:227:0x03c0, B:231:0x03c2), top: B:199:0x0349 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03b4 A[Catch: all -> 0x03c6, TryCatch #1 {, blocks: (B:200:0x0349, B:202:0x0353, B:204:0x035f, B:206:0x0367, B:209:0x0370, B:211:0x0376, B:213:0x0382, B:219:0x038c, B:220:0x0393, B:222:0x03a4, B:224:0x03ad, B:226:0x03b4, B:227:0x03c0, B:231:0x03c2), top: B:199:0x0349 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        qu6 qu6Var;
        ArrayList arrayList;
        int i2;
        final qu6 qu6Var2;
        int i3;
        int i4;
        boolean z2;
        int i5;
        qu6 qu6Var3;
        int i6;
        String str;
        ArrayList arrayList2;
        qu6 qu6Var4;
        long j;
        boolean z3;
        long j2;
        SparseArray sparseArray;
        int i7;
        LongSparseIntArray longSparseIntArray;
        long j3;
        switch (this.a) {
            case 0:
                vk2 vk2Var = (vk2) this.f;
                long j4 = this.d;
                sk2 sk2Var = (sk2) this.h;
                int i8 = this.c;
                int i9 = this.e;
                boolean z4 = this.b;
                wn4 wn4Var = (wn4) this.n;
                synchronized (wk2.d) {
                    Spannable spannable = (Spannable) vk2Var.a.get();
                    if (spannable == null || vk2Var.b.get(Long.valueOf(j4)) != sk2Var) {
                        return;
                    }
                    String str2 = sk2Var.a;
                    if (i9 <= spannable.length() && i9 - i8 == str2.length()) {
                        for (int i10 = 0; i10 < str2.length(); i10++) {
                            if (spannable.charAt(i8 + i10) == str2.charAt(i10)) {
                            }
                        }
                        z = true;
                        if (z && !z4) {
                            wk2.a(spannable, i8, i9, (o46) wn4Var.b);
                        }
                        vk2Var.b.remove(Long.valueOf(j4));
                        if (vk2Var.b.isEmpty()) {
                            wk2.e.remove(vk2Var);
                            if (spannable instanceof qk2) {
                                ((qk2) spannable).a = true;
                            }
                        }
                        if (z) {
                            lq7.e().k(lq7.l4, new Object[0]);
                        }
                        return;
                    }
                    z = false;
                    if (z) {
                        wk2.a(spannable, i8, i9, (o46) wn4Var.b);
                    }
                    vk2Var.b.remove(Long.valueOf(j4));
                    if (vk2Var.b.isEmpty()) {
                    }
                    if (z) {
                    }
                    return;
                }
            case 1:
                qu6 qu6Var5 = (qu6) this.f;
                boolean z5 = this.b;
                ArrayList arrayList3 = (ArrayList) this.h;
                int i11 = this.c;
                final long j5 = this.d;
                int i12 = this.e;
                final Runnable runnable = (Runnable) this.n;
                if (z5) {
                    if (arrayList3 != null) {
                        boolean z6 = g11.a;
                        break;
                    }
                    i = i12;
                    qu6Var = qu6Var5;
                    hl.e3(new aa7((Object) qu6Var, (Object) arrayList3, j5, i, (byte) 8), (arrayList3 != null || z5) ? 0L : 1000L);
                    if (arrayList3 == null) {
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                } else {
                    if (arrayList3 == null) {
                        break;
                    }
                    i = i12;
                    qu6Var = qu6Var5;
                }
                if (arrayList3 == null) {
                    if (z5) {
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    } else {
                        hl.d3(new at((Object) qu6Var, i, i11, (byte) 11));
                        qu6Var.N1(i, i11, 0L, null);
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                }
                int i13 = i;
                try {
                    ArrayList arrayList4 = new ArrayList();
                    final ik6 ik6Var = new ik6();
                    final HashMap hashMap = new HashMap();
                    final ik6 ik6Var2 = new ik6();
                    final ik6 ik6Var3 = new ik6();
                    final HashMap hashMap2 = new HashMap();
                    int i14 = 0;
                    while (i14 < arrayList3.size()) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList3.get(i14);
                        if (tL_messages_stickerSet != null) {
                            i4 = i13;
                            z2 = z5;
                            i5 = i14;
                            if (qu6Var.U.h(tL_messages_stickerSet.set.id) < 0) {
                                arrayList4.add(tL_messages_stickerSet);
                                ik6Var.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
                                hashMap.put(tL_messages_stickerSet.set.short_name, tL_messages_stickerSet);
                                int i15 = 0;
                                while (i15 < tL_messages_stickerSet.documents.size()) {
                                    TLRPC.Document document = tL_messages_stickerSet.documents.get(i15);
                                    if (document == null || (document instanceof TLRPC.TL_documentEmpty)) {
                                        qu6Var4 = qu6Var;
                                    } else {
                                        qu6Var4 = qu6Var;
                                        ik6Var3.k(document.id, document);
                                    }
                                    i15++;
                                    qu6Var = qu6Var4;
                                }
                                qu6Var3 = qu6Var;
                                if (!tL_messages_stickerSet.set.archived) {
                                    int i16 = 0;
                                    while (i16 < tL_messages_stickerSet.packs.size()) {
                                        TLRPC.TL_stickerPack tL_stickerPack = tL_messages_stickerSet.packs.get(i16);
                                        if (tL_stickerPack == null || (str = tL_stickerPack.emoticon) == null) {
                                            i6 = i16;
                                        } else {
                                            i6 = i16;
                                            String replace = str.replace("️", "");
                                            tL_stickerPack.emoticon = replace;
                                            ArrayList arrayList5 = (ArrayList) hashMap2.get(replace);
                                            if (arrayList5 == null) {
                                                arrayList5 = new ArrayList();
                                                hashMap2.put(tL_stickerPack.emoticon, arrayList5);
                                            }
                                            int i17 = 0;
                                            while (i17 < tL_stickerPack.documents.size()) {
                                                Long l = tL_stickerPack.documents.get(i17);
                                                int i18 = i17;
                                                if (ik6Var2.h(l.longValue()) < 0) {
                                                    arrayList2 = arrayList3;
                                                    ik6Var2.k(l.longValue(), tL_stickerPack.emoticon);
                                                } else {
                                                    arrayList2 = arrayList3;
                                                }
                                                TLRPC.Document document2 = (TLRPC.Document) ik6Var3.f(l.longValue());
                                                if (document2 != null) {
                                                    arrayList5.add(document2);
                                                }
                                                i17 = i18 + 1;
                                                arrayList3 = arrayList2;
                                            }
                                        }
                                        i16 = i6 + 1;
                                        arrayList3 = arrayList3;
                                    }
                                }
                                i14 = i5 + 1;
                                i13 = i4;
                                z5 = z2;
                                qu6Var = qu6Var3;
                                arrayList3 = arrayList3;
                            }
                        } else {
                            i4 = i13;
                            z2 = z5;
                            i5 = i14;
                        }
                        qu6Var3 = qu6Var;
                        i14 = i5 + 1;
                        i13 = i4;
                        z5 = z2;
                        qu6Var = qu6Var3;
                        arrayList3 = arrayList3;
                    }
                    int i19 = i13;
                    qu6 qu6Var6 = qu6Var;
                    if (z5) {
                        arrayList = arrayList4;
                        i2 = i11;
                        qu6Var2 = qu6Var6;
                        i3 = i19;
                    } else {
                        i2 = i11;
                        qu6Var6.N1(i19, i2, j5, arrayList4);
                        arrayList = arrayList4;
                        i3 = i19;
                        qu6Var2 = qu6Var6;
                    }
                    final int i20 = i2;
                    final int i21 = i3;
                    final ArrayList arrayList6 = arrayList;
                    hl.d3(new Runnable() { // from class: zs6
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i22;
                            qu6 qu6Var7 = qu6.this;
                            ik6 ik6Var4 = qu6Var7.K;
                            ConcurrentHashMap concurrentHashMap = qu6Var7.O;
                            ik6 ik6Var5 = qu6Var7.J;
                            ArrayList[] arrayListArr = qu6Var7.H;
                            int i23 = 0;
                            while (true) {
                                i22 = i21;
                                if (i23 >= arrayListArr[i22].size()) {
                                    break;
                                }
                                TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) arrayListArr[i22].get(i23)).set;
                                ik6Var5.l(stickerSet.id);
                                concurrentHashMap.remove(stickerSet.short_name);
                                if (i22 != 3 && i22 != 6 && i22 != 4) {
                                    ik6Var4.l(stickerSet.id);
                                }
                                i23++;
                            }
                            int i24 = 0;
                            while (true) {
                                ik6 ik6Var6 = ik6Var;
                                if (i24 >= ik6Var6.m()) {
                                    break;
                                }
                                ik6Var5.k(ik6Var6.j(i24), (TLRPC.TL_messages_stickerSet) ik6Var6.n(i24));
                                if (i22 != 3 && i22 != 6 && i22 != 4) {
                                    ik6Var4.k(ik6Var6.j(i24), (TLRPC.TL_messages_stickerSet) ik6Var6.n(i24));
                                }
                                i24++;
                            }
                            concurrentHashMap.putAll(hashMap);
                            arrayListArr[i22] = arrayList6;
                            qu6Var7.Y[i22] = j5;
                            qu6Var7.Z[i22] = i20;
                            qu6Var7.I[i22] = ik6Var3;
                            HashMap hashMap3 = hashMap2;
                            if (i22 == 0) {
                                qu6Var7.e0 = hashMap3;
                                qu6Var7.d0 = ik6Var2;
                            } else if (i22 == 3) {
                                qu6Var7.f0 = hashMap3;
                            }
                            qu6Var7.getNotificationCenter().k(lq7.x0, Integer.valueOf(i22), Boolean.TRUE);
                            Runnable runnable2 = runnable;
                            if (runnable2 != null) {
                                runnable2.run();
                            }
                        }
                    });
                    return;
                } catch (Throwable th) {
                    ed4.g(th, true);
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
            default:
                ls7 ls7Var = (ls7) this.f;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                long j6 = this.d;
                int i22 = this.c;
                int i23 = this.e;
                boolean z7 = this.b;
                ArrayList arrayList8 = ls7Var.b;
                ik6 ik6Var4 = ls7Var.c;
                ArrayList arrayList9 = ls7Var.a;
                if (longSparseIntArray2 != null) {
                    int i24 = 0;
                    j = 0;
                    while (i24 < longSparseIntArray2.size()) {
                        long keyAt = longSparseIntArray2.keyAt(i24);
                        int i25 = longSparseIntArray2.get(keyAt);
                        boolean z8 = z7;
                        int i26 = 0;
                        while (i26 < arrayList9.size()) {
                            a77 a77Var = (a77) arrayList9.get(i26);
                            long j7 = keyAt;
                            TLRPC.Message message = a77Var.k;
                            if (message.from_scheduled || a77.B0(message) != j7 || a77Var.e1() > i25 || a77Var.J) {
                                i7 = i25;
                                longSparseIntArray = longSparseIntArray2;
                            } else {
                                if (ls7.y(a77Var)) {
                                    ls7Var.K--;
                                }
                                arrayList7.add(a77Var);
                                boolean z9 = a77Var.J;
                                TLRPC.Message message2 = a77Var.k;
                                if (z9) {
                                    j3 = a77.B0(message2);
                                } else {
                                    long j8 = message2.peer_id.channel_id;
                                    j3 = j8 != 0 ? -j8 : 0L;
                                }
                                i7 = i25;
                                SparseArray sparseArray2 = (SparseArray) ik6Var4.f(j3);
                                longSparseIntArray = longSparseIntArray2;
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(a77Var.e1());
                                    if (sparseArray2.size() == 0) {
                                        ik6Var4.l(j3);
                                    }
                                }
                                arrayList8.remove(a77Var);
                                arrayList9.remove(i26);
                                i26--;
                            }
                            i26++;
                            keyAt = j7;
                            longSparseIntArray2 = longSparseIntArray;
                            i25 = i7;
                        }
                        i24++;
                        z7 = z8;
                    }
                } else {
                    j = 0;
                }
                boolean z10 = z7;
                if (j6 != j && (i22 != 0 || i23 != 0)) {
                    int i27 = 0;
                    while (i27 < arrayList9.size()) {
                        a77 a77Var2 = (a77) arrayList9.get(i27);
                        if (a77.B0(a77Var2.k) == j6 && !a77Var2.J) {
                            if (i23 != 0) {
                                if (a77Var2.k.date > i23) {
                                }
                                if (ls7.y(a77Var2)) {
                                    ls7Var.K--;
                                }
                                z3 = a77Var2.J;
                                TLRPC.Message message3 = a77Var2.k;
                                if (z3) {
                                    j2 = a77.B0(message3);
                                } else {
                                    long j9 = message3.peer_id.channel_id;
                                    j2 = j9 != j ? -j9 : j;
                                }
                                sparseArray = (SparseArray) ik6Var4.f(j2);
                                if (sparseArray != null) {
                                    sparseArray.remove(a77Var2.e1());
                                    if (sparseArray.size() == 0) {
                                        ik6Var4.l(j2);
                                    }
                                }
                                arrayList9.remove(i27);
                                arrayList8.remove(a77Var2);
                                arrayList7.add(a77Var2);
                                i27--;
                            } else if (z10) {
                                if (a77Var2.e1() != i22 && i22 >= 0) {
                                }
                                if (ls7.y(a77Var2)) {
                                }
                                z3 = a77Var2.J;
                                TLRPC.Message message32 = a77Var2.k;
                                if (z3) {
                                }
                                sparseArray = (SparseArray) ik6Var4.f(j2);
                                if (sparseArray != null) {
                                }
                                arrayList9.remove(i27);
                                arrayList8.remove(a77Var2);
                                arrayList7.add(a77Var2);
                                i27--;
                            } else {
                                if (a77Var2.e1() > i22 && i22 >= 0) {
                                }
                                if (ls7.y(a77Var2)) {
                                }
                                z3 = a77Var2.J;
                                TLRPC.Message message322 = a77Var2.k;
                                if (z3) {
                                }
                                sparseArray = (SparseArray) ik6Var4.f(j2);
                                if (sparseArray != null) {
                                }
                                arrayList9.remove(i27);
                                arrayList8.remove(a77Var2);
                                arrayList7.add(a77Var2);
                                i27--;
                            }
                        }
                        i27++;
                    }
                }
                if (arrayList7.isEmpty()) {
                    return;
                }
                hl.d3(new as7(ls7Var, arrayList7, (byte) 2));
                return;
        }
    }

    public /* synthetic */ mk2(qu6 qu6Var, boolean z, ArrayList arrayList, int i, long j, int i2, Runnable runnable) {
        this.f = qu6Var;
        this.b = z;
        this.h = arrayList;
        this.c = i;
        this.d = j;
        this.e = i2;
        this.n = runnable;
    }

    public /* synthetic */ mk2(ls7 ls7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, long j, int i, int i2, boolean z) {
        this.f = ls7Var;
        this.h = longSparseIntArray;
        this.n = arrayList;
        this.d = j;
        this.c = i;
        this.e = i2;
        this.b = z;
    }
}
