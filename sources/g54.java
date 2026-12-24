// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getStickers;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g54 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h54 b;

    public /* synthetic */ g54(h54 h54Var, byte b) {
        this.a = b;
        this.b = h54Var;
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
    @Override // cqc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        LongSparseArray longSparseArray;
        int C1;
        int C12;
        byte b = this.a;
        int i = 0;
        h54 h54Var = this.b;
        switch (b) {
            case 0:
                h54Var.a((Runnable) obj, true);
                break;
            case 1:
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList = h54Var.s;
                LongSparseArray longSparseArray2 = h54Var.w;
                i54 i54Var = h54Var.x;
                n54 n54Var = i54Var.R;
                HashMap hashMap = uz6.e0(n54Var.d1).e0;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (ArrayList arrayList3 : hashMap.values()) {
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Document document = (TLRPC.Document) obj2;
                        if (!hashSet.contains(Long.valueOf(document.id)) && fc7.g4(document)) {
                            hashSet.add(Long.valueOf(document.id));
                            arrayList2.add(document);
                            longSparseArray2.put(document.id, document);
                        }
                    }
                }
                ArrayList arrayList4 = uz6.e0(n54Var.d1).t0[0];
                int size2 = arrayList4.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj3 = arrayList4.get(i3);
                    i3++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj3;
                    TLRPC.Document document2 = stickerSetCovered.cover;
                    if (document2 != null && !hashSet.contains(Long.valueOf(document2.id)) && fc7.g4(stickerSetCovered.cover)) {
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
                            if (hashSet.contains(Long.valueOf(document5.id)) || !fc7.g4(document5)) {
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
                    h54Var.f.put(arrayList, i54Var.O);
                    h54Var.h.add(arrayList);
                }
                runnable.run();
                break;
            case 2:
                h54Var.a((Runnable) obj, false);
                break;
            case 3:
                uz6.e0(h54Var.x.R.d1).c2(false, h54Var.a, new nx1(h54Var, (Runnable) obj, (byte) 22));
                break;
            case 4:
                Runnable runnable2 = (Runnable) obj;
                i54 i54Var2 = h54Var.x;
                ArrayList arrayList6 = h54Var.s;
                if (h54Var.a.length() <= 14) {
                    HashMap hashMap2 = uz6.e0(i54Var2.R.d1).e0;
                    String str = h54Var.a;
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
                            h54Var.w.put(document6.id, document6);
                            i++;
                        }
                        h54Var.f.put(arrayList6, i54Var2.O);
                        h54Var.h.add(arrayList6);
                    }
                }
                runnable2.run();
                break;
            case 5:
                Runnable runnable3 = (Runnable) obj;
                i54 i54Var3 = h54Var.x;
                n54 n54Var2 = i54Var3.R;
                int i8 = n54Var2.d1;
                HashMap hashMap3 = uz6.e0(n54Var2.d1).e0;
                if (hashMap3 != null && !hashMap3.isEmpty() && h54Var.a.length() > 1) {
                    String[] H0 = bm.H0();
                    if (!Arrays.equals(n54Var2.X0, H0)) {
                        uz6.e0(i8).P(H0, false);
                    }
                    n54Var2.X0 = H0;
                    uz6.e0(i8).X(n54Var2.X0, i54Var3.O, true, new tw2((Object) h54Var, (Object) hashMap3, (Object) runnable3, (byte) 10), false);
                    break;
                } else {
                    runnable3.run();
                    break;
                }
                break;
            case 6:
                Runnable runnable4 = (Runnable) obj;
                HashMap hashMap4 = h54Var.d;
                HashMap hashMap5 = h54Var.e;
                ArrayList arrayList8 = h54Var.c;
                i54 i54Var4 = h54Var.x;
                n54 n54Var3 = i54Var4.R;
                ArrayList u0 = uz6.e0(n54Var3.d1).u0(0);
                int i9 = n54Var3.d1;
                pk7.u1(i9).w0(u0);
                int size5 = u0.size();
                for (int i10 = 0; i10 < size5; i10++) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u0.get(i10);
                    int C13 = bm.C1(tL_messages_stickerSet.set.title, i54Var4.O);
                    if (C13 < 0) {
                        String str3 = tL_messages_stickerSet.set.short_name;
                        if (str3 != null && (C12 = bm.C1(str3, i54Var4.O)) >= 0 && (C12 == 0 || tL_messages_stickerSet.set.short_name.charAt(C12 - 1) == ' ')) {
                            arrayList8.add(tL_messages_stickerSet);
                            hashMap4.put(tL_messages_stickerSet, Boolean.TRUE);
                        }
                    } else if (C13 == 0 || tL_messages_stickerSet.set.title.charAt(C13 - 1) == ' ') {
                        arrayList8.add(tL_messages_stickerSet);
                        hashMap5.put(tL_messages_stickerSet, Integer.valueOf(C13));
                    }
                }
                ArrayList u02 = uz6.e0(i9).u0(3);
                pk7.u1(i9).w0(u02);
                int size6 = u02.size();
                while (i < size6) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u02.get(i);
                    int C14 = bm.C1(tL_messages_stickerSet2.set.title, i54Var4.O);
                    if (C14 < 0) {
                        String str4 = tL_messages_stickerSet2.set.short_name;
                        if (str4 != null && (C1 = bm.C1(str4, i54Var4.O)) >= 0 && (C1 == 0 || tL_messages_stickerSet2.set.short_name.charAt(C1 - 1) == ' ')) {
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
                i54 i54Var5 = h54Var.x;
                if (sy3.d(i54Var5.O)) {
                    TLMethod_messages_getStickers tLMethod_messages_getStickers = new TLMethod_messages_getStickers();
                    tLMethod_messages_getStickers.emoticon = h54Var.a;
                    tLMethod_messages_getStickers.hash = 0L;
                    i54Var5.M = ConnectionsManager.getInstance(i54Var5.R.d1).sendRequest(tLMethod_messages_getStickers, new mo0((Object) h54Var, (Object) tLMethod_messages_getStickers, (Object) runnable5, (byte) 24));
                    break;
                } else {
                    runnable5.run();
                    break;
                }
        }
    }
}
