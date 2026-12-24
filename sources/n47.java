// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_payments_saveStarGift;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n47 implements Runnable {
    public final /* synthetic */ byte a = 4;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ n47(w17 w17Var, boolean z, TLRPC.PhotoSize photoSize, fi7 fi7Var, TLRPC.Photo photo, boolean z2, TLRPC.Document document) {
        this.d = w17Var;
        this.b = z;
        this.e = photoSize;
        this.f = fi7Var;
        this.h = photo;
        this.c = z2;
        this.n = document;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x02a1 A[LOOP:1: B:109:0x0231->B:117:0x02a1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02b0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0432 A[LOOP:2: B:124:0x02bc->B:183:0x0432, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x043e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0512  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        boolean z;
        Runnable runnable;
        ArrayList[] arrayListArr;
        int i;
        String str2;
        x57 x57Var;
        String str3;
        ArrayList arrayList;
        int i2;
        int i3;
        String str4;
        int i4;
        int i5;
        TLRPC.TL_documentAttributeCustomEmoji tL_documentAttributeCustomEmoji;
        TLRPC.StickerSet stickerSet;
        String str5;
        int i6;
        int i7;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.TL_documentAttributeCustomEmoji tL_documentAttributeCustomEmoji2;
        TLRPC.StickerSet stickerSet2;
        String str6;
        String str7;
        int i8;
        int i9;
        int i10;
        TLRPC.Document document;
        int i11;
        TLRPC.Document e;
        String W;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
        ogb C;
        byte b = this.a;
        boolean z2 = true;
        Object obj = this.n;
        Object obj2 = this.h;
        boolean z3 = this.c;
        Object obj3 = this.f;
        boolean z4 = this.b;
        Object obj4 = this.e;
        Object obj5 = this.d;
        int i12 = 0;
        switch (b) {
            case 0:
                x57 x57Var2 = (x57) obj5;
                Integer num = (Integer) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList[] arrayListArr2 = (ArrayList[]) obj2;
                Runnable runnable2 = (Runnable) obj;
                ArrayList arrayList3 = x57Var2.w0[1];
                ArrayList arrayList4 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int intValue = num == null ? arrayList2.size() > 5 ? 1 : arrayList2.size() > 2 ? 2 : 3 : num.intValue();
                int min = num == null ? Math.min(15, arrayList2.size()) : arrayList2.size();
                if (!hwc.h(x57Var2.currentAccount).p() && !z4) {
                    z2 = false;
                }
                if (z3) {
                    str = hwc.h(x57Var2.currentAccount).i0;
                    if (arrayListArr2[0] != null) {
                        if (str != null) {
                            tL_messages_stickerSet2 = x57.e0(x57Var2.currentAccount).r0(str);
                            if (tL_messages_stickerSet2 == null) {
                                tL_messages_stickerSet2 = x57.e0(x57Var2.currentAccount).p0(str);
                            }
                        } else {
                            tL_messages_stickerSet2 = null;
                        }
                        if (tL_messages_stickerSet2 != null) {
                            arrayListArr2[0].add(tL_messages_stickerSet2);
                        }
                    }
                } else {
                    str = null;
                }
                int i13 = 0;
                while (i13 < min) {
                    int i14 = i12;
                    String replace = ((t57) arrayList2.get(i13)).a == null ? null : ((t57) arrayList2.get(i13)).a.replace("️", "");
                    if (TextUtils.isEmpty(replace)) {
                        x57Var = x57Var2;
                        arrayList = arrayList3;
                        z = z2;
                        runnable = runnable2;
                        arrayListArr = arrayListArr2;
                        i = min;
                        str2 = str;
                    } else {
                        arrayList5.clear();
                        z = z2;
                        String str8 = "animated_";
                        if (u24.i != null) {
                            runnable = runnable2;
                            arrayListArr = arrayListArr2;
                            int i15 = i14;
                            while (true) {
                                ArrayList arrayList6 = u24.i;
                                i = min;
                                if (i15 < arrayList6.size()) {
                                    if (((String) arrayList6.get(i15)).startsWith("animated_")) {
                                        try {
                                            int i16 = i15;
                                            try {
                                                i11 = i16;
                                                try {
                                                    e = rn.e(x57Var2.currentAccount, Long.parseLong(((String) arrayList6.get(i15)).substring(9)));
                                                    W = fi7.W(e, null, null);
                                                } catch (Exception unused) {
                                                }
                                            } catch (Exception unused2) {
                                                i11 = i16;
                                            }
                                        } catch (Exception unused3) {
                                        }
                                        if (e != null && W != null && W.replace("️", "").contains(replace) && (z || fi7.y3(e))) {
                                            str2 = str;
                                            try {
                                                if (!hashSet.contains(Long.valueOf(e.id))) {
                                                    hashSet.add(Long.valueOf(e.id));
                                                    arrayList5.add(e);
                                                }
                                            } catch (Exception unused4) {
                                            }
                                            if (arrayList5.size() < intValue) {
                                                i15 = i11 + 1;
                                                str = str2;
                                                min = i;
                                            }
                                        }
                                        str2 = str;
                                        if (arrayList5.size() < intValue) {
                                        }
                                    }
                                    i11 = i15;
                                    str2 = str;
                                    if (arrayList5.size() < intValue) {
                                    }
                                }
                            }
                        } else {
                            runnable = runnable2;
                            arrayListArr = arrayListArr2;
                            i = min;
                        }
                        str2 = str;
                        if (arrayList5.size() < intValue && arrayListArr[i14] != null) {
                            int i17 = i14;
                            while (i17 < arrayListArr[i14].size()) {
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayListArr[i14].get(i17);
                                if (tL_messages_stickerSet3 == null) {
                                    x57Var = x57Var2;
                                } else if (tL_messages_stickerSet3.packs != null) {
                                    int i18 = i14;
                                    x57Var = x57Var2;
                                    while (i18 < tL_messages_stickerSet3.packs.size()) {
                                        TLRPC.TL_stickerPack tL_stickerPack = tL_messages_stickerSet3.packs.get(i18);
                                        if (tL_stickerPack != null) {
                                            i8 = i17;
                                            String str9 = tL_stickerPack.emoticon;
                                            if (str9 == null || !str9.replace("️", "").contains(replace)) {
                                                str7 = str8;
                                            } else {
                                                int i19 = i14;
                                                i9 = i18;
                                                while (true) {
                                                    if (i19 < tL_stickerPack.documents.size()) {
                                                        long longValue = tL_stickerPack.documents.get(i19).longValue();
                                                        int i20 = i14;
                                                        TLRPC.TL_stickerPack tL_stickerPack2 = tL_stickerPack;
                                                        while (true) {
                                                            if (i20 < tL_messages_stickerSet3.documents.size()) {
                                                                document = tL_messages_stickerSet3.documents.get(i20);
                                                                str7 = str8;
                                                                i10 = i19;
                                                                if (document == null || document.id != longValue) {
                                                                    i20++;
                                                                    str8 = str7;
                                                                    i19 = i10;
                                                                }
                                                            } else {
                                                                str7 = str8;
                                                                i10 = i19;
                                                                document = null;
                                                            }
                                                        }
                                                        if (document != null && document.attributes != null && !arrayList5.contains(document) && !hashSet.contains(Long.valueOf(document.id))) {
                                                            hashSet.add(Long.valueOf(document.id));
                                                            arrayList5.add(document);
                                                            if (arrayList5.size() < intValue) {
                                                            }
                                                        }
                                                        i19 = i10 + 1;
                                                        tL_stickerPack = tL_stickerPack2;
                                                        str8 = str7;
                                                    } else {
                                                        str7 = str8;
                                                    }
                                                }
                                                i18 = i9 + 1;
                                                i17 = i8;
                                                str8 = str7;
                                            }
                                        } else {
                                            str7 = str8;
                                            i8 = i17;
                                        }
                                        i9 = i18;
                                        i18 = i9 + 1;
                                        i17 = i8;
                                        str8 = str7;
                                    }
                                } else {
                                    x57Var = x57Var2;
                                    str3 = str8;
                                    i6 = i17;
                                    if (tL_messages_stickerSet3.documents != null) {
                                        int i21 = i14;
                                        while (i21 < tL_messages_stickerSet3.documents.size()) {
                                            TLRPC.Document document2 = tL_messages_stickerSet3.documents.get(i21);
                                            if (document2 == null || document2.attributes == null || arrayList5.contains(document2)) {
                                                i7 = i21;
                                            } else {
                                                int i22 = i14;
                                                while (true) {
                                                    if (i22 < document2.attributes.size()) {
                                                        TLRPC.DocumentAttribute documentAttribute = document2.attributes.get(i22);
                                                        i7 = i21;
                                                        if (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) {
                                                            tL_documentAttributeCustomEmoji2 = (TLRPC.TL_documentAttributeCustomEmoji) documentAttribute;
                                                        } else {
                                                            i22++;
                                                            i21 = i7;
                                                        }
                                                    } else {
                                                        i7 = i21;
                                                        tL_documentAttributeCustomEmoji2 = null;
                                                    }
                                                }
                                                if (tL_documentAttributeCustomEmoji2 != null && !TextUtils.isEmpty(tL_documentAttributeCustomEmoji2.alt) && tL_documentAttributeCustomEmoji2.alt.replace("️", "").contains(replace) && (z || tL_documentAttributeCustomEmoji2.free || ((stickerSet2 = tL_messages_stickerSet3.set) != null && (str6 = stickerSet2.short_name) != null && str6.equals(str2)))) {
                                                    tL_messages_stickerSet = tL_messages_stickerSet3;
                                                    if (hashSet.contains(Long.valueOf(document2.id))) {
                                                        continue;
                                                    } else {
                                                        hashSet.add(Long.valueOf(document2.id));
                                                        arrayList5.add(document2);
                                                        if (arrayList5.size() >= intValue) {
                                                        }
                                                    }
                                                    tL_messages_stickerSet3 = tL_messages_stickerSet;
                                                    i21 = i7 + 1;
                                                }
                                            }
                                            tL_messages_stickerSet = tL_messages_stickerSet3;
                                            tL_messages_stickerSet3 = tL_messages_stickerSet;
                                            i21 = i7 + 1;
                                        }
                                    }
                                    if (arrayList5.size() >= intValue) {
                                        i17 = i6 + 1;
                                        x57Var2 = x57Var;
                                        str8 = str3;
                                    } else {
                                        if (arrayList5.size() < intValue && arrayList3 != null) {
                                            i4 = i14;
                                            while (i4 < arrayList3.size()) {
                                                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i4);
                                                if (stickerSetCovered != null) {
                                                    ArrayList<TLRPC.Document> arrayList7 = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
                                                    if (arrayList7 != null) {
                                                        int i23 = i14;
                                                        while (true) {
                                                            if (i23 < arrayList7.size()) {
                                                                TLRPC.Document document3 = arrayList7.get(i23);
                                                                i5 = i4;
                                                                if (document3 == null || document3.attributes == null || arrayList5.contains(document3)) {
                                                                    arrayList = arrayList3;
                                                                } else {
                                                                    int i24 = i14;
                                                                    arrayList = arrayList3;
                                                                    while (true) {
                                                                        if (i24 < document3.attributes.size()) {
                                                                            TLRPC.DocumentAttribute documentAttribute2 = document3.attributes.get(i24);
                                                                            int i25 = i24;
                                                                            if (documentAttribute2 instanceof TLRPC.TL_documentAttributeCustomEmoji) {
                                                                                tL_documentAttributeCustomEmoji = (TLRPC.TL_documentAttributeCustomEmoji) documentAttribute2;
                                                                            } else {
                                                                                i24 = i25 + 1;
                                                                            }
                                                                        } else {
                                                                            tL_documentAttributeCustomEmoji = null;
                                                                        }
                                                                    }
                                                                    if (tL_documentAttributeCustomEmoji != null && !TextUtils.isEmpty(tL_documentAttributeCustomEmoji.alt) && tL_documentAttributeCustomEmoji.alt.replace("️", "").contains(replace) && ((z || tL_documentAttributeCustomEmoji.free || ((stickerSet = stickerSetCovered.set) != null && (str5 = stickerSet.short_name) != null && str5.equals(str2))) && !hashSet.contains(Long.valueOf(document3.id)))) {
                                                                        hashSet.add(Long.valueOf(document3.id));
                                                                        arrayList5.add(document3);
                                                                        if (arrayList5.size() >= intValue) {
                                                                        }
                                                                    }
                                                                }
                                                                i23++;
                                                                i4 = i5;
                                                                arrayList3 = arrayList;
                                                            } else {
                                                                i5 = i4;
                                                                arrayList = arrayList3;
                                                            }
                                                        }
                                                        if (arrayList5.size() < intValue) {
                                                            i4 = i5 + 1;
                                                            arrayList3 = arrayList;
                                                        } else if (!arrayList5.isEmpty()) {
                                                            String str10 = ((t57) arrayList2.get(i13)).b;
                                                            int i26 = i14;
                                                            while (i26 < arrayList5.size()) {
                                                                TLRPC.Document document4 = (TLRPC.Document) arrayList5.get(i26);
                                                                if (document4 != null) {
                                                                    t57 t57Var = new t57();
                                                                    str4 = str3;
                                                                    StringBuilder sb = new StringBuilder(str4);
                                                                    i2 = i26;
                                                                    i3 = intValue;
                                                                    sb.append(document4.id);
                                                                    t57Var.a = sb.toString();
                                                                    t57Var.b = str10;
                                                                    arrayList4.add(t57Var);
                                                                } else {
                                                                    i2 = i26;
                                                                    i3 = intValue;
                                                                    str4 = str3;
                                                                }
                                                                i26 = i2 + 1;
                                                                str3 = str4;
                                                                intValue = i3;
                                                            }
                                                        }
                                                    }
                                                }
                                                i5 = i4;
                                                arrayList = arrayList3;
                                                i4 = i5 + 1;
                                                arrayList3 = arrayList;
                                            }
                                        }
                                        arrayList = arrayList3;
                                        if (!arrayList5.isEmpty()) {
                                        }
                                    }
                                }
                                str3 = str8;
                                i6 = i17;
                                if (arrayList5.size() >= intValue) {
                                }
                            }
                        }
                        x57Var = x57Var2;
                        str3 = str8;
                        if (arrayList5.size() < intValue) {
                            i4 = i14;
                            while (i4 < arrayList3.size()) {
                            }
                        }
                        arrayList = arrayList3;
                        if (!arrayList5.isEmpty()) {
                        }
                    }
                    i13++;
                    i12 = i14;
                    intValue = intValue;
                    str = str2;
                    runnable2 = runnable;
                    z2 = z;
                    arrayListArr2 = arrayListArr;
                    min = i;
                    x57Var2 = x57Var;
                    arrayList3 = arrayList;
                }
                arrayList2.addAll(i12, arrayList4);
                runnable2.run();
                break;
            case 1:
                pq7 pq7Var = (pq7) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                e eVar = (e) obj2;
                TLMethod tLMethod = (TLMethod) obj;
                if (((bq7) obj4).b(tL_error)) {
                    el.c0(pq7Var.currentAccount, tL_error, eVar, tLMethod, Boolean.valueOf(z4 && !z3));
                    break;
                }
                break;
            case 2:
                w17 w17Var = (w17) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                fi7 fi7Var = (fi7) obj3;
                TLRPC.Photo photo = (TLRPC.Photo) obj2;
                TLRPC.Document document5 = (TLRPC.Document) obj;
                k5 k5Var = w17Var.a;
                HashMap hashMap = w17Var.d;
                if (z4) {
                    hashMap.put(ok4.t(null, photoSize), fi7Var);
                    ok4.I(k5Var.a).Y(xz5.i(photoSize, photo), fi7Var, "jpg", 3, 0);
                }
                if (z3) {
                    hashMap.put(ok4.t(null, document5), fi7Var);
                    ok4.I(k5Var.a).a0(document5, fi7Var, 3, 0);
                    break;
                }
                break;
            case 3:
                qe7 qe7Var = (qe7) obj5;
                he7 he7Var = (he7) obj4;
                String str11 = (String) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj;
                qe7Var.w = false;
                qe7Var.z = true;
                if (z4) {
                    cn.r(he7Var);
                }
                qe7.k(qe7Var.q, false, false);
                if (TextUtils.equals(str11, qe7Var.t) && tL_error2 == null) {
                    qe7Var.z = true;
                    qe7Var.g((TLRPC.TL_messages_chatInviteImporters) tLObject, str11, z3, false);
                    break;
                }
                break;
            default:
                meb mebVar = (meb) obj5;
                TLObject tLObject2 = (TLObject) obj4;
                TLRPC.Document document6 = (TLRPC.Document) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift = (TLMethod_payments_saveStarGift) obj;
                mebVar.getClass();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (!(tLObject2 instanceof TLRPC.TL_boolTrue)) {
                        if (tL_error3 != null) {
                            if (z4 && mebVar.C2 != null && (C = ygb.v(mebVar.a, false).C(mebVar.R1, false)) != null) {
                                C.n(mebVar.C2, !tLMethod_payments_saveStarGift.unsave);
                            }
                            mebVar.j().t(d61.W(tL_error3.text), null).k(false);
                            break;
                        }
                    } else {
                        mebVar.dismiss();
                        long p1 = mebVar.p1();
                        if (!z4) {
                            ygb.v(mebVar.a, false).M(p1);
                        }
                        if (p1 < 0) {
                            d61.b0(T).s(document6, xo6.M0(z3 ? 2131750139 : 2131750137, null), xo6.M0(z3 ? 2131750140 : 2131750138, null)).j();
                            break;
                        } else {
                            d61.b0(T).s(document6, xo6.M0(z3 ? 2131750002 : 2131750000, null), cn.R2(xo6.M0(z3 ? 2131750003 : 2131750001, null), -1, 0, T instanceof ProfileActivity ? null : new rm9(p1, T), null)).k(true);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ n47(x57 x57Var, Integer num, ArrayList arrayList, boolean z, boolean z2, ArrayList[] arrayListArr, Runnable runnable) {
        this.d = x57Var;
        this.e = num;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = arrayListArr;
        this.n = runnable;
    }

    public /* synthetic */ n47(qe7 qe7Var, boolean z, he7 he7Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, boolean z2) {
        this.d = qe7Var;
        this.b = z;
        this.e = he7Var;
        this.f = str;
        this.h = tL_error;
        this.n = tLObject;
        this.c = z2;
    }

    public /* synthetic */ n47(pq7 pq7Var, bq7 bq7Var, TLRPC.TL_error tL_error, e eVar, TLMethod tLMethod, boolean z, boolean z2) {
        this.d = pq7Var;
        this.e = bq7Var;
        this.f = tL_error;
        this.h = eVar;
        this.n = tLMethod;
        this.b = z;
        this.c = z2;
    }

    public /* synthetic */ n47(meb mebVar, TLObject tLObject, boolean z, TLRPC.Document document, boolean z2, TLRPC.TL_error tL_error, TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift) {
        this.d = mebVar;
        this.e = tLObject;
        this.b = z;
        this.f = document;
        this.c = z2;
        this.h = tL_error;
        this.n = tLMethod_payments_saveStarGift;
    }
}
