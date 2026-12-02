// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class aab implements Runnable {
    public final /* synthetic */ bab a;

    public aab(bab babVar) {
        this.a = babVar;
    }

    public final void a() {
        bab babVar = this.a;
        if (babVar.R) {
            return;
        }
        babVar.R = true;
        babVar.J.clear();
        babVar.K.clear();
        babVar.G.clear();
        babVar.F.clear();
        babVar.H.clear();
        babVar.I.clear();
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
        bab babVar = this.a;
        HashMap hashMap2 = babVar.H;
        HashMap hashMap3 = babVar.I;
        HashMap hashMap4 = babVar.J;
        ArrayList arrayList = babVar.G;
        wac wacVar = babVar.e;
        int i4 = babVar.c;
        if (TextUtils.isEmpty(babVar.S)) {
            return;
        }
        uk2 progressDrawable = wacVar.b.h.getProgressDrawable();
        progressDrawable.e = true;
        progressDrawable.b = System.currentTimeMillis();
        progressDrawable.invalidateSelf();
        babVar.R = false;
        int i5 = babVar.Q + 1;
        babVar.Q = i5;
        ArrayList arrayList2 = new ArrayList(0);
        LongSparseArray longSparseArray = new LongSparseArray(0);
        HashMap hashMap5 = nv6.d0(i4).e0;
        if (babVar.S.length() <= 14) {
            String str2 = babVar.S;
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
                hashMap4.put(arrayList2, babVar.S);
                babVar.K.add(arrayList2);
            }
        } else {
            i = i4;
            i2 = 1;
        }
        if (hashMap5 != null && !hashMap5.isEmpty() && babVar.S.length() > i2) {
            String[] G0 = gl.G0();
            if (!Arrays.equals(wacVar.a.b(), G0)) {
                nv6.d0(i).O(G0, false);
            }
            wacVar.a.i(G0);
            nv6.d0(i).W(wacVar.a.b(), babVar.S, false, new af(this, i5, hashMap5, (byte) 19), false);
        }
        ArrayList t0 = nv6.d0(i).t0(0);
        int size2 = t0.size();
        int i11 = 0;
        while (i11 < size2) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i11);
            int z13 = gl.z1(tL_messages_stickerSet.set.title, babVar.S);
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
                if (str3 != null && (z12 = gl.z1(str3, babVar.S)) >= 0 && (z12 == 0 || tL_messages_stickerSet.set.short_name.charAt(z12 - 1) == ' ')) {
                    a();
                    arrayList.add(tL_messages_stickerSet);
                    hashMap2.put(tL_messages_stickerSet, Boolean.TRUE);
                }
            }
            i11++;
            hashMap4 = hashMap;
        }
        HashMap hashMap6 = hashMap4;
        ArrayList t02 = nv6.d0(i).t0(3);
        int size3 = t02.size();
        for (int i12 = 0; i12 < size3; i12++) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t02.get(i12);
            int z14 = gl.z1(tL_messages_stickerSet2.set.title, babVar.S);
            if (z14 < 0) {
                String str4 = tL_messages_stickerSet2.set.short_name;
                if (str4 != null && (z1 = gl.z1(str4, babVar.S)) >= 0 && (z1 == 0 || tL_messages_stickerSet2.set.short_name.charAt(z1 - 1) == ' ')) {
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
            wacVar.b(true);
        }
        TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = new TLRPC.TL_messages_searchStickerSets();
        tL_messages_searchStickerSets.q = babVar.S;
        babVar.O = ConnectionsManager.getInstance(i).sendRequest(tL_messages_searchStickerSets, new gxa(this, tL_messages_searchStickerSets, (byte) 8));
        if (yw3.h(babVar.S)) {
            TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
            tL_messages_getStickers.emoticon = babVar.S;
            tL_messages_getStickers.hash = 0L;
            babVar.P = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getStickers, new mu0((Object) this, (Object) tL_messages_getStickers, (Object) arrayList2, (Object) longSparseArray, (byte) 25));
        }
        babVar.f();
    }
}
