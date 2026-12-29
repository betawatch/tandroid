// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ry6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ry6(xv6 xv6Var, boolean z, TLRPC.PhotoSize photoSize, dc7 dc7Var, TLRPC.Photo photo, boolean z2, TLRPC.Document document) {
        this.d = xv6Var;
        this.b = z;
        this.e = photoSize;
        this.f = dc7Var;
        this.h = photo;
        this.c = z2;
        this.n = document;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x02a5 A[LOOP:1: B:109:0x0235->B:117:0x02a5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0436 A[LOOP:2: B:124:0x02c0->B:183:0x0436, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0442 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0516  */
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
        zz6 zz6Var;
        String str3;
        ArrayList arrayList;
        int i2;
        int i3;
        String str4;
        int i4;
        int i5;
        w0c w0cVar;
        TLRPC.StickerSet stickerSet;
        String str5;
        int i6;
        int i7;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        w0c w0cVar2;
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
        x6b C;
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
                zz6 zz6Var2 = (zz6) obj5;
                Integer num = (Integer) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList[] arrayListArr2 = (ArrayList[]) obj2;
                Runnable runnable2 = (Runnable) obj;
                ArrayList arrayList3 = zz6Var2.w0[1];
                ArrayList arrayList4 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int intValue = num == null ? arrayList2.size() > 5 ? 1 : arrayList2.size() > 2 ? 2 : 3 : num.intValue();
                int min = num == null ? Math.min(15, arrayList2.size()) : arrayList2.size();
                if (!t9f.h(zz6Var2.currentAccount).p() && !z4) {
                    z2 = false;
                }
                if (z3) {
                    str = t9f.h(zz6Var2.currentAccount).i0;
                    if (arrayListArr2[0] != null) {
                        if (str != null) {
                            tL_messages_stickerSet2 = zz6.e0(zz6Var2.currentAccount).r0(str);
                            if (tL_messages_stickerSet2 == null) {
                                tL_messages_stickerSet2 = zz6.e0(zz6Var2.currentAccount).p0(str);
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
                    String replace = ((vz6) arrayList2.get(i13)).a == null ? null : ((vz6) arrayList2.get(i13)).a.replace("️", "");
                    if (TextUtils.isEmpty(replace)) {
                        zz6Var = zz6Var2;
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
                        if (oz3.i != null) {
                            runnable = runnable2;
                            arrayListArr = arrayListArr2;
                            int i15 = i14;
                            while (true) {
                                ArrayList arrayList6 = oz3.i;
                                i = min;
                                if (i15 < arrayList6.size()) {
                                    if (((String) arrayList6.get(i15)).startsWith("animated_")) {
                                        try {
                                            int i16 = i15;
                                            try {
                                                i11 = i16;
                                                try {
                                                    e = cn.e(zz6Var2.currentAccount, Long.parseLong(((String) arrayList6.get(i15)).substring(9)));
                                                    W = dc7.W(e, null, null);
                                                } catch (Exception unused) {
                                                }
                                            } catch (Exception unused2) {
                                                i11 = i16;
                                            }
                                        } catch (Exception unused3) {
                                        }
                                        if (e != null && W != null && W.replace("️", "").contains(replace) && (z || dc7.A3(e))) {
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
                                    zz6Var = zz6Var2;
                                } else if (tL_messages_stickerSet3.packs != null) {
                                    int i18 = i14;
                                    zz6Var = zz6Var2;
                                    while (i18 < tL_messages_stickerSet3.packs.size()) {
                                        iuc iucVar = tL_messages_stickerSet3.packs.get(i18);
                                        if (iucVar != null) {
                                            i8 = i17;
                                            String str9 = iucVar.emoticon;
                                            if (str9 == null || !str9.replace("️", "").contains(replace)) {
                                                str7 = str8;
                                            } else {
                                                int i19 = i14;
                                                i9 = i18;
                                                while (true) {
                                                    if (i19 < iucVar.documents.size()) {
                                                        long longValue = iucVar.documents.get(i19).longValue();
                                                        int i20 = i14;
                                                        iuc iucVar2 = iucVar;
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
                                                        iucVar = iucVar2;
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
                                    zz6Var = zz6Var2;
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
                                                        u0c u0cVar = document2.attributes.get(i22);
                                                        i7 = i21;
                                                        if (u0cVar instanceof w0c) {
                                                            w0cVar2 = (w0c) u0cVar;
                                                        } else {
                                                            i22++;
                                                            i21 = i7;
                                                        }
                                                    } else {
                                                        i7 = i21;
                                                        w0cVar2 = null;
                                                    }
                                                }
                                                if (w0cVar2 != null && !TextUtils.isEmpty(w0cVar2.alt) && w0cVar2.alt.replace("️", "").contains(replace) && (z || w0cVar2.free || ((stickerSet2 = tL_messages_stickerSet3.set) != null && (str6 = stickerSet2.short_name) != null && str6.equals(str2)))) {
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
                                        zz6Var2 = zz6Var;
                                        str8 = str3;
                                    } else {
                                        if (arrayList5.size() < intValue && arrayList3 != null) {
                                            i4 = i14;
                                            while (i4 < arrayList3.size()) {
                                                juc jucVar = (juc) arrayList3.get(i4);
                                                if (jucVar != null) {
                                                    ArrayList<TLRPC.Document> arrayList7 = jucVar instanceof luc ? ((luc) jucVar).documents : jucVar.covers;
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
                                                                            u0c u0cVar2 = document3.attributes.get(i24);
                                                                            int i25 = i24;
                                                                            if (u0cVar2 instanceof w0c) {
                                                                                w0cVar = (w0c) u0cVar2;
                                                                            } else {
                                                                                i24 = i25 + 1;
                                                                            }
                                                                        } else {
                                                                            w0cVar = null;
                                                                        }
                                                                    }
                                                                    if (w0cVar != null && !TextUtils.isEmpty(w0cVar.alt) && w0cVar.alt.replace("️", "").contains(replace) && ((z || w0cVar.free || ((stickerSet = jucVar.set) != null && (str5 = stickerSet.short_name) != null && str5.equals(str2))) && !hashSet.contains(Long.valueOf(document3.id)))) {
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
                                                            String str10 = ((vz6) arrayList2.get(i13)).b;
                                                            int i26 = i14;
                                                            while (i26 < arrayList5.size()) {
                                                                TLRPC.Document document4 = (TLRPC.Document) arrayList5.get(i26);
                                                                if (document4 != null) {
                                                                    vz6 vz6Var = new vz6();
                                                                    str4 = str3;
                                                                    StringBuilder sb = new StringBuilder(str4);
                                                                    i2 = i26;
                                                                    i3 = intValue;
                                                                    sb.append(document4.id);
                                                                    vz6Var.a = sb.toString();
                                                                    vz6Var.b = str10;
                                                                    arrayList4.add(vz6Var);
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
                        zz6Var = zz6Var2;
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
                    zz6Var2 = zz6Var;
                    arrayList3 = arrayList;
                }
                arrayList2.addAll(i12, arrayList4);
                runnable2.run();
                break;
            case 1:
                mk7 mk7Var = (mk7) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                e eVar = (e) obj2;
                TLMethod tLMethod = (TLMethod) obj;
                if (((yj7) obj4).b(tL_error)) {
                    qk.c0(mk7Var.currentAccount, tL_error, eVar, tLMethod, Boolean.valueOf(z4 && !z3));
                    break;
                }
                break;
            case 2:
                xv6 xv6Var = (xv6) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                dc7 dc7Var = (dc7) obj3;
                TLRPC.Photo photo = (TLRPC.Photo) obj2;
                TLRPC.Document document5 = (TLRPC.Document) obj;
                j5 j5Var = xv6Var.a;
                HashMap hashMap = xv6Var.d;
                if (z4) {
                    hashMap.put(pg4.t(null, photoSize), dc7Var);
                    pg4.I(j5Var.a).Y(au5.i(photoSize, photo), dc7Var, "jpg", 3, 0);
                }
                if (z3) {
                    hashMap.put(pg4.t(null, document5), dc7Var);
                    pg4.I(j5Var.a).a0(document5, dc7Var, 3, 0);
                    break;
                }
                break;
            case 3:
                q87 q87Var = (q87) obj5;
                i87 i87Var = (i87) obj4;
                String str11 = (String) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj;
                q87Var.w = false;
                q87Var.z = true;
                if (z4) {
                    nm.r(i87Var);
                }
                q87.k(q87Var.q, false, false);
                if (TextUtils.equals(str11, q87Var.t) && tL_error2 == null) {
                    q87Var.z = true;
                    q87Var.g((kdd) tLObject, str11, z3, false);
                    break;
                }
                break;
            default:
                v4b v4bVar = (v4b) obj5;
                TLObject tLObject2 = (TLObject) obj4;
                TLRPC.Document document6 = (TLRPC.Document) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                s9e s9eVar = (s9e) obj;
                v4bVar.getClass();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (!mob.d(psb.b, tLObject2)) {
                        if (tL_error3 != null) {
                            if (z4 && v4bVar.C2 != null && (C = h7b.v(v4bVar.a, false).C(v4bVar.R1, false)) != null) {
                                C.n(v4bVar.C2, !s9eVar.unsave);
                            }
                            v4bVar.i().t(v41.W(tL_error3.text), null).k(false);
                            break;
                        }
                    } else {
                        v4bVar.dismiss();
                        long p1 = v4bVar.p1();
                        if (!z4) {
                            h7b.v(v4bVar.a, false).M(p1);
                        }
                        if (p1 < 0) {
                            v41.b0(T).s(document6, fj6.M0(z3 ? 2131750138 : 2131750136, null), fj6.M0(z3 ? 2131750139 : 2131750137, null)).j();
                            break;
                        } else {
                            v41.b0(T).s(document6, fj6.M0(z3 ? 2131750001 : 2131749999, null), nm.S2(fj6.M0(z3 ? 2131750002 : 2131750000, null), -1, 0, T instanceof ProfileActivity ? null : new cf9(p1, T), null)).k(true);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ ry6(zz6 zz6Var, Integer num, ArrayList arrayList, boolean z, boolean z2, ArrayList[] arrayListArr, Runnable runnable) {
        this.d = zz6Var;
        this.e = num;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = arrayListArr;
        this.n = runnable;
    }

    public /* synthetic */ ry6(q87 q87Var, boolean z, i87 i87Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, boolean z2) {
        this.d = q87Var;
        this.b = z;
        this.e = i87Var;
        this.f = str;
        this.h = tL_error;
        this.n = tLObject;
        this.c = z2;
    }

    public /* synthetic */ ry6(mk7 mk7Var, yj7 yj7Var, TLRPC.TL_error tL_error, e eVar, TLMethod tLMethod, boolean z, boolean z2) {
        this.d = mk7Var;
        this.e = yj7Var;
        this.f = tL_error;
        this.h = eVar;
        this.n = tLMethod;
        this.b = z;
        this.c = z2;
    }

    public /* synthetic */ ry6(v4b v4bVar, TLObject tLObject, boolean z, TLRPC.Document document, boolean z2, TLRPC.TL_error tL_error, s9e s9eVar) {
        this.d = v4bVar;
        this.e = tLObject;
        this.b = z;
        this.f = document;
        this.c = z2;
        this.h = tL_error;
        this.n = s9eVar;
    }
}
