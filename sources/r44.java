// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class r44 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s44 b;

    public /* synthetic */ r44(s44 s44Var, byte b) {
        this.a = b;
        this.b = s44Var;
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
    @Override // xkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        LongSparseArray longSparseArray;
        int B1;
        int B12;
        byte b = this.a;
        int i = 0;
        s44 s44Var = this.b;
        switch (b) {
            case 0:
                s44Var.a((Runnable) obj, true);
                break;
            case 1:
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList = s44Var.s;
                LongSparseArray longSparseArray2 = s44Var.w;
                t44 t44Var = s44Var.x;
                y44 y44Var = t44Var.R;
                HashMap hashMap = rx6.d0(y44Var.d1).e0;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (ArrayList arrayList3 : hashMap.values()) {
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Document document = (TLRPC.Document) obj2;
                        if (!hashSet.contains(Long.valueOf(document.id)) && ca7.X3(document)) {
                            hashSet.add(Long.valueOf(document.id));
                            arrayList2.add(document);
                            longSparseArray2.put(document.id, document);
                        }
                    }
                }
                ArrayList arrayList4 = rx6.d0(y44Var.d1).t0[0];
                int size2 = arrayList4.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj3 = arrayList4.get(i3);
                    i3++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj3;
                    TLRPC.Document document2 = stickerSetCovered.cover;
                    if (document2 != null && !hashSet.contains(Long.valueOf(document2.id)) && ca7.X3(stickerSetCovered.cover)) {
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
                            if (hashSet.contains(Long.valueOf(document5.id)) || !ca7.X3(document5)) {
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
                    s44Var.f.put(arrayList, t44Var.O);
                    s44Var.h.add(arrayList);
                }
                runnable.run();
                break;
            case 2:
                s44Var.a((Runnable) obj, false);
                break;
            case 3:
                rx6.d0(s44Var.x.R.d1).b2(false, s44Var.a, new tx1(s44Var, (Runnable) obj, (byte) 21));
                break;
            case 4:
                Runnable runnable2 = (Runnable) obj;
                t44 t44Var2 = s44Var.x;
                ArrayList arrayList6 = s44Var.s;
                if (s44Var.a.length() <= 14) {
                    HashMap hashMap2 = rx6.d0(t44Var2.R.d1).e0;
                    String str = s44Var.a;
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
                            s44Var.w.put(document6.id, document6);
                            i++;
                        }
                        s44Var.f.put(arrayList6, t44Var2.O);
                        s44Var.h.add(arrayList6);
                    }
                }
                runnable2.run();
                break;
            case 5:
                Runnable runnable3 = (Runnable) obj;
                t44 t44Var3 = s44Var.x;
                y44 y44Var2 = t44Var3.R;
                int i8 = y44Var2.d1;
                HashMap hashMap3 = rx6.d0(y44Var2.d1).e0;
                if (hashMap3 != null && !hashMap3.isEmpty() && s44Var.a.length() > 1) {
                    String[] G0 = am.G0();
                    if (!Arrays.equals(y44Var2.X0, G0)) {
                        rx6.d0(i8).O(G0, false);
                    }
                    y44Var2.X0 = G0;
                    rx6.d0(i8).W(y44Var2.X0, t44Var3.O, true, new jw2((Object) s44Var, (Object) hashMap3, (Object) runnable3, (byte) 10), false);
                    break;
                } else {
                    runnable3.run();
                    break;
                }
                break;
            case 6:
                Runnable runnable4 = (Runnable) obj;
                HashMap hashMap4 = s44Var.d;
                HashMap hashMap5 = s44Var.e;
                ArrayList arrayList8 = s44Var.c;
                t44 t44Var4 = s44Var.x;
                y44 y44Var3 = t44Var4.R;
                ArrayList t0 = rx6.d0(y44Var3.d1).t0(0);
                int i9 = y44Var3.d1;
                li7.s1(i9).w0(t0);
                int size5 = t0.size();
                for (int i10 = 0; i10 < size5; i10++) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i10);
                    int B13 = am.B1(tL_messages_stickerSet.set.title, t44Var4.O);
                    if (B13 < 0) {
                        String str3 = tL_messages_stickerSet.set.short_name;
                        if (str3 != null && (B12 = am.B1(str3, t44Var4.O)) >= 0 && (B12 == 0 || tL_messages_stickerSet.set.short_name.charAt(B12 - 1) == ' ')) {
                            arrayList8.add(tL_messages_stickerSet);
                            hashMap4.put(tL_messages_stickerSet, Boolean.TRUE);
                        }
                    } else if (B13 == 0 || tL_messages_stickerSet.set.title.charAt(B13 - 1) == ' ') {
                        arrayList8.add(tL_messages_stickerSet);
                        hashMap5.put(tL_messages_stickerSet, Integer.valueOf(B13));
                    }
                }
                ArrayList t02 = rx6.d0(i9).t0(3);
                li7.s1(i9).w0(t02);
                int size6 = t02.size();
                while (i < size6) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t02.get(i);
                    int B14 = am.B1(tL_messages_stickerSet2.set.title, t44Var4.O);
                    if (B14 < 0) {
                        String str4 = tL_messages_stickerSet2.set.short_name;
                        if (str4 != null && (B1 = am.B1(str4, t44Var4.O)) >= 0 && (B1 == 0 || tL_messages_stickerSet2.set.short_name.charAt(B1 - 1) == ' ')) {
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
                t44 t44Var5 = s44Var.x;
                if (ay3.d(t44Var5.O)) {
                    TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                    tL_messages_getStickers.emoticon = s44Var.a;
                    tL_messages_getStickers.hash = 0L;
                    t44Var5.M = ConnectionsManager.getInstance(t44Var5.R.d1).sendRequest(tL_messages_getStickers, new oo0((Object) s44Var, (Object) tL_messages_getStickers, (Object) runnable5, (byte) 24));
                    break;
                } else {
                    runnable5.run();
                    break;
                }
        }
    }
}
