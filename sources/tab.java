// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class tab implements Runnable {
    public final /* synthetic */ uab a;

    public tab(uab uabVar) {
        this.a = uabVar;
    }

    public final void a() {
        uab uabVar = this.a;
        if (uabVar.R) {
            return;
        }
        uabVar.R = true;
        uabVar.J.clear();
        uabVar.K.clear();
        uabVar.G.clear();
        uabVar.F.clear();
        uabVar.H.clear();
        uabVar.I.clear();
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
        int z1;
        HashMap hashMap;
        int z12;
        int i3;
        String str;
        uab uabVar = this.a;
        HashMap hashMap2 = uabVar.H;
        HashMap hashMap3 = uabVar.I;
        HashMap hashMap4 = uabVar.J;
        ArrayList arrayList = uabVar.G;
        pbc pbcVar = uabVar.e;
        int i4 = uabVar.c;
        if (TextUtils.isEmpty(uabVar.S)) {
            return;
        }
        hl2 progressDrawable = pbcVar.b.h.getProgressDrawable();
        progressDrawable.e = true;
        progressDrawable.b = System.currentTimeMillis();
        progressDrawable.invalidateSelf();
        uabVar.R = false;
        int i5 = uabVar.Q + 1;
        uabVar.Q = i5;
        ArrayList arrayList2 = new ArrayList(0);
        LongSparseArray longSparseArray = new LongSparseArray(0);
        HashMap hashMap5 = hw6.d0(i4).e0;
        if (uabVar.S.length() <= 14) {
            String str2 = uabVar.S;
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
                hashMap4.put(arrayList2, uabVar.S);
                uabVar.K.add(arrayList2);
            }
        } else {
            i = i4;
            i2 = 1;
        }
        if (hashMap5 != null && !hashMap5.isEmpty() && uabVar.S.length() > i2) {
            String[] G0 = ol.G0();
            if (!Arrays.equals(pbcVar.a.b(), G0)) {
                hw6.d0(i).O(G0, false);
            }
            pbcVar.a.i(G0);
            hw6.d0(i).W(pbcVar.a.b(), uabVar.S, false, new jf(this, i5, hashMap5, (byte) 19), false);
        }
        ArrayList t0 = hw6.d0(i).t0(0);
        int size2 = t0.size();
        int i11 = 0;
        while (i11 < size2) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i11);
            int z13 = ol.z1(tL_messages_stickerSet.set.title, uabVar.S);
            if (z13 >= 0) {
                if (z13 != 0) {
                    hashMap = hashMap4;
                    if (tL_messages_stickerSet.set.title.charAt(z13 - 1) != ' ') {
                    }
                } else {
                    hashMap = hashMap4;
                }
                a();
                arrayList.add(tL_messages_stickerSet);
                hashMap3.put(tL_messages_stickerSet, Integer.valueOf(z13));
            } else {
                hashMap = hashMap4;
                String str3 = tL_messages_stickerSet.set.short_name;
                if (str3 != null && (z12 = ol.z1(str3, uabVar.S)) >= 0 && (z12 == 0 || tL_messages_stickerSet.set.short_name.charAt(z12 - 1) == ' ')) {
                    a();
                    arrayList.add(tL_messages_stickerSet);
                    hashMap2.put(tL_messages_stickerSet, Boolean.TRUE);
                }
            }
            i11++;
            hashMap4 = hashMap;
        }
        HashMap hashMap6 = hashMap4;
        ArrayList t02 = hw6.d0(i).t0(3);
        int size3 = t02.size();
        for (int i12 = 0; i12 < size3; i12++) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t02.get(i12);
            int z14 = ol.z1(tL_messages_stickerSet2.set.title, uabVar.S);
            if (z14 < 0) {
                String str4 = tL_messages_stickerSet2.set.short_name;
                if (str4 != null && (z1 = ol.z1(str4, uabVar.S)) >= 0 && (z1 == 0 || tL_messages_stickerSet2.set.short_name.charAt(z1 - 1) == ' ')) {
                    a();
                    arrayList.add(tL_messages_stickerSet2);
                    hashMap2.put(tL_messages_stickerSet2, Boolean.TRUE);
                }
            } else if (z14 == 0 || tL_messages_stickerSet2.set.title.charAt(z14 - 1) == ' ') {
                a();
                arrayList.add(tL_messages_stickerSet2);
                hashMap3.put(tL_messages_stickerSet2, Integer.valueOf(z14));
            }
        }
        if (!arrayList.isEmpty() || !hashMap6.isEmpty()) {
            pbcVar.b(true);
        }
        TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = new TLRPC.TL_messages_searchStickerSets();
        tL_messages_searchStickerSets.q = uabVar.S;
        uabVar.O = ConnectionsManager.getInstance(i).sendRequest(tL_messages_searchStickerSets, new zxa(this, tL_messages_searchStickerSets, (byte) 8));
        if (sx3.h(uabVar.S)) {
            TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
            tL_messages_getStickers.emoticon = uabVar.S;
            tL_messages_getStickers.hash = 0L;
            uabVar.P = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getStickers, new yu0((Object) this, (Object) tL_messages_getStickers, (Object) arrayList2, (Object) longSparseArray, (byte) 25));
        }
        uabVar.f();
    }
}
