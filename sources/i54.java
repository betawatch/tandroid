// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i54 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j54 b;

    public /* synthetic */ i54(j54 j54Var, byte b) {
        this.a = b;
        this.b = j54Var;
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
    @Override // cnc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        LongSparseArray longSparseArray;
        int B1;
        int B12;
        byte b = this.a;
        int i = 0;
        j54 j54Var = this.b;
        switch (b) {
            case 0:
                j54Var.a((Runnable) obj, true);
                break;
            case 1:
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList = j54Var.s;
                LongSparseArray longSparseArray2 = j54Var.w;
                k54 k54Var = j54Var.x;
                p54 p54Var = k54Var.R;
                HashMap hashMap = sy6.d0(p54Var.d1).e0;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (ArrayList arrayList3 : hashMap.values()) {
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Document document = (TLRPC.Document) obj2;
                        if (!hashSet.contains(Long.valueOf(document.id)) && db7.Y3(document)) {
                            hashSet.add(Long.valueOf(document.id));
                            arrayList2.add(document);
                            longSparseArray2.put(document.id, document);
                        }
                    }
                }
                ArrayList arrayList4 = sy6.d0(p54Var.d1).t0[0];
                int size2 = arrayList4.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj3 = arrayList4.get(i3);
                    i3++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj3;
                    TLRPC.Document document2 = stickerSetCovered.cover;
                    if (document2 != null && !hashSet.contains(Long.valueOf(document2.id)) && db7.Y3(stickerSetCovered.cover)) {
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
                            if (hashSet.contains(Long.valueOf(document5.id)) || !db7.Y3(document5)) {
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
                    j54Var.f.put(arrayList, k54Var.O);
                    j54Var.h.add(arrayList);
                }
                runnable.run();
                break;
            case 2:
                j54Var.a((Runnable) obj, false);
                break;
            case 3:
                sy6.d0(j54Var.x.R.d1).b2(false, j54Var.a, new ux1(j54Var, (Runnable) obj, (byte) 21));
                break;
            case 4:
                Runnable runnable2 = (Runnable) obj;
                k54 k54Var2 = j54Var.x;
                ArrayList arrayList6 = j54Var.s;
                if (j54Var.a.length() <= 14) {
                    HashMap hashMap2 = sy6.d0(k54Var2.R.d1).e0;
                    String str = j54Var.a;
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
                            j54Var.w.put(document6.id, document6);
                            i++;
                        }
                        j54Var.f.put(arrayList6, k54Var2.O);
                        j54Var.h.add(arrayList6);
                    }
                }
                runnable2.run();
                break;
            case 5:
                Runnable runnable3 = (Runnable) obj;
                k54 k54Var3 = j54Var.x;
                p54 p54Var2 = k54Var3.R;
                int i8 = p54Var2.d1;
                HashMap hashMap3 = sy6.d0(p54Var2.d1).e0;
                if (hashMap3 != null && !hashMap3.isEmpty() && j54Var.a.length() > 1) {
                    String[] G0 = bm.G0();
                    if (!Arrays.equals(p54Var2.X0, G0)) {
                        sy6.d0(i8).O(G0, false);
                    }
                    p54Var2.X0 = G0;
                    sy6.d0(i8).W(p54Var2.X0, k54Var3.O, true, new ww2((Object) j54Var, (Object) hashMap3, (Object) runnable3, (byte) 10), false);
                    break;
                } else {
                    runnable3.run();
                    break;
                }
                break;
            case 6:
                Runnable runnable4 = (Runnable) obj;
                HashMap hashMap4 = j54Var.d;
                HashMap hashMap5 = j54Var.e;
                ArrayList arrayList8 = j54Var.c;
                k54 k54Var4 = j54Var.x;
                p54 p54Var3 = k54Var4.R;
                ArrayList t0 = sy6.d0(p54Var3.d1).t0(0);
                int i9 = p54Var3.d1;
                oj7.s1(i9).w0(t0);
                int size5 = t0.size();
                for (int i10 = 0; i10 < size5; i10++) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i10);
                    int B13 = bm.B1(tL_messages_stickerSet.set.title, k54Var4.O);
                    if (B13 < 0) {
                        String str3 = tL_messages_stickerSet.set.short_name;
                        if (str3 != null && (B12 = bm.B1(str3, k54Var4.O)) >= 0 && (B12 == 0 || tL_messages_stickerSet.set.short_name.charAt(B12 - 1) == ' ')) {
                            arrayList8.add(tL_messages_stickerSet);
                            hashMap4.put(tL_messages_stickerSet, Boolean.TRUE);
                        }
                    } else if (B13 == 0 || tL_messages_stickerSet.set.title.charAt(B13 - 1) == ' ') {
                        arrayList8.add(tL_messages_stickerSet);
                        hashMap5.put(tL_messages_stickerSet, Integer.valueOf(B13));
                    }
                }
                ArrayList t02 = sy6.d0(i9).t0(3);
                oj7.s1(i9).w0(t02);
                int size6 = t02.size();
                while (i < size6) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t02.get(i);
                    int B14 = bm.B1(tL_messages_stickerSet2.set.title, k54Var4.O);
                    if (B14 < 0) {
                        String str4 = tL_messages_stickerSet2.set.short_name;
                        if (str4 != null && (B1 = bm.B1(str4, k54Var4.O)) >= 0 && (B1 == 0 || tL_messages_stickerSet2.set.short_name.charAt(B1 - 1) == ' ')) {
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
                k54 k54Var5 = j54Var.x;
                if (ry3.d(k54Var5.O)) {
                    TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                    tL_messages_getStickers.emoticon = j54Var.a;
                    tL_messages_getStickers.hash = 0L;
                    k54Var5.M = ConnectionsManager.getInstance(k54Var5.R.d1).sendRequest(tL_messages_getStickers, new oo0((Object) j54Var, (Object) tL_messages_getStickers, (Object) runnable5, (byte) 24));
                    break;
                } else {
                    runnable5.run();
                    break;
                }
        }
    }
}
