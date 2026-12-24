// default package

import android.text.Spannable;
import android.util.SparseArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class e37 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ e37(bp2 bp2Var, long j, yo2 yo2Var, int i, int i2, boolean z, ct4 ct4Var) {
        this.f = bp2Var;
        this.b = j;
        this.h = yo2Var;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.n = ct4Var;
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
        mv6 mv6Var;
        HashMap hashMap;
        x57 x57Var;
        int i3;
        int i4;
        String str;
        Long l;
        int i5;
        mv6 mv6Var2;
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
                x57 x57Var2 = (x57) this.f;
                boolean z5 = this.e;
                ArrayList arrayList = (ArrayList) this.h;
                int i7 = this.c;
                final long j4 = this.b;
                int i8 = this.d;
                final Runnable runnable = (Runnable) this.n;
                if (z5) {
                    if (arrayList != null) {
                        boolean z6 = g41.a;
                        z = z5;
                        break;
                    } else {
                        z = z5;
                    }
                    if (arrayList != null || z || !k4b.n(x57Var2.currentAccount).a) {
                        ll7 ll7Var = new ll7((Object) x57Var2, (Object) arrayList, j4, i8, (byte) 8);
                        x57Var2 = x57Var2;
                        i8 = i8;
                        cn.h3(ll7Var, (arrayList != null || z) ? 0L : 1000L);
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
                            cn.g3(new cv((Object) x57Var2, i8, i7, (byte) 11));
                            x57Var2.O1(i8, i7, 0L, null);
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    }
                    try {
                        final ArrayList arrayList2 = new ArrayList();
                        mv6 mv6Var3 = new mv6();
                        HashMap hashMap2 = new HashMap();
                        final mv6 mv6Var4 = new mv6();
                        final mv6 mv6Var5 = new mv6();
                        final HashMap hashMap3 = new HashMap();
                        int i9 = 0;
                        while (i9 < arrayList.size()) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i9);
                            if (tL_messages_stickerSet != null) {
                                z2 = z;
                                x57Var = x57Var2;
                                i3 = i8;
                                if (x57Var2.X.h(tL_messages_stickerSet.set.id) >= 0) {
                                    mv6Var = mv6Var3;
                                } else {
                                    arrayList2.add(tL_messages_stickerSet);
                                    mv6Var3.k(tL_messages_stickerSet.set.id, tL_messages_stickerSet);
                                    hashMap2.put(tL_messages_stickerSet.set.short_name, tL_messages_stickerSet);
                                    int i10 = 0;
                                    while (i10 < tL_messages_stickerSet.documents.size()) {
                                        TLRPC.Document document = tL_messages_stickerSet.documents.get(i10);
                                        if (document == null || (document instanceof TLRPC.TL_documentEmpty)) {
                                            i5 = i10;
                                            mv6Var2 = mv6Var3;
                                        } else {
                                            i5 = i10;
                                            mv6Var2 = mv6Var3;
                                            mv6Var5.k(document.id, document);
                                        }
                                        i10 = i5 + 1;
                                        mv6Var3 = mv6Var2;
                                    }
                                    mv6Var = mv6Var3;
                                    if (!tL_messages_stickerSet.set.archived) {
                                        int i11 = 0;
                                        while (i11 < tL_messages_stickerSet.packs.size()) {
                                            TLRPC.TL_stickerPack tL_stickerPack = tL_messages_stickerSet.packs.get(i11);
                                            if (tL_stickerPack == null || (str = tL_stickerPack.emoticon) == null) {
                                                i4 = i11;
                                            } else {
                                                i4 = i11;
                                                String replace = str.replace("️", "");
                                                tL_stickerPack.emoticon = replace;
                                                ArrayList arrayList3 = (ArrayList) hashMap3.get(replace);
                                                if (arrayList3 == null) {
                                                    arrayList3 = new ArrayList();
                                                    hashMap3.put(tL_stickerPack.emoticon, arrayList3);
                                                }
                                                int i12 = 0;
                                                while (i12 < tL_stickerPack.documents.size()) {
                                                    Long l2 = tL_stickerPack.documents.get(i12);
                                                    HashMap hashMap4 = hashMap2;
                                                    int i13 = i12;
                                                    if (mv6Var4.h(l2.longValue()) < 0) {
                                                        l = l2;
                                                        mv6Var4.k(l2.longValue(), tL_stickerPack.emoticon);
                                                    } else {
                                                        l = l2;
                                                    }
                                                    TLRPC.Document document2 = (TLRPC.Document) mv6Var5.f(l.longValue());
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
                                mv6Var = mv6Var3;
                                hashMap = hashMap2;
                                x57Var = x57Var2;
                                i3 = i8;
                            }
                            i9++;
                            z = z2;
                            x57Var2 = x57Var;
                            i8 = i3;
                            mv6Var3 = mv6Var;
                            hashMap2 = hashMap;
                        }
                        final mv6 mv6Var6 = mv6Var3;
                        final HashMap hashMap5 = hashMap2;
                        x57 x57Var3 = x57Var2;
                        int i14 = i8;
                        if (z) {
                            i = i7;
                            i2 = i14;
                        } else {
                            i = i7;
                            i2 = i14;
                            x57Var3.O1(i2, i, j4, arrayList2);
                            x57Var3 = x57Var3;
                        }
                        final int i15 = i;
                        final int i16 = i2;
                        final x57 x57Var4 = x57Var3;
                        cn.g3(new Runnable() { // from class: c47
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i17;
                                x57 x57Var5 = x57.this;
                                mv6 mv6Var7 = x57Var5.N;
                                ConcurrentHashMap concurrentHashMap = x57Var5.R;
                                mv6 mv6Var8 = x57Var5.M;
                                ArrayList[] arrayListArr = x57Var5.K;
                                int i18 = 0;
                                while (true) {
                                    i17 = i16;
                                    if (i18 >= arrayListArr[i17].size()) {
                                        break;
                                    }
                                    TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) arrayListArr[i17].get(i18)).set;
                                    mv6Var8.l(stickerSet.id);
                                    concurrentHashMap.remove(stickerSet.short_name);
                                    if (i17 != 3 && i17 != 6 && i17 != 4) {
                                        mv6Var7.l(stickerSet.id);
                                    }
                                    i18++;
                                }
                                int i19 = 0;
                                while (true) {
                                    mv6 mv6Var9 = mv6Var6;
                                    if (i19 >= mv6Var9.m()) {
                                        break;
                                    }
                                    mv6Var8.k(mv6Var9.j(i19), (TLRPC.TL_messages_stickerSet) mv6Var9.n(i19));
                                    if (i17 != 3 && i17 != 6 && i17 != 4) {
                                        mv6Var7.k(mv6Var9.j(i19), (TLRPC.TL_messages_stickerSet) mv6Var9.n(i19));
                                    }
                                    i19++;
                                }
                                concurrentHashMap.putAll(hashMap5);
                                arrayListArr[i17] = arrayList2;
                                x57Var5.b0[i17] = j4;
                                x57Var5.c0[i17] = i15;
                                x57Var5.L[i17] = mv6Var5;
                                HashMap hashMap6 = hashMap3;
                                if (i17 == 0) {
                                    x57Var5.h0 = hashMap6;
                                    x57Var5.g0 = mv6Var4;
                                } else if (i17 == 3) {
                                    x57Var5.i0 = hashMap6;
                                }
                                x57Var5.getNotificationCenter().k(j38.z0, Integer.valueOf(i17), Boolean.TRUE);
                                Runnable runnable2 = runnable;
                                if (runnable2 != null) {
                                    runnable2.run();
                                }
                            }
                        });
                        return;
                    } catch (Throwable th) {
                        tk4.g(th, true);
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
                bp2 bp2Var = (bp2) this.f;
                long j5 = this.b;
                yo2 yo2Var = (yo2) this.h;
                int i17 = this.c;
                int i18 = this.d;
                boolean z7 = this.e;
                ct4 ct4Var = (ct4) this.n;
                synchronized (cp2.d) {
                    Spannable spannable = (Spannable) bp2Var.a.get();
                    if (spannable == null || bp2Var.b.get(Long.valueOf(j5)) != yo2Var) {
                        return;
                    }
                    String str2 = yo2Var.a;
                    if (i18 <= spannable.length() && i18 - i17 == str2.length()) {
                        for (int i19 = 0; i19 < str2.length(); i19++) {
                            if (spannable.charAt(i17 + i19) == str2.charAt(i19)) {
                            }
                        }
                        z3 = true;
                        if (z3 && !z7) {
                            cp2.a(spannable, i17, i18, (of6) ct4Var.b);
                        }
                        bp2Var.b.remove(Long.valueOf(j5));
                        if (bp2Var.b.isEmpty()) {
                            cp2.e.remove(bp2Var);
                            if (spannable instanceof wo2) {
                                ((wo2) spannable).a = true;
                            }
                        }
                        if (z3) {
                            j38.e().k(j38.r4, new Object[0]);
                        }
                        return;
                    }
                    z3 = false;
                    if (z3) {
                        cp2.a(spannable, i17, i18, (of6) ct4Var.b);
                    }
                    bp2Var.b.remove(Long.valueOf(j5));
                    if (bp2Var.b.isEmpty()) {
                    }
                    if (z3) {
                    }
                    return;
                }
            default:
                h58 h58Var = (h58) this.f;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.n;
                ArrayList arrayList4 = (ArrayList) this.h;
                long j6 = this.b;
                int i20 = this.c;
                int i21 = this.d;
                boolean z8 = this.e;
                ArrayList arrayList5 = h58Var.b;
                mv6 mv6Var7 = h58Var.c;
                ArrayList arrayList6 = h58Var.a;
                if (longSparseIntArray2 != null) {
                    int i22 = 0;
                    j = 0;
                    while (i22 < longSparseIntArray2.size()) {
                        long keyAt = longSparseIntArray2.keyAt(i22);
                        int i23 = longSparseIntArray2.get(keyAt);
                        boolean z9 = z8;
                        int i24 = 0;
                        while (i24 < arrayList6.size()) {
                            fi7 fi7Var = (fi7) arrayList6.get(i24);
                            long j7 = keyAt;
                            TLRPC.Message message = fi7Var.k;
                            if (message.from_scheduled || fi7.E0(message) != j7 || fi7Var.i1() > i23 || fi7Var.J) {
                                i6 = i23;
                                longSparseIntArray = longSparseIntArray2;
                            } else {
                                if (h58.y(fi7Var)) {
                                    h58Var.N--;
                                }
                                arrayList4.add(fi7Var);
                                boolean z10 = fi7Var.J;
                                TLRPC.Message message2 = fi7Var.k;
                                if (z10) {
                                    j3 = fi7.E0(message2);
                                } else {
                                    long j8 = message2.peer_id.channel_id;
                                    j3 = j8 != 0 ? -j8 : 0L;
                                }
                                i6 = i23;
                                SparseArray sparseArray2 = (SparseArray) mv6Var7.f(j3);
                                longSparseIntArray = longSparseIntArray2;
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(fi7Var.i1());
                                    if (sparseArray2.size() == 0) {
                                        mv6Var7.l(j3);
                                    }
                                }
                                arrayList5.remove(fi7Var);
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
                        fi7 fi7Var2 = (fi7) arrayList6.get(i25);
                        if (fi7.E0(fi7Var2.k) == j6 && !fi7Var2.J) {
                            if (i21 != 0) {
                                if (fi7Var2.k.date > i21) {
                                }
                                if (h58.y(fi7Var2)) {
                                    h58Var.N--;
                                }
                                z4 = fi7Var2.J;
                                TLRPC.Message message3 = fi7Var2.k;
                                if (z4) {
                                    j2 = fi7.E0(message3);
                                } else {
                                    long j9 = message3.peer_id.channel_id;
                                    j2 = j9 != j ? -j9 : j;
                                }
                                sparseArray = (SparseArray) mv6Var7.f(j2);
                                if (sparseArray != null) {
                                    sparseArray.remove(fi7Var2.i1());
                                    if (sparseArray.size() == 0) {
                                        mv6Var7.l(j2);
                                    }
                                }
                                arrayList6.remove(i25);
                                arrayList5.remove(fi7Var2);
                                arrayList4.add(fi7Var2);
                                i25--;
                            } else if (z11) {
                                if (fi7Var2.i1() != i20 && i20 >= 0) {
                                }
                                if (h58.y(fi7Var2)) {
                                }
                                z4 = fi7Var2.J;
                                TLRPC.Message message32 = fi7Var2.k;
                                if (z4) {
                                }
                                sparseArray = (SparseArray) mv6Var7.f(j2);
                                if (sparseArray != null) {
                                }
                                arrayList6.remove(i25);
                                arrayList5.remove(fi7Var2);
                                arrayList4.add(fi7Var2);
                                i25--;
                            } else {
                                if (fi7Var2.i1() > i20 && i20 >= 0) {
                                }
                                if (h58.y(fi7Var2)) {
                                }
                                z4 = fi7Var2.J;
                                TLRPC.Message message322 = fi7Var2.k;
                                if (z4) {
                                }
                                sparseArray = (SparseArray) mv6Var7.f(j2);
                                if (sparseArray != null) {
                                }
                                arrayList6.remove(i25);
                                arrayList5.remove(fi7Var2);
                                arrayList4.add(fi7Var2);
                                i25--;
                            }
                        }
                        i25++;
                    }
                }
                if (arrayList4.isEmpty()) {
                    return;
                }
                cn.g3(new x48(h58Var, arrayList4, (byte) 2));
                return;
        }
    }

    public /* synthetic */ e37(x57 x57Var, boolean z, ArrayList arrayList, int i, long j, int i2, Runnable runnable) {
        this.f = x57Var;
        this.e = z;
        this.h = arrayList;
        this.c = i;
        this.b = j;
        this.d = i2;
        this.n = runnable;
    }

    public /* synthetic */ e37(h58 h58Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, long j, int i, int i2, boolean z) {
        this.f = h58Var;
        this.n = longSparseIntArray;
        this.h = arrayList;
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = z;
    }
}
