// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getStickers;
import org.telegram.tlgen.TLMethod_messages_searchStickerSets;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class tgb implements Runnable {
    public final /* synthetic */ ugb a;

    public tgb(ugb ugbVar) {
        this.a = ugbVar;
    }

    public final void a() {
        ugb ugbVar = this.a;
        if (ugbVar.R) {
            return;
        }
        ugbVar.R = true;
        ugbVar.J.clear();
        ugbVar.K.clear();
        ugbVar.G.clear();
        ugbVar.F.clear();
        ugbVar.H.clear();
        ugbVar.I.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007d, code lost:
    
        if (r14.charAt(r7) <= 57343) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009a, code lost:
    
        if (r14.charAt(r7) != 9794) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v27, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v37, types: [java.lang.CharSequence] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int C1;
        HashMap hashMap;
        int C12;
        int i3;
        String str;
        ugb ugbVar = this.a;
        HashMap hashMap2 = ugbVar.H;
        HashMap hashMap3 = ugbVar.I;
        HashMap hashMap4 = ugbVar.J;
        ArrayList arrayList = ugbVar.G;
        ric ricVar = ugbVar.e;
        int i4 = ugbVar.c;
        if (TextUtils.isEmpty(ugbVar.S)) {
            return;
        }
        cm2 progressDrawable = ricVar.b.h.getProgressDrawable();
        progressDrawable.e = true;
        progressDrawable.b = System.currentTimeMillis();
        progressDrawable.invalidateSelf();
        ugbVar.R = false;
        int i5 = ugbVar.Q + 1;
        ugbVar.Q = i5;
        ArrayList arrayList2 = new ArrayList(0);
        LongSparseArray longSparseArray = new LongSparseArray(0);
        HashMap hashMap5 = uz6.e0(i4).e0;
        if (ugbVar.S.length() <= 14) {
            String str2 = ugbVar.S;
            int length = str2.length();
            i2 = 1;
            int i6 = 0;
            while (i6 < length) {
                int i7 = i4;
                if (i6 < length - 1) {
                    if (str2.charAt(i6) == 55356) {
                        int i8 = i6 + 1;
                        i3 = length;
                        if (str2.charAt(i8) >= 57339) {
                        }
                    } else {
                        i3 = length;
                    }
                    if (str2.charAt(i6) == 8205) {
                        int i9 = i6 + 1;
                        if (str2.charAt(i9) != 9792) {
                        }
                        length = i3 - 2;
                        str = TextUtils.concat(str2.subSequence(0, i6), str2.subSequence(i6 + 2, str2.length()));
                        i6--;
                        str2 = str;
                        i6++;
                        i4 = i7;
                    }
                } else {
                    i3 = length;
                }
                if (str2.charAt(i6) == 65039) {
                    length = i3 - 1;
                    str = TextUtils.concat(str2.subSequence(0, i6), str2.subSequence(i6 + 1, str2.length()));
                    i6--;
                    str2 = str;
                    i6++;
                    i4 = i7;
                } else {
                    length = i3;
                    i6++;
                    i4 = i7;
                }
            }
            i = i4;
            ArrayList arrayList3 = hashMap5 != null ? (ArrayList) hashMap5.get(str2.toString()) : null;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                a();
                arrayList2.addAll(arrayList3);
                int i10 = 0;
                for (int size = arrayList3.size(); i10 < size; size = size) {
                    TLRPC.Document document = (TLRPC.Document) arrayList3.get(i10);
                    longSparseArray.put(document.id, document);
                    i10++;
                    arrayList3 = arrayList3;
                }
                hashMap4.put(arrayList2, ugbVar.S);
                ugbVar.K.add(arrayList2);
            }
        } else {
            i = i4;
            i2 = 1;
        }
        if (hashMap5 != null && !hashMap5.isEmpty() && ugbVar.S.length() > i2) {
            String[] H0 = bm.H0();
            if (!Arrays.equals(ricVar.a.b(), H0)) {
                uz6.e0(i).P(H0, false);
            }
            ricVar.a.i(H0);
            uz6.e0(i).X(ricVar.a.b(), ugbVar.S, false, new wf(this, i5, hashMap5, (byte) 19), false);
        }
        ArrayList u0 = uz6.e0(i).u0(0);
        int size2 = u0.size();
        int i11 = 0;
        while (i11 < size2) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u0.get(i11);
            int C13 = bm.C1(tL_messages_stickerSet.set.title, ugbVar.S);
            if (C13 >= 0) {
                if (C13 != 0) {
                    hashMap = hashMap4;
                    if (tL_messages_stickerSet.set.title.charAt(C13 - 1) != ' ') {
                    }
                } else {
                    hashMap = hashMap4;
                }
                a();
                arrayList.add(tL_messages_stickerSet);
                hashMap3.put(tL_messages_stickerSet, Integer.valueOf(C13));
            } else {
                hashMap = hashMap4;
                String str3 = tL_messages_stickerSet.set.short_name;
                if (str3 != null && (C12 = bm.C1(str3, ugbVar.S)) >= 0 && (C12 == 0 || tL_messages_stickerSet.set.short_name.charAt(C12 - 1) == ' ')) {
                    a();
                    arrayList.add(tL_messages_stickerSet);
                    hashMap2.put(tL_messages_stickerSet, Boolean.TRUE);
                }
            }
            i11++;
            hashMap4 = hashMap;
        }
        HashMap hashMap6 = hashMap4;
        ArrayList u02 = uz6.e0(i).u0(3);
        int size3 = u02.size();
        for (int i12 = 0; i12 < size3; i12++) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u02.get(i12);
            int C14 = bm.C1(tL_messages_stickerSet2.set.title, ugbVar.S);
            if (C14 < 0) {
                String str4 = tL_messages_stickerSet2.set.short_name;
                if (str4 != null && (C1 = bm.C1(str4, ugbVar.S)) >= 0 && (C1 == 0 || tL_messages_stickerSet2.set.short_name.charAt(C1 - 1) == ' ')) {
                    a();
                    arrayList.add(tL_messages_stickerSet2);
                    hashMap2.put(tL_messages_stickerSet2, Boolean.TRUE);
                }
            } else if (C14 == 0 || tL_messages_stickerSet2.set.title.charAt(C14 - 1) == ' ') {
                a();
                arrayList.add(tL_messages_stickerSet2);
                hashMap3.put(tL_messages_stickerSet2, Integer.valueOf(C14));
            }
        }
        if (!arrayList.isEmpty() || !hashMap6.isEmpty()) {
            ricVar.b(true);
        }
        TLMethod_messages_searchStickerSets tLMethod_messages_searchStickerSets = new TLMethod_messages_searchStickerSets();
        tLMethod_messages_searchStickerSets.q = ugbVar.S;
        ugbVar.O = ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_searchStickerSets, new nwa(this, tLMethod_messages_searchStickerSets, (byte) 12));
        if (sy3.h(ugbVar.S)) {
            TLMethod_messages_getStickers tLMethod_messages_getStickers = new TLMethod_messages_getStickers();
            tLMethod_messages_getStickers.emoticon = ugbVar.S;
            tLMethod_messages_getStickers.hash = 0L;
            ugbVar.P = ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getStickers, new fv0((Object) this, (Object) tLMethod_messages_getStickers, (Object) arrayList2, (Object) longSparseArray, (byte) 27));
        }
        ugbVar.f();
    }
}
