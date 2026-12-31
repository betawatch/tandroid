// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class q34 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r34 b;

    public /* synthetic */ q34(r34 r34Var, byte b) {
        this.a = b;
        this.b = r34Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x01bd, code lost:
    
        if (r7.charAt(r10) <= 57343) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01d7, code lost:
    
        if (r7.charAt(r10) != 9794) goto L78;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.lang.CharSequence] */
    @Override // yjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        LongSparseArray longSparseArray;
        int C1;
        int C12;
        byte b = this.a;
        int i = 0;
        r34 r34Var = this.b;
        switch (b) {
            case 0:
                r34Var.a((Runnable) obj, true);
                break;
            case 1:
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList = r34Var.s;
                LongSparseArray longSparseArray2 = r34Var.w;
                s34 s34Var = r34Var.x;
                w34 w34Var = s34Var.U;
                HashMap hashMap = cw6.e0(w34Var.g1).h0;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (ArrayList arrayList3 : hashMap.values()) {
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Document document = (TLRPC.Document) obj2;
                        if (!hashSet.contains(Long.valueOf(document.id)) && z77.k4(document)) {
                            hashSet.add(Long.valueOf(document.id));
                            arrayList2.add(document);
                            longSparseArray2.put(document.id, document);
                        }
                    }
                }
                ArrayList arrayList4 = cw6.e0(w34Var.g1).w0[0];
                int size2 = arrayList4.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj3 = arrayList4.get(i3);
                    i3++;
                    szc szcVar = (szc) obj3;
                    TLRPC.Document document2 = szcVar.cover;
                    if (document2 != null && !hashSet.contains(Long.valueOf(document2.id)) && z77.k4(szcVar.cover)) {
                        hashSet.add(Long.valueOf(szcVar.cover.id));
                        arrayList2.add(szcVar.cover);
                        TLRPC.Document document3 = szcVar.cover;
                        longSparseArray2.put(document3.id, document3);
                    }
                    ArrayList<TLRPC.Document> arrayList5 = szcVar.covers;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        int i4 = i;
                        while (i4 < size3) {
                            TLRPC.Document document4 = arrayList5.get(i4);
                            i4++;
                            TLRPC.Document document5 = document4;
                            LongSparseArray longSparseArray3 = longSparseArray2;
                            if (hashSet.contains(Long.valueOf(document5.id)) || !z77.k4(document5)) {
                                longSparseArray = longSparseArray3;
                            } else {
                                hashSet.add(Long.valueOf(document5.id));
                                arrayList2.add(document5);
                                longSparseArray = longSparseArray3;
                                longSparseArray.put(document5.id, document5);
                            }
                            longSparseArray2 = longSparseArray;
                        }
                    }
                    longSparseArray2 = longSparseArray2;
                    i = 0;
                }
                if (!arrayList2.isEmpty()) {
                    arrayList.addAll(arrayList2);
                    r34Var.f.put(arrayList, s34Var.R);
                    r34Var.h.add(arrayList);
                }
                runnable.run();
                break;
            case 2:
                r34Var.a((Runnable) obj, false);
                break;
            case 3:
                cw6.e0(r34Var.x.U.g1).c2(false, r34Var.a, new mw1(r34Var, (Runnable) obj, (byte) 22));
                break;
            case 4:
                Runnable runnable2 = (Runnable) obj;
                s34 s34Var2 = r34Var.x;
                ArrayList arrayList6 = r34Var.s;
                if (r34Var.a.length() <= 14) {
                    HashMap hashMap2 = cw6.e0(s34Var2.U.g1).h0;
                    String str = r34Var.a;
                    int length = str.length();
                    int i5 = 0;
                    String str2 = str;
                    while (i5 < length) {
                        if (i5 < length - 1) {
                            if (str2.charAt(i5) == 55356) {
                                int i6 = i5 + 1;
                                if (str2.charAt(i6) >= 57339) {
                                    break;
                                }
                            }
                            if (str2.charAt(i5) == 8205) {
                                int i7 = i5 + 1;
                                if (str2.charAt(i7) != 9792) {
                                    break;
                                }
                                length -= 2;
                                str2 = TextUtils.concat(str2.subSequence(0, i5), str2.subSequence(i5 + 2, str2.length()));
                                i5--;
                                i5++;
                                str2 = str2;
                            }
                        }
                        if (str2.charAt(i5) == 65039) {
                            length--;
                            str2 = TextUtils.concat(str2.subSequence(0, i5), str2.subSequence(i5 + 1, str2.length()));
                            i5--;
                            i5++;
                            str2 = str2;
                        } else {
                            i5++;
                            str2 = str2;
                        }
                    }
                    ArrayList arrayList7 = hashMap2 != null ? (ArrayList) hashMap2.get(str2.toString()) : null;
                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                        arrayList6.addAll(arrayList7);
                        int size4 = arrayList7.size();
                        while (i < size4) {
                            TLRPC.Document document6 = (TLRPC.Document) arrayList7.get(i);
                            r34Var.w.put(document6.id, document6);
                            i++;
                        }
                        r34Var.f.put(arrayList6, s34Var2.R);
                        r34Var.h.add(arrayList6);
                    }
                }
                runnable2.run();
                break;
            case 5:
                Runnable runnable3 = (Runnable) obj;
                s34 s34Var3 = r34Var.x;
                w34 w34Var2 = s34Var3.U;
                int i8 = w34Var2.g1;
                HashMap hashMap3 = cw6.e0(w34Var2.g1).h0;
                if (hashMap3 != null && !hashMap3.isEmpty() && r34Var.a.length() > 1) {
                    String[] H0 = pm.H0();
                    if (!Arrays.equals(w34Var2.a1, H0)) {
                        cw6.e0(i8).P(H0, false);
                    }
                    w34Var2.a1 = H0;
                    cw6.e0(i8).X(w34Var2.a1, s34Var3.R, true, new qu2(r34Var, hashMap3, runnable3, (byte) 10), false);
                    break;
                } else {
                    runnable3.run();
                    break;
                }
                break;
            case 6:
                Runnable runnable4 = (Runnable) obj;
                HashMap hashMap4 = r34Var.d;
                HashMap hashMap5 = r34Var.e;
                ArrayList arrayList8 = r34Var.c;
                s34 s34Var4 = r34Var.x;
                w34 w34Var3 = s34Var4.U;
                ArrayList u0 = cw6.e0(w34Var3.g1).u0(0);
                int i9 = w34Var3.g1;
                gg7.w1(i9).y0(u0);
                int size5 = u0.size();
                for (int i10 = 0; i10 < size5; i10++) {
                    dpd dpdVar = (dpd) u0.get(i10);
                    int C13 = pm.C1(dpdVar.set.title, s34Var4.R);
                    if (C13 < 0) {
                        String str3 = dpdVar.set.short_name;
                        if (str3 != null && (C12 = pm.C1(str3, s34Var4.R)) >= 0 && (C12 == 0 || dpdVar.set.short_name.charAt(C12 - 1) == ' ')) {
                            arrayList8.add(dpdVar);
                            hashMap4.put(dpdVar, Boolean.TRUE);
                        }
                    } else if (C13 == 0 || dpdVar.set.title.charAt(C13 - 1) == ' ') {
                        arrayList8.add(dpdVar);
                        hashMap5.put(dpdVar, Integer.valueOf(C13));
                    }
                }
                ArrayList u02 = cw6.e0(i9).u0(3);
                gg7.w1(i9).y0(u02);
                int size6 = u02.size();
                while (i < size6) {
                    dpd dpdVar2 = (dpd) u02.get(i);
                    int C14 = pm.C1(dpdVar2.set.title, s34Var4.R);
                    if (C14 < 0) {
                        String str4 = dpdVar2.set.short_name;
                        if (str4 != null && (C1 = pm.C1(str4, s34Var4.R)) >= 0 && (C1 == 0 || dpdVar2.set.short_name.charAt(C1 - 1) == ' ')) {
                            arrayList8.add(dpdVar2);
                            hashMap4.put(dpdVar2, Boolean.TRUE);
                        }
                    } else if (C14 == 0 || dpdVar2.set.title.charAt(C14 - 1) == ' ') {
                        arrayList8.add(dpdVar2);
                        hashMap5.put(dpdVar2, Integer.valueOf(C14));
                    }
                    i++;
                }
                runnable4.run();
                break;
            default:
                Runnable runnable5 = (Runnable) obj;
                s34 s34Var5 = r34Var.x;
                if (wx3.d(s34Var5.R)) {
                    gce gceVar = new gce();
                    gceVar.emoticon = r34Var.a;
                    gceVar.hash = 0L;
                    s34Var5.P = ConnectionsManager.getInstance(s34Var5.U.g1).sendRequest(gceVar, new wo0((Object) r34Var, (Object) gceVar, (Object) runnable5, (byte) 24));
                    break;
                } else {
                    runnable5.run();
                    break;
                }
        }
    }
}
