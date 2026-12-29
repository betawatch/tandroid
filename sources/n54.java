// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class n54 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o54 b;

    public /* synthetic */ n54(o54 o54Var, byte b) {
        this.a = b;
        this.b = o54Var;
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
    @Override // ubf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        LongSparseArray longSparseArray;
        int C1;
        int C12;
        byte b = this.a;
        int i = 0;
        o54 o54Var = this.b;
        switch (b) {
            case 0:
                o54Var.a((Runnable) obj, true);
                break;
            case 1:
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList = o54Var.s;
                LongSparseArray longSparseArray2 = o54Var.w;
                p54 p54Var = o54Var.x;
                u54 u54Var = p54Var.U;
                HashMap hashMap = zz6.e0(u54Var.g1).h0;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (ArrayList arrayList3 : hashMap.values()) {
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Document document = (TLRPC.Document) obj2;
                        if (!hashSet.contains(Long.valueOf(document.id)) && dc7.k4(document)) {
                            hashSet.add(Long.valueOf(document.id));
                            arrayList2.add(document);
                            longSparseArray2.put(document.id, document);
                        }
                    }
                }
                ArrayList arrayList4 = zz6.e0(u54Var.g1).w0[0];
                int size2 = arrayList4.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj3 = arrayList4.get(i3);
                    i3++;
                    juc jucVar = (juc) obj3;
                    TLRPC.Document document2 = jucVar.cover;
                    if (document2 != null && !hashSet.contains(Long.valueOf(document2.id)) && dc7.k4(jucVar.cover)) {
                        hashSet.add(Long.valueOf(jucVar.cover.id));
                        arrayList2.add(jucVar.cover);
                        TLRPC.Document document3 = jucVar.cover;
                        longSparseArray2.put(document3.id, document3);
                    }
                    ArrayList<TLRPC.Document> arrayList5 = jucVar.covers;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        int i4 = i;
                        while (i4 < size3) {
                            TLRPC.Document document4 = arrayList5.get(i4);
                            i4++;
                            TLRPC.Document document5 = document4;
                            LongSparseArray longSparseArray3 = longSparseArray2;
                            if (hashSet.contains(Long.valueOf(document5.id)) || !dc7.k4(document5)) {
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
                    o54Var.f.put(arrayList, p54Var.R);
                    o54Var.h.add(arrayList);
                }
                runnable.run();
                break;
            case 2:
                o54Var.a((Runnable) obj, false);
                break;
            case 3:
                zz6.e0(o54Var.x.U.g1).c2(false, o54Var.a, new ox1(o54Var, (Runnable) obj, (byte) 22));
                break;
            case 4:
                Runnable runnable2 = (Runnable) obj;
                p54 p54Var2 = o54Var.x;
                ArrayList arrayList6 = o54Var.s;
                if (o54Var.a.length() <= 14) {
                    HashMap hashMap2 = zz6.e0(p54Var2.U.g1).h0;
                    String str = o54Var.a;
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
                            o54Var.w.put(document6.id, document6);
                            i++;
                        }
                        o54Var.f.put(arrayList6, p54Var2.R);
                        o54Var.h.add(arrayList6);
                    }
                }
                runnable2.run();
                break;
            case 5:
                Runnable runnable3 = (Runnable) obj;
                p54 p54Var3 = o54Var.x;
                u54 u54Var2 = p54Var3.U;
                int i8 = u54Var2.g1;
                HashMap hashMap3 = zz6.e0(u54Var2.g1).h0;
                if (hashMap3 != null && !hashMap3.isEmpty() && o54Var.a.length() > 1) {
                    String[] H0 = nm.H0();
                    if (!Arrays.equals(u54Var2.a1, H0)) {
                        zz6.e0(i8).P(H0, false);
                    }
                    u54Var2.a1 = H0;
                    zz6.e0(i8).X(u54Var2.a1, p54Var3.R, true, new fw2(o54Var, hashMap3, runnable3, (byte) 10), false);
                    break;
                } else {
                    runnable3.run();
                    break;
                }
                break;
            case 6:
                Runnable runnable4 = (Runnable) obj;
                HashMap hashMap4 = o54Var.d;
                HashMap hashMap5 = o54Var.e;
                ArrayList arrayList8 = o54Var.c;
                p54 p54Var4 = o54Var.x;
                u54 u54Var3 = p54Var4.U;
                ArrayList u0 = zz6.e0(u54Var3.g1).u0(0);
                int i9 = u54Var3.g1;
                mk7.w1(i9).x0(u0);
                int size5 = u0.size();
                for (int i10 = 0; i10 < size5; i10++) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u0.get(i10);
                    int C13 = nm.C1(tL_messages_stickerSet.set.title, p54Var4.R);
                    if (C13 < 0) {
                        String str3 = tL_messages_stickerSet.set.short_name;
                        if (str3 != null && (C12 = nm.C1(str3, p54Var4.R)) >= 0 && (C12 == 0 || tL_messages_stickerSet.set.short_name.charAt(C12 - 1) == ' ')) {
                            arrayList8.add(tL_messages_stickerSet);
                            hashMap4.put(tL_messages_stickerSet, Boolean.TRUE);
                        }
                    } else if (C13 == 0 || tL_messages_stickerSet.set.title.charAt(C13 - 1) == ' ') {
                        arrayList8.add(tL_messages_stickerSet);
                        hashMap5.put(tL_messages_stickerSet, Integer.valueOf(C13));
                    }
                }
                ArrayList u02 = zz6.e0(i9).u0(3);
                mk7.w1(i9).x0(u02);
                int size6 = u02.size();
                while (i < size6) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u02.get(i);
                    int C14 = nm.C1(tL_messages_stickerSet2.set.title, p54Var4.R);
                    if (C14 < 0) {
                        String str4 = tL_messages_stickerSet2.set.short_name;
                        if (str4 != null && (C1 = nm.C1(str4, p54Var4.R)) >= 0 && (C1 == 0 || tL_messages_stickerSet2.set.short_name.charAt(C1 - 1) == ' ')) {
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
                p54 p54Var5 = o54Var.x;
                if (oz3.d(p54Var5.R)) {
                    f3e f3eVar = new f3e();
                    f3eVar.emoticon = o54Var.a;
                    f3eVar.hash = 0L;
                    p54Var5.P = ConnectionsManager.getInstance(p54Var5.U.g1).sendRequest(f3eVar, new dp0((Object) o54Var, (Object) f3eVar, (Object) runnable5, (byte) 24));
                    break;
                } else {
                    runnable5.run();
                    break;
                }
        }
    }
}
