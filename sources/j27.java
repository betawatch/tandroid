// default package

import android.text.Spannable;
import android.util.SparseArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class j27 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ j27(so2 so2Var, long j, po2 po2Var, int i, int i2, boolean z, ts4 ts4Var) {
        this.f = so2Var;
        this.b = j;
        this.h = po2Var;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.n = ts4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x022a, code lost:
    
        if (java.lang.Math.abs((java.lang.System.currentTimeMillis() / 1000) - r11) < 3600) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0234, code lost:
    
        if (r6 == 0) goto L132;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d4 A[Catch: all -> 0x01f7, TryCatch #1 {, blocks: (B:98:0x0178, B:100:0x0182, B:102:0x018e, B:104:0x0196, B:107:0x019f, B:109:0x01a5, B:111:0x01b1, B:117:0x01bc, B:118:0x01c3, B:120:0x01d4, B:122:0x01dd, B:124:0x01e5, B:125:0x01f1, B:129:0x01f3), top: B:97:0x0178 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01e5 A[Catch: all -> 0x01f7, TryCatch #1 {, blocks: (B:98:0x0178, B:100:0x0182, B:102:0x018e, B:104:0x0196, B:107:0x019f, B:109:0x01a5, B:111:0x01b1, B:117:0x01bc, B:118:0x01c3, B:120:0x01d4, B:122:0x01dd, B:124:0x01e5, B:125:0x01f1, B:129:0x01f3), top: B:97:0x0178 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0265 A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
        int i2;
        boolean z2;
        dv6 dv6Var;
        HashMap hashMap;
        c57 c57Var;
        int i3;
        int i4;
        String str;
        Long l;
        int i5;
        dv6 dv6Var2;
        boolean z3;
        long j;
        boolean z4;
        long j2;
        SparseArray sparseArray;
        int i6;
        LongSparseIntArray longSparseIntArray;
        long j3;
        switch (this.a) {
            case 0:
                c57 c57Var2 = (c57) this.f;
                boolean z5 = this.e;
                ArrayList arrayList = (ArrayList) this.h;
                int i7 = this.c;
                final long j4 = this.b;
                int i8 = this.d;
                final Runnable runnable = (Runnable) this.n;
                if (z5) {
                    if (arrayList != null) {
                        boolean z6 = z31.a;
                        z = z5;
                        break;
                    } else {
                        z = z5;
                    }
                    if (arrayList != null || z || !d3b.n(c57Var2.currentAccount).a) {
                        kk7 kk7Var = new kk7((Object) c57Var2, (Object) arrayList, j4, i8, (byte) 8);
                        c57Var2 = c57Var2;
                        i8 = i8;
                        an.i3(kk7Var, (arrayList != null || z) ? 0L : 1000L);
                    }
                    if (arrayList == null) {
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    if (arrayList != null) {
                        if (z) {
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        } else {
                            an.h3(new av((Object) c57Var2, i8, i7, (byte) 10));
                            c57Var2.O1(i8, i7, 0L, null);
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    }
                    try {
                        final ArrayList arrayList2 = new ArrayList();
                        dv6 dv6Var3 = new dv6();
                        HashMap hashMap2 = new HashMap();
                        final dv6 dv6Var4 = new dv6();
                        final dv6 dv6Var5 = new dv6();
                        final HashMap hashMap3 = new HashMap();
                        int i9 = 0;
                        while (i9 < arrayList.size()) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i9);
                            if (tL_messages_stickerSet != null) {
                                z2 = z;
                                c57Var = c57Var2;
                                i3 = i8;
                                if (c57Var2.X.h(tL_messages_stickerSet.set.id) >= 0) {
                                    dv6Var = dv6Var3;
                                } else {
                                    arrayList2.add(tL_messages_stickerSet);
                                    dv6Var3.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
                                    hashMap2.put(tL_messages_stickerSet.set.short_name, tL_messages_stickerSet);
                                    int i10 = 0;
                                    while (i10 < tL_messages_stickerSet.documents.size()) {
                                        TLRPC.Document document = tL_messages_stickerSet.documents.get(i10);
                                        if (document == null || (document instanceof TLRPC.TL_documentEmpty)) {
                                            i5 = i10;
                                            dv6Var2 = dv6Var3;
                                        } else {
                                            i5 = i10;
                                            dv6Var2 = dv6Var3;
                                            dv6Var5.k(document.id, document);
                                        }
                                        i10 = i5 + 1;
                                        dv6Var3 = dv6Var2;
                                    }
                                    dv6Var = dv6Var3;
                                    if (!tL_messages_stickerSet.set.archived) {
                                        int i11 = 0;
                                        while (i11 < tL_messages_stickerSet.packs.size()) {
                                            g8c g8cVar = tL_messages_stickerSet.packs.get(i11);
                                            if (g8cVar == null || (str = g8cVar.emoticon) == null) {
                                                i4 = i11;
                                            } else {
                                                i4 = i11;
                                                String replace = str.replace("️", "");
                                                g8cVar.emoticon = replace;
                                                ArrayList arrayList3 = (ArrayList) hashMap3.get(replace);
                                                if (arrayList3 == null) {
                                                    arrayList3 = new ArrayList();
                                                    hashMap3.put(g8cVar.emoticon, arrayList3);
                                                }
                                                int i12 = 0;
                                                while (i12 < g8cVar.documents.size()) {
                                                    Long l2 = g8cVar.documents.get(i12);
                                                    HashMap hashMap4 = hashMap2;
                                                    int i13 = i12;
                                                    if (dv6Var4.h(l2.longValue()) < 0) {
                                                        l = l2;
                                                        dv6Var4.k(l2.longValue(), g8cVar.emoticon);
                                                    } else {
                                                        l = l2;
                                                    }
                                                    TLRPC.Document document2 = (TLRPC.Document) dv6Var5.f(l.longValue());
                                                    if (document2 != null) {
                                                        arrayList3.add(document2);
                                                    }
                                                    i12 = i13 + 1;
                                                    hashMap2 = hashMap4;
                                                }
                                            }
                                            i11 = i4 + 1;
                                            hashMap2 = hashMap2;
                                        }
                                    }
                                }
                                hashMap = hashMap2;
                            } else {
                                z2 = z;
                                dv6Var = dv6Var3;
                                hashMap = hashMap2;
                                c57Var = c57Var2;
                                i3 = i8;
                            }
                            i9++;
                            z = z2;
                            c57Var2 = c57Var;
                            i8 = i3;
                            dv6Var3 = dv6Var;
                            hashMap2 = hashMap;
                        }
                        final dv6 dv6Var6 = dv6Var3;
                        final HashMap hashMap5 = hashMap2;
                        c57 c57Var3 = c57Var2;
                        int i14 = i8;
                        if (z) {
                            i = i7;
                            i2 = i14;
                        } else {
                            i = i7;
                            i2 = i14;
                            c57Var3.O1(i2, i, j4, arrayList2);
                            c57Var3 = c57Var3;
                        }
                        final int i15 = i;
                        final int i16 = i2;
                        final c57 c57Var4 = c57Var3;
                        an.h3(new Runnable() { // from class: h37
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i17;
                                c57 c57Var5 = c57.this;
                                dv6 dv6Var7 = c57Var5.N;
                                ConcurrentHashMap concurrentHashMap = c57Var5.R;
                                dv6 dv6Var8 = c57Var5.M;
                                ArrayList[] arrayListArr = c57Var5.K;
                                int i18 = 0;
                                while (true) {
                                    i17 = i16;
                                    if (i18 >= arrayListArr[i17].size()) {
                                        break;
                                    }
                                    TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) arrayListArr[i17].get(i18)).set;
                                    dv6Var8.l(stickerSet.id);
                                    concurrentHashMap.remove(stickerSet.short_name);
                                    if (i17 != 3 && i17 != 6 && i17 != 4) {
                                        dv6Var7.l(stickerSet.id);
                                    }
                                    i18++;
                                }
                                int i19 = 0;
                                while (true) {
                                    dv6 dv6Var9 = dv6Var6;
                                    if (i19 >= dv6Var9.m()) {
                                        break;
                                    }
                                    dv6Var8.k(dv6Var9.j(i19), (TLRPC.TL_messages_stickerSet) dv6Var9.n(i19));
                                    if (i17 != 3 && i17 != 6 && i17 != 4) {
                                        dv6Var7.k(dv6Var9.j(i19), (TLRPC.TL_messages_stickerSet) dv6Var9.n(i19));
                                    }
                                    i19++;
                                }
                                concurrentHashMap.putAll(hashMap5);
                                arrayListArr[i17] = arrayList2;
                                c57Var5.b0[i17] = j4;
                                c57Var5.c0[i17] = i15;
                                c57Var5.L[i17] = dv6Var5;
                                HashMap hashMap6 = hashMap3;
                                if (i17 == 0) {
                                    c57Var5.h0 = hashMap6;
                                    c57Var5.g0 = dv6Var4;
                                } else if (i17 == 3) {
                                    c57Var5.i0 = hashMap6;
                                }
                                c57Var5.getNotificationCenter().k(q28.z0, Integer.valueOf(i17), Boolean.TRUE);
                                Runnable runnable2 = runnable;
                                if (runnable2 != null) {
                                    runnable2.run();
                                }
                            }
                        });
                        return;
                    } catch (Throwable th) {
                        lk4.g(th, true);
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                }
                z = z5;
                if (arrayList == null) {
                    break;
                }
                if (arrayList != null) {
                }
                break;
            case 1:
                so2 so2Var = (so2) this.f;
                long j5 = this.b;
                po2 po2Var = (po2) this.h;
                int i17 = this.c;
                int i18 = this.d;
                boolean z7 = this.e;
                ts4 ts4Var = (ts4) this.n;
                synchronized (to2.d) {
                    Spannable spannable = (Spannable) so2Var.a.get();
                    if (spannable == null || so2Var.b.get(Long.valueOf(j5)) != po2Var) {
                        return;
                    }
                    String str2 = po2Var.a;
                    if (i18 <= spannable.length() && i18 - i17 == str2.length()) {
                        for (int i19 = 0; i19 < str2.length(); i19++) {
                            if (spannable.charAt(i17 + i19) == str2.charAt(i19)) {
                            }
                        }
                        z3 = true;
                        if (z3 && !z7) {
                            to2.a(spannable, i17, i18, (ef6) ts4Var.b);
                        }
                        so2Var.b.remove(Long.valueOf(j5));
                        if (so2Var.b.isEmpty()) {
                            to2.e.remove(so2Var);
                            if (spannable instanceof no2) {
                                ((no2) spannable).a = true;
                            }
                        }
                        if (z3) {
                            q28.e().k(q28.r4, new Object[0]);
                        }
                        return;
                    }
                    z3 = false;
                    if (z3) {
                        to2.a(spannable, i17, i18, (ef6) ts4Var.b);
                    }
                    so2Var.b.remove(Long.valueOf(j5));
                    if (so2Var.b.isEmpty()) {
                    }
                    if (z3) {
                    }
                    return;
                }
            default:
                o48 o48Var = (o48) this.f;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.n;
                ArrayList arrayList4 = (ArrayList) this.h;
                long j6 = this.b;
                int i20 = this.c;
                int i21 = this.d;
                boolean z8 = this.e;
                ArrayList arrayList5 = o48Var.b;
                dv6 dv6Var7 = o48Var.c;
                ArrayList arrayList6 = o48Var.a;
                if (longSparseIntArray2 != null) {
                    int i22 = 0;
                    j = 0;
                    while (i22 < longSparseIntArray2.size()) {
                        long keyAt = longSparseIntArray2.keyAt(i22);
                        int i23 = longSparseIntArray2.get(keyAt);
                        boolean z9 = z8;
                        int i24 = 0;
                        while (i24 < arrayList6.size()) {
                            hh7 hh7Var = (hh7) arrayList6.get(i24);
                            long j7 = keyAt;
                            TLRPC.Message message = hh7Var.k;
                            if (message.from_scheduled || hh7.E0(message) != j7 || hh7Var.i1() > i23 || hh7Var.J) {
                                i6 = i23;
                                longSparseIntArray = longSparseIntArray2;
                            } else {
                                if (o48.y(hh7Var)) {
                                    o48Var.N--;
                                }
                                arrayList4.add(hh7Var);
                                boolean z10 = hh7Var.J;
                                TLRPC.Message message2 = hh7Var.k;
                                if (z10) {
                                    j3 = hh7.E0(message2);
                                } else {
                                    long j8 = message2.peer_id.channel_id;
                                    j3 = j8 != 0 ? -j8 : 0L;
                                }
                                i6 = i23;
                                SparseArray sparseArray2 = (SparseArray) dv6Var7.f(j3);
                                longSparseIntArray = longSparseIntArray2;
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(hh7Var.i1());
                                    if (sparseArray2.size() == 0) {
                                        dv6Var7.l(j3);
                                    }
                                }
                                arrayList5.remove(hh7Var);
                                arrayList6.remove(i24);
                                i24--;
                            }
                            i24++;
                            keyAt = j7;
                            longSparseIntArray2 = longSparseIntArray;
                            i23 = i6;
                        }
                        i22++;
                        z8 = z9;
                    }
                } else {
                    j = 0;
                }
                boolean z11 = z8;
                if (j6 != j && (i20 != 0 || i21 != 0)) {
                    int i25 = 0;
                    while (i25 < arrayList6.size()) {
                        hh7 hh7Var2 = (hh7) arrayList6.get(i25);
                        if (hh7.E0(hh7Var2.k) == j6 && !hh7Var2.J) {
                            if (i21 != 0) {
                                if (hh7Var2.k.date > i21) {
                                }
                                if (o48.y(hh7Var2)) {
                                    o48Var.N--;
                                }
                                z4 = hh7Var2.J;
                                TLRPC.Message message3 = hh7Var2.k;
                                if (z4) {
                                    j2 = hh7.E0(message3);
                                } else {
                                    long j9 = message3.peer_id.channel_id;
                                    j2 = j9 != j ? -j9 : j;
                                }
                                sparseArray = (SparseArray) dv6Var7.f(j2);
                                if (sparseArray != null) {
                                    sparseArray.remove(hh7Var2.i1());
                                    if (sparseArray.size() == 0) {
                                        dv6Var7.l(j2);
                                    }
                                }
                                arrayList6.remove(i25);
                                arrayList5.remove(hh7Var2);
                                arrayList4.add(hh7Var2);
                                i25--;
                            } else if (z11) {
                                if (hh7Var2.i1() != i20 && i20 >= 0) {
                                }
                                if (o48.y(hh7Var2)) {
                                }
                                z4 = hh7Var2.J;
                                TLRPC.Message message32 = hh7Var2.k;
                                if (z4) {
                                }
                                sparseArray = (SparseArray) dv6Var7.f(j2);
                                if (sparseArray != null) {
                                }
                                arrayList6.remove(i25);
                                arrayList5.remove(hh7Var2);
                                arrayList4.add(hh7Var2);
                                i25--;
                            } else {
                                if (hh7Var2.i1() > i20 && i20 >= 0) {
                                }
                                if (o48.y(hh7Var2)) {
                                }
                                z4 = hh7Var2.J;
                                TLRPC.Message message322 = hh7Var2.k;
                                if (z4) {
                                }
                                sparseArray = (SparseArray) dv6Var7.f(j2);
                                if (sparseArray != null) {
                                }
                                arrayList6.remove(i25);
                                arrayList5.remove(hh7Var2);
                                arrayList4.add(hh7Var2);
                                i25--;
                            }
                        }
                        i25++;
                    }
                }
                if (arrayList4.isEmpty()) {
                    return;
                }
                an.h3(new e48(o48Var, arrayList4, (byte) 2));
                return;
        }
    }

    public /* synthetic */ j27(c57 c57Var, boolean z, ArrayList arrayList, int i, long j, int i2, Runnable runnable) {
        this.f = c57Var;
        this.e = z;
        this.h = arrayList;
        this.c = i;
        this.b = j;
        this.d = i2;
        this.n = runnable;
    }

    public /* synthetic */ j27(o48 o48Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, long j, int i, int i2, boolean z) {
        this.f = o48Var;
        this.n = longSparseIntArray;
        this.h = arrayList;
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = z;
    }
}
