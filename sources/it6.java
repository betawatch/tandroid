// default package

import android.text.Spannable;
import android.util.SparseArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class it6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ it6(sk2 sk2Var, long j, pk2 pk2Var, int i, int i2, boolean z, oj3 oj3Var) {
        this.f = sk2Var;
        this.b = j;
        this.h = pk2Var;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.n = oj3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x022a, code lost:
    
        if (java.lang.Math.abs((java.lang.System.currentTimeMillis() / 1000) - r11) < 3600) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0234, code lost:
    
        if (r6 == 0) goto L132;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d4 A[Catch: all -> 0x01f7, TryCatch #0 {, blocks: (B:98:0x0178, B:100:0x0182, B:102:0x018e, B:104:0x0196, B:107:0x019f, B:109:0x01a5, B:111:0x01b1, B:117:0x01bc, B:118:0x01c3, B:120:0x01d4, B:122:0x01dd, B:124:0x01e5, B:125:0x01f1, B:129:0x01f3), top: B:97:0x0178 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01e5 A[Catch: all -> 0x01f7, TryCatch #0 {, blocks: (B:98:0x0178, B:100:0x0182, B:102:0x018e, B:104:0x0196, B:107:0x019f, B:109:0x01a5, B:111:0x01b1, B:117:0x01bc, B:118:0x01c3, B:120:0x01d4, B:122:0x01dd, B:124:0x01e5, B:125:0x01f1, B:129:0x01f3), top: B:97:0x0178 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0264 A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
        bm6 bm6Var;
        HashMap hashMap;
        cw6 cw6Var;
        int i3;
        int i4;
        String str;
        Long l;
        int i5;
        bm6 bm6Var2;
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
                cw6 cw6Var2 = (cw6) this.f;
                boolean z5 = this.e;
                ArrayList arrayList = (ArrayList) this.h;
                int i7 = this.c;
                final long j4 = this.b;
                int i8 = this.d;
                final Runnable runnable = (Runnable) this.n;
                if (z5) {
                    if (arrayList != null) {
                        boolean z6 = n21.a;
                        z = z5;
                        break;
                    } else {
                        z = z5;
                    }
                    if (arrayList != null || z || !hoa.n(cw6Var2.currentAccount).a) {
                        bb7 bb7Var = new bb7((Object) cw6Var2, (Object) arrayList, j4, i8, (byte) 7);
                        cw6Var2 = cw6Var2;
                        i8 = i8;
                        pm.i3(bb7Var, (arrayList != null || z) ? 0L : 1000L);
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
                            pm.h3(new nu((Object) cw6Var2, i8, i7, (byte) 10));
                            cw6Var2.O1(i8, i7, 0L, null);
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    }
                    try {
                        final ArrayList arrayList2 = new ArrayList();
                        bm6 bm6Var3 = new bm6();
                        HashMap hashMap2 = new HashMap();
                        final bm6 bm6Var4 = new bm6();
                        final bm6 bm6Var5 = new bm6();
                        final HashMap hashMap3 = new HashMap();
                        int i9 = 0;
                        while (i9 < arrayList.size()) {
                            dpd dpdVar = (dpd) arrayList.get(i9);
                            if (dpdVar != null) {
                                z2 = z;
                                cw6Var = cw6Var2;
                                i3 = i8;
                                if (cw6Var2.X.h(dpdVar.set.id) >= 0) {
                                    bm6Var = bm6Var3;
                                } else {
                                    arrayList2.add(dpdVar);
                                    bm6Var3.k(dpdVar.set.id, dpdVar);
                                    hashMap2.put(dpdVar.set.short_name, dpdVar);
                                    int i10 = 0;
                                    while (i10 < dpdVar.documents.size()) {
                                        TLRPC.Document document = dpdVar.documents.get(i10);
                                        if (document == null || (document instanceof TLRPC.TL_documentEmpty)) {
                                            i5 = i10;
                                            bm6Var2 = bm6Var3;
                                        } else {
                                            i5 = i10;
                                            bm6Var2 = bm6Var3;
                                            bm6Var5.k(document.id, document);
                                        }
                                        i10 = i5 + 1;
                                        bm6Var3 = bm6Var2;
                                    }
                                    bm6Var = bm6Var3;
                                    if (!dpdVar.set.archived) {
                                        int i11 = 0;
                                        while (i11 < dpdVar.packs.size()) {
                                            qzc qzcVar = dpdVar.packs.get(i11);
                                            if (qzcVar == null || (str = qzcVar.emoticon) == null) {
                                                i4 = i11;
                                            } else {
                                                i4 = i11;
                                                String replace = str.replace("️", "");
                                                qzcVar.emoticon = replace;
                                                ArrayList arrayList3 = (ArrayList) hashMap3.get(replace);
                                                if (arrayList3 == null) {
                                                    arrayList3 = new ArrayList();
                                                    hashMap3.put(qzcVar.emoticon, arrayList3);
                                                }
                                                int i12 = 0;
                                                while (i12 < qzcVar.documents.size()) {
                                                    Long l2 = qzcVar.documents.get(i12);
                                                    HashMap hashMap4 = hashMap2;
                                                    int i13 = i12;
                                                    if (bm6Var4.h(l2.longValue()) < 0) {
                                                        l = l2;
                                                        bm6Var4.k(l2.longValue(), qzcVar.emoticon);
                                                    } else {
                                                        l = l2;
                                                    }
                                                    TLRPC.Document document2 = (TLRPC.Document) bm6Var5.f(l.longValue());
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
                                bm6Var = bm6Var3;
                                hashMap = hashMap2;
                                cw6Var = cw6Var2;
                                i3 = i8;
                            }
                            i9++;
                            z = z2;
                            cw6Var2 = cw6Var;
                            i8 = i3;
                            bm6Var3 = bm6Var;
                            hashMap2 = hashMap;
                        }
                        final bm6 bm6Var6 = bm6Var3;
                        final HashMap hashMap5 = hashMap2;
                        cw6 cw6Var3 = cw6Var2;
                        int i14 = i8;
                        if (z) {
                            i = i7;
                            i2 = i14;
                        } else {
                            i = i7;
                            i2 = i14;
                            cw6Var3.O1(i2, i, j4, arrayList2);
                            cw6Var3 = cw6Var3;
                        }
                        final int i15 = i;
                        final int i16 = i2;
                        final cw6 cw6Var4 = cw6Var3;
                        pm.h3(new Runnable() { // from class: ju6
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i17;
                                cw6 cw6Var5 = cw6.this;
                                bm6 bm6Var7 = cw6Var5.N;
                                ConcurrentHashMap concurrentHashMap = cw6Var5.R;
                                bm6 bm6Var8 = cw6Var5.M;
                                ArrayList[] arrayListArr = cw6Var5.K;
                                int i18 = 0;
                                while (true) {
                                    i17 = i16;
                                    if (i18 >= arrayListArr[i17].size()) {
                                        break;
                                    }
                                    rzc rzcVar = ((dpd) arrayListArr[i17].get(i18)).set;
                                    bm6Var8.l(rzcVar.id);
                                    concurrentHashMap.remove(rzcVar.short_name);
                                    if (i17 != 3 && i17 != 6 && i17 != 4) {
                                        bm6Var7.l(rzcVar.id);
                                    }
                                    i18++;
                                }
                                int i19 = 0;
                                while (true) {
                                    bm6 bm6Var9 = bm6Var6;
                                    if (i19 >= bm6Var9.m()) {
                                        break;
                                    }
                                    bm6Var8.k(bm6Var9.j(i19), (dpd) bm6Var9.n(i19));
                                    if (i17 != 3 && i17 != 6 && i17 != 4) {
                                        bm6Var7.k(bm6Var9.j(i19), (dpd) bm6Var9.n(i19));
                                    }
                                    i19++;
                                }
                                concurrentHashMap.putAll(hashMap5);
                                arrayListArr[i17] = arrayList2;
                                cw6Var5.b0[i17] = j4;
                                cw6Var5.c0[i17] = i15;
                                cw6Var5.L[i17] = bm6Var5;
                                HashMap hashMap6 = hashMap3;
                                if (i17 == 0) {
                                    cw6Var5.h0 = hashMap6;
                                    cw6Var5.g0 = bm6Var4;
                                } else if (i17 == 3) {
                                    cw6Var5.i0 = hashMap6;
                                }
                                cw6Var5.getNotificationCenter().k(ws7.z0, Integer.valueOf(i17), Boolean.TRUE);
                                Runnable runnable2 = runnable;
                                if (runnable2 != null) {
                                    runnable2.run();
                                }
                            }
                        });
                        return;
                    } catch (Throwable th) {
                        qe4.g(th, true);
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
                sk2 sk2Var = (sk2) this.f;
                long j5 = this.b;
                pk2 pk2Var = (pk2) this.h;
                int i17 = this.c;
                int i18 = this.d;
                boolean z7 = this.e;
                oj3 oj3Var = (oj3) this.n;
                synchronized (tk2.d) {
                    Spannable spannable = (Spannable) sk2Var.a.get();
                    if (spannable == null || sk2Var.b.get(Long.valueOf(j5)) != pk2Var) {
                        return;
                    }
                    String str2 = pk2Var.a;
                    if (i18 <= spannable.length() && i18 - i17 == str2.length()) {
                        for (int i19 = 0; i19 < str2.length(); i19++) {
                            if (spannable.charAt(i17 + i19) == str2.charAt(i19)) {
                            }
                        }
                        z3 = true;
                        if (z3 && !z7) {
                            tk2.a(spannable, i17, i18, (x56) oj3Var.b);
                        }
                        sk2Var.b.remove(Long.valueOf(j5));
                        if (sk2Var.b.isEmpty()) {
                            tk2.e.remove(sk2Var);
                            if (spannable instanceof nk2) {
                                ((nk2) spannable).a = true;
                            }
                        }
                        if (z3) {
                            ws7.e().k(ws7.r4, new Object[0]);
                        }
                        return;
                    }
                    z3 = false;
                    if (z3) {
                        tk2.a(spannable, i17, i18, (x56) oj3Var.b);
                    }
                    sk2Var.b.remove(Long.valueOf(j5));
                    if (sk2Var.b.isEmpty()) {
                    }
                    if (z3) {
                    }
                    return;
                }
            default:
                vu7 vu7Var = (vu7) this.f;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.n;
                ArrayList arrayList4 = (ArrayList) this.h;
                long j6 = this.b;
                int i20 = this.c;
                int i21 = this.d;
                boolean z8 = this.e;
                ArrayList arrayList5 = vu7Var.b;
                bm6 bm6Var7 = vu7Var.c;
                ArrayList arrayList6 = vu7Var.a;
                if (longSparseIntArray2 != null) {
                    int i22 = 0;
                    j = 0;
                    while (i22 < longSparseIntArray2.size()) {
                        long keyAt = longSparseIntArray2.keyAt(i22);
                        int i23 = longSparseIntArray2.get(keyAt);
                        boolean z9 = z8;
                        int i24 = 0;
                        while (i24 < arrayList6.size()) {
                            z77 z77Var = (z77) arrayList6.get(i24);
                            long j7 = keyAt;
                            fac facVar = z77Var.k;
                            if (facVar.from_scheduled || z77.E0(facVar) != j7 || z77Var.j1() > i23 || z77Var.J) {
                                i6 = i23;
                                longSparseIntArray = longSparseIntArray2;
                            } else {
                                if (vu7.B(z77Var)) {
                                    vu7Var.N--;
                                }
                                arrayList4.add(z77Var);
                                boolean z10 = z77Var.J;
                                fac facVar2 = z77Var.k;
                                if (z10) {
                                    j3 = z77.E0(facVar2);
                                } else {
                                    long j8 = facVar2.peer_id.channel_id;
                                    j3 = j8 != 0 ? -j8 : 0L;
                                }
                                i6 = i23;
                                SparseArray sparseArray2 = (SparseArray) bm6Var7.f(j3);
                                longSparseIntArray = longSparseIntArray2;
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(z77Var.j1());
                                    if (sparseArray2.size() == 0) {
                                        bm6Var7.l(j3);
                                    }
                                }
                                arrayList5.remove(z77Var);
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
                        z77 z77Var2 = (z77) arrayList6.get(i25);
                        if (z77.E0(z77Var2.k) == j6 && !z77Var2.J) {
                            if (i21 != 0) {
                                if (z77Var2.k.date > i21) {
                                }
                                if (vu7.B(z77Var2)) {
                                    vu7Var.N--;
                                }
                                z4 = z77Var2.J;
                                fac facVar3 = z77Var2.k;
                                if (z4) {
                                    j2 = z77.E0(facVar3);
                                } else {
                                    long j9 = facVar3.peer_id.channel_id;
                                    j2 = j9 != j ? -j9 : j;
                                }
                                sparseArray = (SparseArray) bm6Var7.f(j2);
                                if (sparseArray != null) {
                                    sparseArray.remove(z77Var2.j1());
                                    if (sparseArray.size() == 0) {
                                        bm6Var7.l(j2);
                                    }
                                }
                                arrayList6.remove(i25);
                                arrayList5.remove(z77Var2);
                                arrayList4.add(z77Var2);
                                i25--;
                            } else if (z11) {
                                if (z77Var2.j1() != i20 && i20 >= 0) {
                                }
                                if (vu7.B(z77Var2)) {
                                }
                                z4 = z77Var2.J;
                                fac facVar32 = z77Var2.k;
                                if (z4) {
                                }
                                sparseArray = (SparseArray) bm6Var7.f(j2);
                                if (sparseArray != null) {
                                }
                                arrayList6.remove(i25);
                                arrayList5.remove(z77Var2);
                                arrayList4.add(z77Var2);
                                i25--;
                            } else {
                                if (z77Var2.j1() > i20 && i20 >= 0) {
                                }
                                if (vu7.B(z77Var2)) {
                                }
                                z4 = z77Var2.J;
                                fac facVar322 = z77Var2.k;
                                if (z4) {
                                }
                                sparseArray = (SparseArray) bm6Var7.f(j2);
                                if (sparseArray != null) {
                                }
                                arrayList6.remove(i25);
                                arrayList5.remove(z77Var2);
                                arrayList4.add(z77Var2);
                                i25--;
                            }
                        }
                        i25++;
                    }
                }
                if (arrayList4.isEmpty()) {
                    return;
                }
                pm.h3(new lu7(vu7Var, arrayList4, (byte) 2));
                return;
        }
    }

    public /* synthetic */ it6(cw6 cw6Var, boolean z, ArrayList arrayList, int i, long j, int i2, Runnable runnable) {
        this.f = cw6Var;
        this.e = z;
        this.h = arrayList;
        this.c = i;
        this.b = j;
        this.d = i2;
        this.n = runnable;
    }

    public /* synthetic */ it6(vu7 vu7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, long j, int i, int i2, boolean z) {
        this.f = vu7Var;
        this.n = longSparseIntArray;
        this.h = arrayList;
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = z;
    }
}
