// default package

import android.text.Spannable;
import android.util.SparseArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class dr6 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ dr6(wj2 wj2Var, long j, tj2 tj2Var, int i, int i2, boolean z, u38 u38Var) {
        this.f = wj2Var;
        this.b = j;
        this.h = tj2Var;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.n = u38Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x0227, code lost:
    
        if (java.lang.Math.abs((java.lang.System.currentTimeMillis() / 1000) - r11) < 3600) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0231, code lost:
    
        if (r6 == 0) goto L132;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d2 A[Catch: all -> 0x01f4, TryCatch #0 {, blocks: (B:98:0x0177, B:100:0x0181, B:102:0x018d, B:104:0x0195, B:107:0x019e, B:109:0x01a4, B:111:0x01b0, B:117:0x01ba, B:118:0x01c1, B:120:0x01d2, B:122:0x01db, B:124:0x01e2, B:125:0x01ee, B:129:0x01f0), top: B:97:0x0177 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01e2 A[Catch: all -> 0x01f4, TryCatch #0 {, blocks: (B:98:0x0177, B:100:0x0181, B:102:0x018d, B:104:0x0195, B:107:0x019e, B:109:0x01a4, B:111:0x01b0, B:117:0x01ba, B:118:0x01c1, B:120:0x01d2, B:122:0x01db, B:124:0x01e2, B:125:0x01ee, B:129:0x01f0), top: B:97:0x0177 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0261 A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
        xj6 xj6Var;
        HashMap hashMap;
        ut6 ut6Var;
        int i3;
        int i4;
        String str;
        Long l;
        int i5;
        xj6 xj6Var2;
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
                ut6 ut6Var2 = (ut6) this.f;
                boolean z5 = this.e;
                ArrayList arrayList = (ArrayList) this.h;
                int i7 = this.c;
                final long j4 = this.b;
                int i8 = this.d;
                final Runnable runnable = (Runnable) this.n;
                if (z5) {
                    if (arrayList != null) {
                        boolean z6 = i21.a;
                        z = z5;
                        break;
                    } else {
                        z = z5;
                    }
                    if (arrayList != null || z || !lja.n(ut6Var2.currentAccount).a) {
                        o87 o87Var = new o87((Object) ut6Var2, (Object) arrayList, j4, i8, (byte) 7);
                        ut6Var2 = ut6Var2;
                        i8 = i8;
                        pm.i3(o87Var, (arrayList != null || z) ? 0L : 1000L);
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
                            pm.h3(new nu((Object) ut6Var2, i8, i7, (byte) 10));
                            ut6Var2.O1(i8, i7, 0L, null);
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    }
                    try {
                        final ArrayList arrayList2 = new ArrayList();
                        xj6 xj6Var3 = new xj6();
                        HashMap hashMap2 = new HashMap();
                        final xj6 xj6Var4 = new xj6();
                        final xj6 xj6Var5 = new xj6();
                        final HashMap hashMap3 = new HashMap();
                        int i9 = 0;
                        while (i9 < arrayList.size()) {
                            jpd jpdVar = (jpd) arrayList.get(i9);
                            if (jpdVar != null) {
                                z2 = z;
                                ut6Var = ut6Var2;
                                i3 = i8;
                                if (ut6Var2.X.h(jpdVar.set.id) >= 0) {
                                    xj6Var = xj6Var3;
                                } else {
                                    arrayList2.add(jpdVar);
                                    xj6Var3.k(jpdVar.set.id, jpdVar);
                                    hashMap2.put(jpdVar.set.short_name, jpdVar);
                                    int i10 = 0;
                                    while (i10 < jpdVar.documents.size()) {
                                        dsb dsbVar = jpdVar.documents.get(i10);
                                        if (dsbVar == null || (dsbVar instanceof ssb)) {
                                            i5 = i10;
                                            xj6Var2 = xj6Var3;
                                        } else {
                                            i5 = i10;
                                            xj6Var2 = xj6Var3;
                                            xj6Var5.k(dsbVar.id, dsbVar);
                                        }
                                        i10 = i5 + 1;
                                        xj6Var3 = xj6Var2;
                                    }
                                    xj6Var = xj6Var3;
                                    if (!jpdVar.set.archived) {
                                        int i11 = 0;
                                        while (i11 < jpdVar.packs.size()) {
                                            tzc tzcVar = jpdVar.packs.get(i11);
                                            if (tzcVar == null || (str = tzcVar.emoticon) == null) {
                                                i4 = i11;
                                            } else {
                                                i4 = i11;
                                                String replace = str.replace("️", "");
                                                tzcVar.emoticon = replace;
                                                ArrayList arrayList3 = (ArrayList) hashMap3.get(replace);
                                                if (arrayList3 == null) {
                                                    arrayList3 = new ArrayList();
                                                    hashMap3.put(tzcVar.emoticon, arrayList3);
                                                }
                                                int i12 = 0;
                                                while (i12 < tzcVar.documents.size()) {
                                                    Long l2 = tzcVar.documents.get(i12);
                                                    HashMap hashMap4 = hashMap2;
                                                    int i13 = i12;
                                                    if (xj6Var4.h(l2.longValue()) < 0) {
                                                        l = l2;
                                                        xj6Var4.k(l2.longValue(), tzcVar.emoticon);
                                                    } else {
                                                        l = l2;
                                                    }
                                                    dsb dsbVar2 = (dsb) xj6Var5.f(l.longValue());
                                                    if (dsbVar2 != null) {
                                                        arrayList3.add(dsbVar2);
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
                                xj6Var = xj6Var3;
                                hashMap = hashMap2;
                                ut6Var = ut6Var2;
                                i3 = i8;
                            }
                            i9++;
                            z = z2;
                            ut6Var2 = ut6Var;
                            i8 = i3;
                            xj6Var3 = xj6Var;
                            hashMap2 = hashMap;
                        }
                        final xj6 xj6Var6 = xj6Var3;
                        final HashMap hashMap5 = hashMap2;
                        ut6 ut6Var3 = ut6Var2;
                        int i14 = i8;
                        if (z) {
                            i = i7;
                            i2 = i14;
                        } else {
                            i = i7;
                            i2 = i14;
                            ut6Var3.O1(i2, i, j4, arrayList2);
                            ut6Var3 = ut6Var3;
                        }
                        final int i15 = i;
                        final int i16 = i2;
                        final ut6 ut6Var4 = ut6Var3;
                        pm.h3(new Runnable() { // from class: bs6
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i17;
                                ut6 ut6Var5 = ut6.this;
                                xj6 xj6Var7 = ut6Var5.N;
                                ConcurrentHashMap concurrentHashMap = ut6Var5.R;
                                xj6 xj6Var8 = ut6Var5.M;
                                ArrayList[] arrayListArr = ut6Var5.K;
                                int i18 = 0;
                                while (true) {
                                    i17 = i16;
                                    if (i18 >= arrayListArr[i17].size()) {
                                        break;
                                    }
                                    uzc uzcVar = ((jpd) arrayListArr[i17].get(i18)).set;
                                    xj6Var8.l(uzcVar.id);
                                    concurrentHashMap.remove(uzcVar.short_name);
                                    if (i17 != 3 && i17 != 6 && i17 != 4) {
                                        xj6Var7.l(uzcVar.id);
                                    }
                                    i18++;
                                }
                                int i19 = 0;
                                while (true) {
                                    xj6 xj6Var9 = xj6Var6;
                                    if (i19 >= xj6Var9.m()) {
                                        break;
                                    }
                                    xj6Var8.k(xj6Var9.j(i19), (jpd) xj6Var9.n(i19));
                                    if (i17 != 3 && i17 != 6 && i17 != 4) {
                                        xj6Var7.k(xj6Var9.j(i19), (jpd) xj6Var9.n(i19));
                                    }
                                    i19++;
                                }
                                concurrentHashMap.putAll(hashMap5);
                                arrayListArr[i17] = arrayList2;
                                ut6Var5.b0[i17] = j4;
                                ut6Var5.c0[i17] = i15;
                                ut6Var5.L[i17] = xj6Var5;
                                HashMap hashMap6 = hashMap3;
                                if (i17 == 0) {
                                    ut6Var5.h0 = hashMap6;
                                    ut6Var5.g0 = xj6Var4;
                                } else if (i17 == 3) {
                                    ut6Var5.i0 = hashMap6;
                                }
                                ut6Var5.getNotificationCenter().k(jq7.z0, Integer.valueOf(i17), Boolean.TRUE);
                                Runnable runnable2 = runnable;
                                if (runnable2 != null) {
                                    runnable2.run();
                                }
                            }
                        });
                        return;
                    } catch (Throwable th) {
                        xc4.g(th, true);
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
                wj2 wj2Var = (wj2) this.f;
                long j5 = this.b;
                tj2 tj2Var = (tj2) this.h;
                int i17 = this.c;
                int i18 = this.d;
                boolean z7 = this.e;
                u38 u38Var = (u38) this.n;
                synchronized (xj2.d) {
                    Spannable spannable = (Spannable) wj2Var.a.get();
                    if (spannable == null || wj2Var.b.get(Long.valueOf(j5)) != tj2Var) {
                        return;
                    }
                    String str2 = tj2Var.a;
                    if (i18 <= spannable.length() && i18 - i17 == str2.length()) {
                        for (int i19 = 0; i19 < str2.length(); i19++) {
                            if (spannable.charAt(i17 + i19) == str2.charAt(i19)) {
                            }
                        }
                        z3 = true;
                        if (z3 && !z7) {
                            xj2.a(spannable, i17, i18, (s36) u38Var.b);
                        }
                        wj2Var.b.remove(Long.valueOf(j5));
                        if (wj2Var.b.isEmpty()) {
                            xj2.e.remove(wj2Var);
                            if (spannable instanceof rj2) {
                                ((rj2) spannable).a = true;
                            }
                        }
                        if (z3) {
                            jq7.e().k(jq7.r4, new Object[0]);
                        }
                        return;
                    }
                    z3 = false;
                    if (z3) {
                        xj2.a(spannable, i17, i18, (s36) u38Var.b);
                    }
                    wj2Var.b.remove(Long.valueOf(j5));
                    if (wj2Var.b.isEmpty()) {
                    }
                    if (z3) {
                    }
                    return;
                }
            default:
                is7 is7Var = (is7) this.f;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.n;
                ArrayList arrayList4 = (ArrayList) this.h;
                long j6 = this.b;
                int i20 = this.c;
                int i21 = this.d;
                boolean z8 = this.e;
                ArrayList arrayList5 = is7Var.b;
                xj6 xj6Var7 = is7Var.c;
                ArrayList arrayList6 = is7Var.a;
                if (longSparseIntArray2 != null) {
                    int i22 = 0;
                    j = 0;
                    while (i22 < longSparseIntArray2.size()) {
                        long keyAt = longSparseIntArray2.keyAt(i22);
                        int i23 = longSparseIntArray2.get(keyAt);
                        boolean z9 = z8;
                        int i24 = 0;
                        while (i24 < arrayList6.size()) {
                            n57 n57Var = (n57) arrayList6.get(i24);
                            long j7 = keyAt;
                            a9c a9cVar = n57Var.k;
                            if (a9cVar.from_scheduled || n57.E0(a9cVar) != j7 || n57Var.j1() > i23 || n57Var.J) {
                                i6 = i23;
                                longSparseIntArray = longSparseIntArray2;
                            } else {
                                if (is7.B(n57Var)) {
                                    is7Var.N--;
                                }
                                arrayList4.add(n57Var);
                                boolean z10 = n57Var.J;
                                a9c a9cVar2 = n57Var.k;
                                if (z10) {
                                    j3 = n57.E0(a9cVar2);
                                } else {
                                    long j8 = a9cVar2.peer_id.channel_id;
                                    j3 = j8 != 0 ? -j8 : 0L;
                                }
                                i6 = i23;
                                SparseArray sparseArray2 = (SparseArray) xj6Var7.f(j3);
                                longSparseIntArray = longSparseIntArray2;
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(n57Var.j1());
                                    if (sparseArray2.size() == 0) {
                                        xj6Var7.l(j3);
                                    }
                                }
                                arrayList5.remove(n57Var);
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
                byte b = 1;
                if (j6 != j && (i20 != 0 || i21 != 0)) {
                    int i25 = 0;
                    while (i25 < arrayList6.size()) {
                        n57 n57Var2 = (n57) arrayList6.get(i25);
                        if (n57.E0(n57Var2.k) == j6 && !n57Var2.J) {
                            if (i21 != 0) {
                                if (n57Var2.k.date > i21) {
                                }
                                if (is7.B(n57Var2)) {
                                    is7Var.N--;
                                }
                                z4 = n57Var2.J;
                                a9c a9cVar3 = n57Var2.k;
                                if (z4) {
                                    j2 = n57.E0(a9cVar3);
                                } else {
                                    long j9 = a9cVar3.peer_id.channel_id;
                                    j2 = j9 != j ? -j9 : j;
                                }
                                sparseArray = (SparseArray) xj6Var7.f(j2);
                                if (sparseArray != null) {
                                    sparseArray.remove(n57Var2.j1());
                                    if (sparseArray.size() == 0) {
                                        xj6Var7.l(j2);
                                    }
                                }
                                arrayList6.remove(i25);
                                arrayList5.remove(n57Var2);
                                arrayList4.add(n57Var2);
                                i25--;
                            } else if (z11) {
                                if (n57Var2.j1() != i20 && i20 >= 0) {
                                }
                                if (is7.B(n57Var2)) {
                                }
                                z4 = n57Var2.J;
                                a9c a9cVar32 = n57Var2.k;
                                if (z4) {
                                }
                                sparseArray = (SparseArray) xj6Var7.f(j2);
                                if (sparseArray != null) {
                                }
                                arrayList6.remove(i25);
                                arrayList5.remove(n57Var2);
                                arrayList4.add(n57Var2);
                                i25--;
                            } else {
                                if (n57Var2.j1() > i20 && i20 >= 0) {
                                }
                                if (is7.B(n57Var2)) {
                                }
                                z4 = n57Var2.J;
                                a9c a9cVar322 = n57Var2.k;
                                if (z4) {
                                }
                                sparseArray = (SparseArray) xj6Var7.f(j2);
                                if (sparseArray != null) {
                                }
                                arrayList6.remove(i25);
                                arrayList5.remove(n57Var2);
                                arrayList4.add(n57Var2);
                                i25--;
                            }
                        }
                        i25++;
                    }
                }
                if (arrayList4.isEmpty()) {
                    return;
                }
                pm.h3(new yr7(is7Var, arrayList4, b));
                return;
        }
    }

    public /* synthetic */ dr6(ut6 ut6Var, boolean z, ArrayList arrayList, int i, long j, int i2, Runnable runnable) {
        this.f = ut6Var;
        this.e = z;
        this.h = arrayList;
        this.c = i;
        this.b = j;
        this.d = i2;
        this.n = runnable;
    }

    public /* synthetic */ dr6(is7 is7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, long j, int i, int i2, boolean z) {
        this.f = is7Var;
        this.n = longSparseIntArray;
        this.h = arrayList;
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = z;
    }
}
