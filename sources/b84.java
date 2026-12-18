// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b84 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c84 b;

    public /* synthetic */ b84(c84 c84Var, byte b) {
        this.a = b;
        this.b = c84Var;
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
    @Override // yvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        LongSparseArray longSparseArray;
        int B1;
        int B12;
        byte b = this.a;
        int i = 0;
        c84 c84Var = this.b;
        switch (b) {
            case 0:
                c84Var.b((Runnable) obj, true);
                break;
            case 1:
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList = c84Var.s;
                LongSparseArray longSparseArray2 = c84Var.w;
                d84 d84Var = c84Var.x;
                i84 i84Var = d84Var.U;
                HashMap hashMap = l47.d0(i84Var.g1).h0;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (ArrayList arrayList3 : hashMap.values()) {
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Document document = (TLRPC.Document) obj2;
                        if (!hashSet.contains(Long.valueOf(document.id)) && ug7.b4(document)) {
                            hashSet.add(Long.valueOf(document.id));
                            arrayList2.add(document);
                            longSparseArray2.put(document.id, document);
                        }
                    }
                }
                ArrayList arrayList4 = l47.d0(i84Var.g1).w0[0];
                int size2 = arrayList4.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj3 = arrayList4.get(i3);
                    i3++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj3;
                    TLRPC.Document document2 = stickerSetCovered.cover;
                    if (document2 != null && !hashSet.contains(Long.valueOf(document2.id)) && ug7.b4(stickerSetCovered.cover)) {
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
                            if (hashSet.contains(Long.valueOf(document5.id)) || !ug7.b4(document5)) {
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
                    c84Var.f.put(arrayList, d84Var.R);
                    c84Var.h.add(arrayList);
                }
                runnable.run();
                break;
            case 2:
                c84Var.b((Runnable) obj, false);
                break;
            case 3:
                l47.d0(c84Var.x.U.g1).b2(false, c84Var.a, new py1(c84Var, (Runnable) obj, (byte) 21));
                break;
            case 4:
                Runnable runnable2 = (Runnable) obj;
                d84 d84Var2 = c84Var.x;
                ArrayList arrayList6 = c84Var.s;
                if (c84Var.a.length() <= 14) {
                    HashMap hashMap2 = l47.d0(d84Var2.U.g1).h0;
                    String str = c84Var.a;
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
                            c84Var.w.put(document6.id, document6);
                            i++;
                        }
                        c84Var.f.put(arrayList6, d84Var2.R);
                        c84Var.h.add(arrayList6);
                    }
                }
                runnable2.run();
                break;
            case 5:
                Runnable runnable3 = (Runnable) obj;
                d84 d84Var3 = c84Var.x;
                i84 i84Var2 = d84Var3.U;
                int i8 = i84Var2.g1;
                HashMap hashMap3 = l47.d0(i84Var2.g1).h0;
                if (hashMap3 != null && !hashMap3.isEmpty() && c84Var.a.length() > 1) {
                    String[] G0 = cm.G0();
                    if (!Arrays.equals(i84Var2.a1, G0)) {
                        l47.d0(i8).O(G0, false);
                    }
                    i84Var2.a1 = G0;
                    l47.d0(i8).W(i84Var2.a1, d84Var3.R, true, new by2((Object) c84Var, (Object) hashMap3, (Object) runnable3, (byte) 10), false);
                    break;
                } else {
                    runnable3.run();
                    break;
                }
                break;
            case 6:
                Runnable runnable4 = (Runnable) obj;
                HashMap hashMap4 = c84Var.d;
                HashMap hashMap5 = c84Var.e;
                ArrayList arrayList8 = c84Var.c;
                d84 d84Var4 = c84Var.x;
                i84 i84Var3 = d84Var4.U;
                ArrayList t0 = l47.d0(i84Var3.g1).t0(0);
                int i9 = i84Var3.g1;
                ep7.s1(i9).w0(t0);
                int size5 = t0.size();
                for (int i10 = 0; i10 < size5; i10++) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i10);
                    int B13 = cm.B1(tL_messages_stickerSet.set.title, d84Var4.R);
                    if (B13 < 0) {
                        String str3 = tL_messages_stickerSet.set.short_name;
                        if (str3 != null && (B12 = cm.B1(str3, d84Var4.R)) >= 0 && (B12 == 0 || tL_messages_stickerSet.set.short_name.charAt(B12 - 1) == ' ')) {
                            arrayList8.add(tL_messages_stickerSet);
                            hashMap4.put(tL_messages_stickerSet, Boolean.TRUE);
                        }
                    } else if (B13 == 0 || tL_messages_stickerSet.set.title.charAt(B13 - 1) == ' ') {
                        arrayList8.add(tL_messages_stickerSet);
                        hashMap5.put(tL_messages_stickerSet, Integer.valueOf(B13));
                    }
                }
                ArrayList t02 = l47.d0(i9).t0(3);
                ep7.s1(i9).w0(t02);
                int size6 = t02.size();
                while (i < size6) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t02.get(i);
                    int B14 = cm.B1(tL_messages_stickerSet2.set.title, d84Var4.R);
                    if (B14 < 0) {
                        String str4 = tL_messages_stickerSet2.set.short_name;
                        if (str4 != null && (B1 = cm.B1(str4, d84Var4.R)) >= 0 && (B1 == 0 || tL_messages_stickerSet2.set.short_name.charAt(B1 - 1) == ' ')) {
                            arrayList8.add(tL_messages_stickerSet2);
                            hashMap4.put(tL_messages_stickerSet2, Boolean.TRUE);
                        }
                    } else if (B14 == 0 || tL_messages_stickerSet2.set.title.charAt(B14 - 1) == ' ') {
                        arrayList8.add(tL_messages_stickerSet2);
                        hashMap5.put(tL_messages_stickerSet2, Integer.valueOf(B14));
                    }
                    i++;
                }
                runnable4.run();
                break;
            default:
                Runnable runnable5 = (Runnable) obj;
                d84 d84Var5 = c84Var.x;
                if (m14.d(d84Var5.R)) {
                    TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                    tL_messages_getStickers.emoticon = c84Var.a;
                    tL_messages_getStickers.hash = 0L;
                    d84Var5.P = ConnectionsManager.getInstance(d84Var5.U.g1).sendRequest(tL_messages_getStickers, new ep0((Object) c84Var, (Object) tL_messages_getStickers, (Object) runnable5, (byte) 24));
                    break;
                } else {
                    runnable5.run();
                    break;
                }
        }
    }
}
