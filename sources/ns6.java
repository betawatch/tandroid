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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ns6 implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ns6(sp6 sp6Var, boolean z, qnc qncVar, n57 n57Var, TLRPC.Photo photo, boolean z2, dsb dsbVar) {
        this.d = sp6Var;
        this.b = z;
        this.e = qncVar;
        this.f = n57Var;
        this.h = photo;
        this.c = z2;
        this.n = dsbVar;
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
        ut6 ut6Var;
        String str3;
        ArrayList arrayList;
        int i2;
        int i3;
        String str4;
        int i4;
        int i5;
        isb isbVar;
        uzc uzcVar;
        String str5;
        int i6;
        int i7;
        jpd jpdVar;
        isb isbVar2;
        uzc uzcVar2;
        String str6;
        String str7;
        int i8;
        int i9;
        int i10;
        dsb dsbVar;
        int i11;
        dsb e;
        String W;
        jpd jpdVar2;
        dva C;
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
                ut6 ut6Var2 = (ut6) obj5;
                Integer num = (Integer) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList[] arrayListArr2 = (ArrayList[]) obj2;
                Runnable runnable2 = (Runnable) obj;
                ArrayList arrayList3 = ut6Var2.w0[1];
                ArrayList arrayList4 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int intValue = num == null ? arrayList2.size() > 5 ? 1 : arrayList2.size() > 2 ? 2 : 3 : num.intValue();
                int min = num == null ? Math.min(15, arrayList2.size()) : arrayList2.size();
                if (!yhf.h(ut6Var2.currentAccount).p() && !z4) {
                    z2 = false;
                }
                if (z3) {
                    str = yhf.h(ut6Var2.currentAccount).i0;
                    if (arrayListArr2[0] != null) {
                        if (str != null) {
                            jpdVar2 = ut6.e0(ut6Var2.currentAccount).r0(str);
                            if (jpdVar2 == null) {
                                jpdVar2 = ut6.e0(ut6Var2.currentAccount).p0(str);
                            }
                        } else {
                            jpdVar2 = null;
                        }
                        if (jpdVar2 != null) {
                            arrayListArr2[0].add(jpdVar2);
                        }
                    }
                } else {
                    str = null;
                }
                int i13 = 0;
                while (i13 < min) {
                    int i14 = i12;
                    String replace = ((qt6) arrayList2.get(i13)).a == null ? null : ((qt6) arrayList2.get(i13)).a.replace("️", "");
                    if (TextUtils.isEmpty(replace)) {
                        ut6Var = ut6Var2;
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
                        if (lw3.i != null) {
                            runnable = runnable2;
                            arrayListArr = arrayListArr2;
                            int i15 = i14;
                            while (true) {
                                ArrayList arrayList6 = lw3.i;
                                i = min;
                                if (i15 < arrayList6.size()) {
                                    if (((String) arrayList6.get(i15)).startsWith("animated_")) {
                                        try {
                                            int i16 = i15;
                                            try {
                                                i11 = i16;
                                                try {
                                                    e = en.e(ut6Var2.currentAccount, Long.parseLong(((String) arrayList6.get(i15)).substring(9)));
                                                    W = n57.W(e, null, null);
                                                } catch (Exception unused) {
                                                }
                                            } catch (Exception unused2) {
                                                i11 = i16;
                                            }
                                        } catch (Exception unused3) {
                                        }
                                        if (e != null && W != null && W.replace("️", "").contains(replace) && (z || n57.A3(e))) {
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
                                jpd jpdVar3 = (jpd) arrayListArr[i14].get(i17);
                                if (jpdVar3 == null) {
                                    ut6Var = ut6Var2;
                                } else if (jpdVar3.packs != null) {
                                    int i18 = i14;
                                    ut6Var = ut6Var2;
                                    while (i18 < jpdVar3.packs.size()) {
                                        tzc tzcVar = jpdVar3.packs.get(i18);
                                        if (tzcVar != null) {
                                            i8 = i17;
                                            String str9 = tzcVar.emoticon;
                                            if (str9 == null || !str9.replace("️", "").contains(replace)) {
                                                str7 = str8;
                                            } else {
                                                int i19 = i14;
                                                i9 = i18;
                                                while (true) {
                                                    if (i19 < tzcVar.documents.size()) {
                                                        long longValue = tzcVar.documents.get(i19).longValue();
                                                        int i20 = i14;
                                                        tzc tzcVar2 = tzcVar;
                                                        while (true) {
                                                            if (i20 < jpdVar3.documents.size()) {
                                                                dsbVar = jpdVar3.documents.get(i20);
                                                                str7 = str8;
                                                                i10 = i19;
                                                                if (dsbVar == null || dsbVar.id != longValue) {
                                                                    i20++;
                                                                    str8 = str7;
                                                                    i19 = i10;
                                                                }
                                                            } else {
                                                                str7 = str8;
                                                                i10 = i19;
                                                                dsbVar = null;
                                                            }
                                                        }
                                                        if (dsbVar != null && dsbVar.attributes != null && !arrayList5.contains(dsbVar) && !hashSet.contains(Long.valueOf(dsbVar.id))) {
                                                            hashSet.add(Long.valueOf(dsbVar.id));
                                                            arrayList5.add(dsbVar);
                                                            if (arrayList5.size() < intValue) {
                                                            }
                                                        }
                                                        i19 = i10 + 1;
                                                        tzcVar = tzcVar2;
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
                                    ut6Var = ut6Var2;
                                    str3 = str8;
                                    i6 = i17;
                                    if (jpdVar3.documents != null) {
                                        int i21 = i14;
                                        while (i21 < jpdVar3.documents.size()) {
                                            dsb dsbVar2 = jpdVar3.documents.get(i21);
                                            if (dsbVar2 == null || dsbVar2.attributes == null || arrayList5.contains(dsbVar2)) {
                                                i7 = i21;
                                            } else {
                                                int i22 = i14;
                                                while (true) {
                                                    if (i22 < dsbVar2.attributes.size()) {
                                                        esb esbVar = dsbVar2.attributes.get(i22);
                                                        i7 = i21;
                                                        if (esbVar instanceof isb) {
                                                            isbVar2 = (isb) esbVar;
                                                        } else {
                                                            i22++;
                                                            i21 = i7;
                                                        }
                                                    } else {
                                                        i7 = i21;
                                                        isbVar2 = null;
                                                    }
                                                }
                                                if (isbVar2 != null && !TextUtils.isEmpty(isbVar2.alt) && isbVar2.alt.replace("️", "").contains(replace) && (z || isbVar2.free || ((uzcVar2 = jpdVar3.set) != null && (str6 = uzcVar2.short_name) != null && str6.equals(str2)))) {
                                                    jpdVar = jpdVar3;
                                                    if (hashSet.contains(Long.valueOf(dsbVar2.id))) {
                                                        continue;
                                                    } else {
                                                        hashSet.add(Long.valueOf(dsbVar2.id));
                                                        arrayList5.add(dsbVar2);
                                                        if (arrayList5.size() >= intValue) {
                                                        }
                                                    }
                                                    jpdVar3 = jpdVar;
                                                    i21 = i7 + 1;
                                                }
                                            }
                                            jpdVar = jpdVar3;
                                            jpdVar3 = jpdVar;
                                            i21 = i7 + 1;
                                        }
                                    }
                                    if (arrayList5.size() >= intValue) {
                                        i17 = i6 + 1;
                                        ut6Var2 = ut6Var;
                                        str8 = str3;
                                    } else {
                                        if (arrayList5.size() < intValue && arrayList3 != null) {
                                            i4 = i14;
                                            while (i4 < arrayList3.size()) {
                                                vzc vzcVar = (vzc) arrayList3.get(i4);
                                                if (vzcVar != null) {
                                                    ArrayList<dsb> arrayList7 = vzcVar instanceof xzc ? ((xzc) vzcVar).documents : vzcVar.covers;
                                                    if (arrayList7 != null) {
                                                        int i23 = i14;
                                                        while (true) {
                                                            if (i23 < arrayList7.size()) {
                                                                dsb dsbVar3 = arrayList7.get(i23);
                                                                i5 = i4;
                                                                if (dsbVar3 == null || dsbVar3.attributes == null || arrayList5.contains(dsbVar3)) {
                                                                    arrayList = arrayList3;
                                                                } else {
                                                                    int i24 = i14;
                                                                    arrayList = arrayList3;
                                                                    while (true) {
                                                                        if (i24 < dsbVar3.attributes.size()) {
                                                                            esb esbVar2 = dsbVar3.attributes.get(i24);
                                                                            int i25 = i24;
                                                                            if (esbVar2 instanceof isb) {
                                                                                isbVar = (isb) esbVar2;
                                                                            } else {
                                                                                i24 = i25 + 1;
                                                                            }
                                                                        } else {
                                                                            isbVar = null;
                                                                        }
                                                                    }
                                                                    if (isbVar != null && !TextUtils.isEmpty(isbVar.alt) && isbVar.alt.replace("️", "").contains(replace) && ((z || isbVar.free || ((uzcVar = vzcVar.set) != null && (str5 = uzcVar.short_name) != null && str5.equals(str2))) && !hashSet.contains(Long.valueOf(dsbVar3.id)))) {
                                                                        hashSet.add(Long.valueOf(dsbVar3.id));
                                                                        arrayList5.add(dsbVar3);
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
                                                            String str10 = ((qt6) arrayList2.get(i13)).b;
                                                            int i26 = i14;
                                                            while (i26 < arrayList5.size()) {
                                                                dsb dsbVar4 = (dsb) arrayList5.get(i26);
                                                                if (dsbVar4 != null) {
                                                                    qt6 qt6Var = new qt6();
                                                                    str4 = str3;
                                                                    StringBuilder sb = new StringBuilder(str4);
                                                                    i2 = i26;
                                                                    i3 = intValue;
                                                                    sb.append(dsbVar4.id);
                                                                    qt6Var.a = sb.toString();
                                                                    qt6Var.b = str10;
                                                                    arrayList4.add(qt6Var);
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
                        ut6Var = ut6Var2;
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
                    ut6Var2 = ut6Var;
                    arrayList3 = arrayList;
                }
                arrayList2.addAll(i12, arrayList4);
                runnable2.run();
                break;
            case 1:
                rd7 rd7Var = (rd7) obj5;
                bvb bvbVar = (bvb) obj3;
                e eVar = (e) obj2;
                TLMethod tLMethod = (TLMethod) obj;
                if (((dd7) obj4).c(bvbVar)) {
                    sk.c0(rd7Var.currentAccount, bvbVar, eVar, tLMethod, Boolean.valueOf(z4 && !z3));
                    break;
                }
                break;
            case 2:
                sp6 sp6Var = (sp6) obj5;
                qnc qncVar = (qnc) obj4;
                n57 n57Var = (n57) obj3;
                TLRPC.Photo photo = (TLRPC.Photo) obj2;
                dsb dsbVar5 = (dsb) obj;
                l5 l5Var = sp6Var.a;
                HashMap hashMap = sp6Var.d;
                if (z4) {
                    hashMap.put(sc4.t(null, qncVar), n57Var);
                    sc4.I(l5Var.a).Y(vo5.h(qncVar, photo), n57Var, "jpg", 3, 0);
                }
                if (z3) {
                    hashMap.put(sc4.t(null, dsbVar5), n57Var);
                    sc4.I(l5Var.a).a0(dsbVar5, n57Var, 3, 0);
                    break;
                }
                break;
            case 3:
                a27 a27Var = (a27) obj5;
                c27 c27Var = (c27) obj4;
                String str11 = (String) obj3;
                bvb bvbVar2 = (bvb) obj2;
                TLObject tLObject = (TLObject) obj;
                a27Var.w = false;
                a27Var.z = true;
                if (z4) {
                    pm.r(c27Var);
                }
                a27.l(a27Var.q, false, false);
                if (TextUtils.equals(str11, a27Var.t) && bvbVar2 == null) {
                    a27Var.z = true;
                    a27Var.h((vld) tLObject, str11, z3, false);
                    break;
                }
                break;
            default:
                bta btaVar = (bta) obj5;
                TLObject tLObject2 = (TLObject) obj4;
                dsb dsbVar6 = (dsb) obj3;
                bvb bvbVar3 = (bvb) obj2;
                bje bjeVar = (bje) obj;
                btaVar.getClass();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (!dja.b(xfb.b, tLObject2)) {
                        if (bvbVar3 != null) {
                            if (z4 && btaVar.C2 != null && (C = nva.v(btaVar.a, false).C(btaVar.R1, false)) != null) {
                                C.n(btaVar.C2, !bjeVar.unsave);
                            }
                            btaVar.j().t(d41.W(bvbVar3.text), null).k(false);
                            break;
                        }
                    } else {
                        btaVar.dismiss();
                        long q1 = btaVar.q1();
                        if (!z4) {
                            nva.v(btaVar.a, false).M(q1);
                        }
                        if (q1 < 0) {
                            d41.b0(T).s(dsbVar6, md6.M0(z3 ? 2131750138 : 2131750136, null), md6.M0(z3 ? 2131750139 : 2131750137, null)).j();
                            break;
                        } else {
                            d41.b0(T).s(dsbVar6, md6.M0(z3 ? 2131750001 : 2131749999, null), pm.S2(md6.M0(z3 ? 2131750002 : 2131750000, null), -1, 0, T instanceof ProfileActivity ? null : new c69(q1, T), null)).k(true);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ ns6(ut6 ut6Var, Integer num, ArrayList arrayList, boolean z, boolean z2, ArrayList[] arrayListArr, Runnable runnable) {
        this.d = ut6Var;
        this.e = num;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = arrayListArr;
        this.n = runnable;
    }

    public /* synthetic */ ns6(a27 a27Var, boolean z, c27 c27Var, String str, bvb bvbVar, TLObject tLObject, boolean z2) {
        this.d = a27Var;
        this.b = z;
        this.e = c27Var;
        this.f = str;
        this.h = bvbVar;
        this.n = tLObject;
        this.c = z2;
    }

    public /* synthetic */ ns6(rd7 rd7Var, dd7 dd7Var, bvb bvbVar, e eVar, TLMethod tLMethod, boolean z, boolean z2) {
        this.d = rd7Var;
        this.e = dd7Var;
        this.f = bvbVar;
        this.h = eVar;
        this.n = tLMethod;
        this.b = z;
        this.c = z2;
    }

    public /* synthetic */ ns6(bta btaVar, TLObject tLObject, boolean z, dsb dsbVar, boolean z2, bvb bvbVar, bje bjeVar) {
        this.d = btaVar;
        this.e = tLObject;
        this.b = z;
        this.f = dsbVar;
        this.c = z2;
        this.h = bvbVar;
        this.n = bjeVar;
    }
}
