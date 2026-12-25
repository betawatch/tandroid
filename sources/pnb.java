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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pnb implements Runnable {
    public final /* synthetic */ qnb a;

    public pnb(qnb qnbVar) {
        this.a = qnbVar;
    }

    public final void a() {
        qnb qnbVar = this.a;
        if (qnbVar.U) {
            return;
        }
        qnbVar.U = true;
        qnbVar.M.clear();
        qnbVar.N.clear();
        qnbVar.J.clear();
        qnbVar.I.clear();
        qnbVar.K.clear();
        qnbVar.L.clear();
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
        qnb qnbVar = this.a;
        HashMap hashMap2 = qnbVar.K;
        HashMap hashMap3 = qnbVar.L;
        HashMap hashMap4 = qnbVar.M;
        ArrayList arrayList = qnbVar.J;
        opc opcVar = qnbVar.e;
        int i4 = qnbVar.c;
        if (TextUtils.isEmpty(qnbVar.V)) {
            return;
        }
        go2 progressDrawable = opcVar.b.h.getProgressDrawable();
        progressDrawable.e = true;
        progressDrawable.b = System.currentTimeMillis();
        progressDrawable.invalidateSelf();
        qnbVar.U = false;
        int i5 = qnbVar.T + 1;
        qnbVar.T = i5;
        ArrayList arrayList2 = new ArrayList(0);
        LongSparseArray longSparseArray = new LongSparseArray(0);
        HashMap hashMap5 = i57.e0(i4).h0;
        if (qnbVar.V.length() <= 14) {
            String str2 = qnbVar.V;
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
                hashMap4.put(arrayList2, qnbVar.V);
                qnbVar.N.add(arrayList2);
            }
        } else {
            i = i4;
            i2 = 1;
        }
        if (hashMap5 != null && !hashMap5.isEmpty() && qnbVar.V.length() > i2) {
            String[] H0 = cn.H0();
            if (!Arrays.equals(opcVar.a.b(), H0)) {
                i57.e0(i).P(H0, false);
            }
            opcVar.a.i(H0);
            i57.e0(i).X(opcVar.a.b(), qnbVar.V, false, new xg(this, i5, hashMap5, (byte) 19), false);
        }
        ArrayList u0 = i57.e0(i).u0(0);
        int size2 = u0.size();
        int i11 = 0;
        while (i11 < size2) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u0.get(i11);
            int C13 = cn.C1(tL_messages_stickerSet.set.title, qnbVar.V);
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
                if (str3 != null && (C12 = cn.C1(str3, qnbVar.V)) >= 0 && (C12 == 0 || tL_messages_stickerSet.set.short_name.charAt(C12 - 1) == ' ')) {
                    a();
                    arrayList.add(tL_messages_stickerSet);
                    hashMap2.put(tL_messages_stickerSet, Boolean.TRUE);
                }
            }
            i11++;
            hashMap4 = hashMap;
        }
        HashMap hashMap6 = hashMap4;
        ArrayList u02 = i57.e0(i).u0(3);
        int size3 = u02.size();
        for (int i12 = 0; i12 < size3; i12++) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u02.get(i12);
            int C14 = cn.C1(tL_messages_stickerSet2.set.title, qnbVar.V);
            if (C14 < 0) {
                String str4 = tL_messages_stickerSet2.set.short_name;
                if (str4 != null && (C1 = cn.C1(str4, qnbVar.V)) >= 0 && (C1 == 0 || tL_messages_stickerSet2.set.short_name.charAt(C1 - 1) == ' ')) {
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
            opcVar.b(true);
        }
        TLMethod_messages_searchStickerSets tLMethod_messages_searchStickerSets = new TLMethod_messages_searchStickerSets();
        tLMethod_messages_searchStickerSets.q = qnbVar.V;
        qnbVar.R = ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_searchStickerSets, new g3b(this, tLMethod_messages_searchStickerSets, (byte) 11));
        if (s24.h(qnbVar.V)) {
            TLMethod_messages_getStickers tLMethod_messages_getStickers = new TLMethod_messages_getStickers();
            tLMethod_messages_getStickers.emoticon = qnbVar.V;
            tLMethod_messages_getStickers.hash = 0L;
            qnbVar.S = ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getStickers, new vw0((Object) this, (Object) tLMethod_messages_getStickers, (Object) arrayList2, (Object) longSparseArray, (byte) 27));
        }
        qnbVar.f();
    }
}
