// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b94 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c94 b;

    public /* synthetic */ b94(c94 c94Var, byte b) {
        this.a = b;
        this.b = c94Var;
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
    @Override // ege
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        LongSparseArray longSparseArray;
        int C1;
        int C12;
        byte b = this.a;
        int i = 0;
        c94 c94Var = this.b;
        switch (b) {
            case 0:
                c94Var.a((Runnable) obj, true);
                break;
            case 1:
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList = c94Var.s;
                LongSparseArray longSparseArray2 = c94Var.w;
                d94 d94Var = c94Var.x;
                i94 i94Var = d94Var.U;
                HashMap hashMap = c57.e0(i94Var.g1).h0;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (ArrayList arrayList3 : hashMap.values()) {
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Document document = (TLRPC.Document) obj2;
                        if (!hashSet.contains(Long.valueOf(document.id)) && hh7.i4(document)) {
                            hashSet.add(Long.valueOf(document.id));
                            arrayList2.add(document);
                            longSparseArray2.put(document.id, document);
                        }
                    }
                }
                ArrayList arrayList4 = c57.e0(i94Var.g1).w0[0];
                int size2 = arrayList4.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj3 = arrayList4.get(i3);
                    i3++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj3;
                    TLRPC.Document document2 = stickerSetCovered.cover;
                    if (document2 != null && !hashSet.contains(Long.valueOf(document2.id)) && hh7.i4(stickerSetCovered.cover)) {
                        hashSet.add(Long.valueOf(stickerSetCovered.cover.id));
                        arrayList2.add(stickerSetCovered.cover);
                        TLRPC.Document document3 = stickerSetCovered.cover;
                        longSparseArray2.put(document3.id, document3);
                    }
                    ArrayList<TLRPC.Document> arrayList5 = stickerSetCovered.covers;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        int i4 = i;
                        while (i4 < size3) {
                            TLRPC.Document document4 = arrayList5.get(i4);
                            i4++;
                            TLRPC.Document document5 = document4;
                            LongSparseArray longSparseArray3 = longSparseArray2;
                            if (hashSet.contains(Long.valueOf(document5.id)) || !hh7.i4(document5)) {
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
                    c94Var.f.put(arrayList, d94Var.R);
                    c94Var.h.add(arrayList);
                }
                runnable.run();
                break;
            case 2:
                c94Var.a((Runnable) obj, false);
                break;
            case 3:
                c57.e0(c94Var.x.U.g1).c2(false, c94Var.a, new ow1(c94Var, (Runnable) obj, (byte) 23));
                break;
            case 4:
                Runnable runnable2 = (Runnable) obj;
                d94 d94Var2 = c94Var.x;
                ArrayList arrayList6 = c94Var.s;
                if (c94Var.a.length() <= 14) {
                    HashMap hashMap2 = c57.e0(d94Var2.U.g1).h0;
                    String str = c94Var.a;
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
                            c94Var.w.put(document6.id, document6);
                            i++;
                        }
                        c94Var.f.put(arrayList6, d94Var2.R);
                        c94Var.h.add(arrayList6);
                    }
                }
                runnable2.run();
                break;
            case 5:
                Runnable runnable3 = (Runnable) obj;
                d94 d94Var3 = c94Var.x;
                i94 i94Var2 = d94Var3.U;
                int i8 = i94Var2.g1;
                HashMap hashMap3 = c57.e0(i94Var2.g1).h0;
                if (hashMap3 != null && !hashMap3.isEmpty() && c94Var.a.length() > 1) {
                    String[] H0 = an.H0();
                    if (!Arrays.equals(i94Var2.a1, H0)) {
                        c57.e0(i8).P(H0, false);
                    }
                    i94Var2.a1 = H0;
                    c57.e0(i8).X(i94Var2.a1, d94Var3.R, true, new vy2(c94Var, hashMap3, runnable3, (byte) 10), false);
                    break;
                } else {
                    runnable3.run();
                    break;
                }
                break;
            case 6:
                Runnable runnable4 = (Runnable) obj;
                HashMap hashMap4 = c94Var.d;
                HashMap hashMap5 = c94Var.e;
                ArrayList arrayList8 = c94Var.c;
                d94 d94Var4 = c94Var.x;
                i94 i94Var3 = d94Var4.U;
                ArrayList u0 = c57.e0(i94Var3.g1).u0(0);
                int i9 = i94Var3.g1;
                wp7.w1(i9).x0(u0);
                int size5 = u0.size();
                for (int i10 = 0; i10 < size5; i10++) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u0.get(i10);
                    int C13 = an.C1(tL_messages_stickerSet.set.title, d94Var4.R);
                    if (C13 < 0) {
                        String str3 = tL_messages_stickerSet.set.short_name;
                        if (str3 != null && (C12 = an.C1(str3, d94Var4.R)) >= 0 && (C12 == 0 || tL_messages_stickerSet.set.short_name.charAt(C12 - 1) == ' ')) {
                            arrayList8.add(tL_messages_stickerSet);
                            hashMap4.put(tL_messages_stickerSet, Boolean.TRUE);
                        }
                    } else if (C13 == 0 || tL_messages_stickerSet.set.title.charAt(C13 - 1) == ' ') {
                        arrayList8.add(tL_messages_stickerSet);
                        hashMap5.put(tL_messages_stickerSet, Integer.valueOf(C13));
                    }
                }
                ArrayList u02 = c57.e0(i9).u0(3);
                wp7.w1(i9).x0(u02);
                int size6 = u02.size();
                while (i < size6) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u02.get(i);
                    int C14 = an.C1(tL_messages_stickerSet2.set.title, d94Var4.R);
                    if (C14 < 0) {
                        String str4 = tL_messages_stickerSet2.set.short_name;
                        if (str4 != null && (C1 = an.C1(str4, d94Var4.R)) >= 0 && (C1 == 0 || tL_messages_stickerSet2.set.short_name.charAt(C1 - 1) == ' ')) {
                            arrayList8.add(tL_messages_stickerSet2);
                            hashMap4.put(tL_messages_stickerSet2, Boolean.TRUE);
                        }
                    } else if (C14 == 0 || tL_messages_stickerSet2.set.title.charAt(C14 - 1) == ' ') {
                        arrayList8.add(tL_messages_stickerSet2);
                        hashMap5.put(tL_messages_stickerSet2, Integer.valueOf(C14));
                    }
                    i++;
                }
                runnable4.run();
                break;
            default:
                Runnable runnable5 = (Runnable) obj;
                d94 d94Var5 = c94Var.x;
                if (o24.d(d94Var5.R)) {
                    a7d a7dVar = new a7d();
                    a7dVar.emoticon = c94Var.a;
                    a7dVar.hash = 0L;
                    d94Var5.P = ConnectionsManager.getInstance(d94Var5.U.g1).sendRequest(a7dVar, new aq0((Object) c94Var, (Object) a7dVar, (Object) runnable5, (byte) 24));
                    break;
                } else {
                    runnable5.run();
                    break;
                }
        }
    }
}
