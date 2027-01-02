// default package

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.IdentityHashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class el9 {
    public final ArrayList a;
    public final int b;

    public el9(ArrayList arrayList, int i) {
        this.a = arrayList;
        this.b = i;
    }

    public static void a(qrc qrcVar, ArrayList arrayList) {
        if (qrcVar == null || h(qrcVar) <= 0) {
            return;
        }
        arrayList.add(qrcVar);
    }

    public static void b(qrc qrcVar, StringBuilder sb, ArrayList arrayList) {
        wcc wccVar;
        int length;
        if (qrcVar == null || (qrcVar instanceof fsc) || (qrcVar instanceof isc)) {
            return;
        }
        if (qrcVar instanceof psc) {
            String str = ((psc) qrcVar).text_plain;
            if (str != null) {
                sb.append(str);
                return;
            }
            return;
        }
        if (qrcVar instanceof lsc) {
            String str2 = ((lsc) qrcVar).source;
            if (str2 != null) {
                sb.append(str2);
                return;
            }
            return;
        }
        int length2 = sb.length();
        if (qrcVar instanceof bsc) {
            bsc bscVar = (bsc) qrcVar;
            sb.append(TextUtils.isEmpty(bscVar.alt) ? "😀" : bscVar.alt);
            if (arrayList != null) {
                fdc fdcVar = new fdc();
                fdcVar.document_id = bscVar.document_id;
                int length3 = sb.length();
                if (length3 > length2) {
                    fdcVar.offset = length2;
                    fdcVar.length = length3 - length2;
                    arrayList.add(fdcVar);
                    return;
                }
                return;
            }
            return;
        }
        if (qrcVar instanceof asc) {
            ArrayList<qrc> arrayList2 = qrcVar.texts;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                qrc qrcVar2 = arrayList2.get(i);
                i++;
                b(qrcVar2, sb, arrayList);
            }
            return;
        }
        if (qrcVar instanceof dsc) {
            dsc dscVar = (dsc) qrcVar;
            b(gqg.j(dscVar.new_text) ? dscVar.old_text : dscVar.new_text, sb, arrayList);
            return;
        }
        b(qrcVar.text, sb, arrayList);
        if (arrayList != null) {
            if (qrcVar instanceof wrc) {
                wccVar = new bdc();
            } else if (qrcVar instanceof jsc) {
                wccVar = new mdc();
            } else if (qrcVar instanceof vsc) {
                wccVar = new wdc();
            } else if (qrcVar instanceof rsc) {
                wccVar = new tdc();
            } else if (qrcVar instanceof gsc) {
                wccVar = new edc();
            } else if (qrcVar instanceof qsc) {
                wccVar = new sdc();
            } else if (qrcVar instanceof wsc) {
                udc udcVar = new udc();
                udcVar.url = ((wsc) qrcVar).url;
                wccVar = udcVar;
            } else {
                wccVar = null;
            }
            if (wccVar == null || (length = sb.length()) <= length2) {
                return;
            }
            wccVar.offset = length2;
            wccVar.length = length - length2;
            arrayList.add(wccVar);
        }
    }

    public static boolean c(n57 n57Var) {
        a9c a9cVar;
        prc prcVar;
        al9 al9Var;
        return (n57Var == null || (a9cVar = n57Var.k) == null || (prcVar = a9cVar.rich_message) == null || (al9Var = n57Var.z2) == null || al9Var.c != prcVar) ? false : true;
    }

    public static void d(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                oic oicVar = (oic) obj;
                if ((oicVar instanceof akc) || (oicVar instanceof ojc) || (oicVar instanceof pjc) || (oicVar instanceof qjc) || (oicVar instanceof rjc) || (oicVar instanceof sjc) || (oicVar instanceof tjc) || (oicVar instanceof ljc) || (oicVar instanceof lkc) || (oicVar instanceof dkc)) {
                    a(oicVar.text, arrayList2);
                } else if (oicVar instanceof xjc) {
                    String str = ((xjc) oicVar).source;
                    if (!TextUtils.isEmpty(str)) {
                        lsc lscVar = new lsc();
                        lscVar.source = str;
                        arrayList2.add(lscVar);
                    }
                } else if (oicVar instanceof vic) {
                    a(oicVar.text, arrayList2);
                    a(((vic) oicVar).caption_text, arrayList2);
                } else if (oicVar instanceof wic) {
                    wic wicVar = (wic) oicVar;
                    d(wicVar.blocks, arrayList2);
                    a(wicVar.caption_text, arrayList2);
                } else if (oicVar instanceof ekc) {
                    a(oicVar.text, arrayList2);
                    a(((ekc) oicVar).caption_text, arrayList2);
                } else if (oicVar instanceof vjc) {
                    ArrayList<skc> arrayList3 = ((vjc) oicVar).items;
                    int size2 = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        skc skcVar = arrayList3.get(i2);
                        i2++;
                        skc skcVar2 = skcVar;
                        if (skcVar2 instanceof vkc) {
                            a(((vkc) skcVar2).text, arrayList2);
                        } else if (skcVar2 instanceof tkc) {
                            d(((tkc) skcVar2).blocks, arrayList2);
                        }
                    }
                } else if (oicVar instanceof yjc) {
                    ArrayList<xkc> arrayList4 = ((yjc) oicVar).items;
                    int size3 = arrayList4.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        xkc xkcVar = arrayList4.get(i3);
                        i3++;
                        xkc xkcVar2 = xkcVar;
                        if (xkcVar2 instanceof alc) {
                            a(((alc) xkcVar2).text, arrayList2);
                        } else if (xkcVar2 instanceof ykc) {
                            d(((ykc) xkcVar2).blocks, arrayList2);
                        }
                    }
                } else if (oicVar instanceof kkc) {
                    kkc kkcVar = (kkc) oicVar;
                    a(kkcVar.title, arrayList2);
                    ArrayList<elc> arrayList5 = kkcVar.rows;
                    int size4 = arrayList5.size();
                    int i4 = 0;
                    while (i4 < size4) {
                        elc elcVar = arrayList5.get(i4);
                        i4++;
                        ArrayList<dlc> arrayList6 = elcVar.cells;
                        int size5 = arrayList6.size();
                        int i5 = 0;
                        while (i5 < size5) {
                            dlc dlcVar = arrayList6.get(i5);
                            i5++;
                            a(dlcVar.text, arrayList2);
                        }
                    }
                } else if (oicVar instanceof ejc) {
                    ejc ejcVar = (ejc) oicVar;
                    a(ejcVar.title, arrayList2);
                    d(ejcVar.blocks, arrayList2);
                } else if ((oicVar instanceof bkc) || (oicVar instanceof okc) || (oicVar instanceof ric) || (oicVar instanceof wjc)) {
                    rkc rkcVar = oicVar.caption;
                    if (rkcVar != null) {
                        a(rkcVar.text, arrayList2);
                        a(rkcVar.credit, arrayList2);
                    }
                } else if (oicVar instanceof bjc) {
                    d(((bjc) oicVar).items, arrayList2);
                    rkc rkcVar2 = oicVar.caption;
                    if (rkcVar2 != null) {
                        a(rkcVar2.text, arrayList2);
                        a(rkcVar2.credit, arrayList2);
                    }
                } else if (oicVar instanceof gkc) {
                    d(((gkc) oicVar).items, arrayList2);
                    rkc rkcVar3 = oicVar.caption;
                    if (rkcVar3 != null) {
                        a(rkcVar3.text, arrayList2);
                        a(rkcVar3.credit, arrayList2);
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public static ArrayList e(prc prcVar) {
        ArrayList arrayList = new ArrayList();
        if (prcVar != null) {
            d(prcVar.blocks, arrayList);
        }
        return arrayList;
    }

    public static void f(bgc bgcVar) {
        if (bgcVar.quote_rich == null || bgcVar.quote_text != null) {
            return;
        }
        a.l();
        ArrayList<wcc> arrayList = new ArrayList<>();
        bgcVar.quote_text = i(bgcVar.quote_rich, arrayList);
        bgcVar.flags |= 64;
        bgcVar.quote_entities = arrayList;
        if (arrayList.isEmpty()) {
            return;
        }
        bgcVar.flags |= 128;
    }

    public static int[] g(n57 n57Var, String str, int i) {
        ArrayList arrayList;
        int[] iArr = null;
        if (n57Var == null || n57Var.z2 == null || TextUtils.isEmpty(str)) {
            return null;
        }
        al9 al9Var = n57Var.z2;
        prc prcVar = al9Var.c;
        ArrayList arrayList2 = al9Var.n;
        ArrayList e = e(prcVar);
        if (e.isEmpty()) {
            return null;
        }
        int[] iArr2 = new int[e.size()];
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (int i3 = 0; i3 < e.size(); i3++) {
            if (i3 > 0) {
                sb.append('\n');
            }
            iArr2[i3] = sb.length();
            b((qrc) e.get(i3), sb, null);
        }
        int Z = n57.Z(i, sb.toString(), str);
        if (Z < 0) {
            return null;
        }
        int length = str.length() + Z;
        IdentityHashMap identityHashMap = new IdentityHashMap();
        int i4 = 0;
        while (i4 < arrayList2.size()) {
            CharSequence m = m((ote) arrayList2.get(i4));
            if (m instanceof Spanned) {
                Spanned spanned = (Spanned) m;
                int intValue = ((Integer) al9Var.o.get(i4)).intValue();
                uj9[] uj9VarArr = (uj9[]) spanned.getSpans(i2, m.length(), uj9.class);
                int length2 = uj9VarArr.length;
                int i5 = i2;
                while (i5 < length2) {
                    uj9 uj9Var = uj9VarArr[i5];
                    int[] iArr3 = iArr;
                    if (identityHashMap.containsKey(uj9Var.a)) {
                        arrayList = arrayList2;
                    } else {
                        arrayList = arrayList2;
                        identityHashMap.put(uj9Var.a, new int[]{spanned.getSpanStart(uj9Var) + intValue, spanned.getSpanEnd(uj9Var) + intValue, uj9Var.b});
                    }
                    i5++;
                    iArr = iArr3;
                    arrayList2 = arrayList;
                }
            }
            i4++;
            iArr = iArr;
            arrayList2 = arrayList2;
            i2 = 0;
        }
        int[] iArr4 = iArr;
        int i6 = -1;
        int i7 = -1;
        for (int i8 = 0; i8 < e.size(); i8++) {
            int h = h((qrc) e.get(i8)) + iArr2[i8];
            if (i6 < 0 && Z < h && identityHashMap.containsKey(e.get(i8))) {
                i6 = i8;
            }
            if (iArr2[i8] < length && identityHashMap.containsKey(e.get(i8))) {
                i7 = i8;
            }
        }
        if (i6 < 0 || i7 < 0 || i6 > i7) {
            return iArr4;
        }
        int[] iArr5 = (int[]) identityHashMap.get(e.get(i6));
        int[] iArr6 = (int[]) identityHashMap.get(e.get(i7));
        int j = j(al9Var, (qrc) e.get(i6), iArr5[2], Math.max(0, Z - iArr2[i6]), false);
        int j2 = j(al9Var, (qrc) e.get(i7), iArr6[2], Math.min(h((qrc) e.get(i7)), length - iArr2[i7]), true);
        int i9 = iArr5[0];
        int min = Math.min(j, iArr5[1] - i9) + i9;
        int i10 = iArr6[0];
        int min2 = Math.min(j2, iArr6[1] - i10) + i10;
        return min2 <= min ? iArr4 : new int[]{min, min2};
    }

    public static int h(qrc qrcVar) {
        StringBuilder sb = new StringBuilder();
        b(qrcVar, sb, null);
        return sb.toString().length();
    }

    public static String i(ArrayList arrayList, ArrayList arrayList2) {
        StringBuilder sb = new StringBuilder();
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (i > 0) {
                    sb.append('\n');
                }
                b((qrc) arrayList.get(i), sb, arrayList2);
            }
        }
        return sb.toString();
    }

    public static int j(al9 al9Var, qrc qrcVar, int i, int i2, boolean z) {
        IdentityHashMap identityHashMap = new IdentityHashMap();
        SpannableStringBuilder o = al9Var.o(qrcVar, i, identityHashMap);
        int k = k(qrcVar, identityHashMap, i2, z, new int[]{0});
        return k < 0 ? o.length() : k;
    }

    public static int k(qrc qrcVar, IdentityHashMap identityHashMap, int i, boolean z, int[] iArr) {
        if (qrcVar == null || (qrcVar instanceof fsc) || (qrcVar instanceof isc)) {
            return -1;
        }
        int[] iArr2 = (int[]) identityHashMap.get(qrcVar);
        int i2 = 0;
        if (qrcVar instanceof asc) {
            ArrayList<qrc> arrayList = qrcVar.texts;
            int size = arrayList.size();
            while (i2 < size) {
                qrc qrcVar2 = arrayList.get(i2);
                i2++;
                int k = k(qrcVar2, identityHashMap, i, z, iArr);
                if (k >= 0) {
                    return k;
                }
            }
            return -1;
        }
        if (qrcVar instanceof dsc) {
            dsc dscVar = (dsc) qrcVar;
            return k(gqg.j(dscVar.new_text) ? dscVar.old_text : dscVar.new_text, identityHashMap, i, z, iArr);
        }
        boolean z2 = qrcVar instanceof psc;
        if (!z2 && !(qrcVar instanceof lsc) && !(qrcVar instanceof bsc) && !(qrcVar instanceof yrc)) {
            return k(qrcVar.text, identityHashMap, i, z, iArr);
        }
        int h = h(qrcVar);
        int i3 = iArr[0];
        int i4 = i - i3;
        iArr[0] = i3 + h;
        if (iArr2 == null) {
            return -1;
        }
        if (z) {
            if (i4 > h) {
                return -1;
            }
        } else if (i4 >= h) {
            return -1;
        }
        if (z2) {
            int i5 = iArr2[1];
            int i6 = iArr2[0];
            if (i5 - i6 == h) {
                return Math.max(0, i4) + i6;
            }
        }
        return (!z || i4 <= 0) ? iArr2[0] : iArr2[1];
    }

    public static el9 l(int i, int i2, n57 n57Var) {
        int intValue;
        int intValue2;
        boolean z;
        int j;
        qrc x;
        int i3;
        if (c(n57Var)) {
            al9 al9Var = n57Var.z2;
            int f = rd7.w1(n57Var.K1).r4.f2.f();
            ArrayList e = e(al9Var.c);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            for (int i4 = 0; i4 < e.size(); i4++) {
                identityHashMap.put((qrc) e.get(i4), Integer.valueOf(i4));
            }
            boolean z2 = true;
            wr o = o(al9Var, Math.min(i, i2), true, identityHashMap);
            wr o2 = o(al9Var, Math.max(i, i2), false, identityHashMap);
            if (o != null) {
                int i5 = o.a;
                if (o2 != null && (intValue = ((Integer) identityHashMap.get(((uj9) o.c).a)).intValue()) <= (intValue2 = ((Integer) identityHashMap.get(((uj9) o2.c).a)).intValue()) && (intValue != intValue2 || i5 < o2.a)) {
                    wr l = wr.l(al9Var, o);
                    wr l2 = intValue == intValue2 ? l : wr.l(al9Var, o2);
                    if (l != null && l2 != null) {
                        dl9 dl9Var = new dl9(al9Var, e, intValue, o.a, l, intValue2, o2.a, l2);
                        if ((intValue2 - intValue) + 1 > 32) {
                            int i6 = intValue + 31;
                            if (i6 != intValue2) {
                                dl9Var.h = null;
                            }
                            dl9Var.f = i6;
                            dl9Var.g = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        }
                        int i7 = 0;
                        loop1: while (i7 < 8 && dl9Var.f >= intValue) {
                            int i8 = intValue;
                            int i9 = 0;
                            while (i8 <= dl9Var.f) {
                                qrc a = dl9Var.a(i8);
                                StringBuilder sb = new StringBuilder();
                                b(a, sb, null);
                                String sb2 = sb.toString();
                                int codePointCount = sb2.codePointCount(0, sb2.length()) + i9;
                                if (codePointCount > f) {
                                    int i10 = f - i9;
                                    int i11 = dl9Var.d;
                                    if (i10 <= 0) {
                                        j = -1;
                                        z = z2;
                                    } else {
                                        int offsetByCodePoints = sb2.offsetByCodePoints(0, i10);
                                        z = z2;
                                        wr b = dl9Var.b(i8);
                                        if (i8 == intValue && i11 > 0 && (x = dl9Var.e.x(0, i11)) != null) {
                                            offsetByCodePoints += h(x);
                                        }
                                        j = j(dl9Var.a, (qrc) dl9Var.b.get(i8), b.b, offsetByCodePoints, false);
                                    }
                                    if (i10 > 0) {
                                        if (i8 != dl9Var.c) {
                                            i11 = 0;
                                        }
                                        if (j > i11 && (i8 != (i3 = dl9Var.f) || j < dl9Var.g)) {
                                            if (i8 != i3) {
                                                dl9Var.h = null;
                                            }
                                            dl9Var.f = i8;
                                            dl9Var.g = j;
                                            i7++;
                                            z2 = z;
                                        }
                                    }
                                    int i12 = i8 - 1;
                                    if (i12 != dl9Var.f) {
                                        dl9Var.h = null;
                                    }
                                    dl9Var.f = i12;
                                    dl9Var.g = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                    i7++;
                                    z2 = z;
                                } else {
                                    i8++;
                                    i9 = codePointCount;
                                }
                            }
                        }
                        if (dl9Var.f >= intValue) {
                            ArrayList arrayList = new ArrayList();
                            for (int i13 = intValue; i13 <= dl9Var.f; i13++) {
                                qrc p = p(dl9Var.a(i13));
                                if (p != null && h(p) > 0) {
                                    arrayList.add(p);
                                }
                            }
                            if (!arrayList.isEmpty() && arrayList.size() <= 32) {
                                int i14 = 0;
                                for (int i15 = 0; i15 < intValue; i15++) {
                                    i14 += h((qrc) e.get(i15)) + 1;
                                }
                                qrc x2 = l.x(0, i5);
                                if (x2 != null) {
                                    i14 += h(x2);
                                }
                                return new el9(arrayList, i14);
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static CharSequence m(ote oteVar) {
        Layout a = oteVar == null ? null : oteVar.a();
        if (a == null) {
            return null;
        }
        return a.getText();
    }

    public static boolean n(qrc qrcVar) {
        if (qrcVar == null) {
            return false;
        }
        if (qrcVar instanceof yrc) {
            return true;
        }
        if (!(qrcVar instanceof asc)) {
            return n(qrcVar.text);
        }
        ArrayList<qrc> arrayList = qrcVar.texts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            qrc qrcVar2 = arrayList.get(i);
            i++;
            if (n(qrcVar2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static wr o(al9 al9Var, int i, final boolean z, IdentityHashMap identityHashMap) {
        int i2;
        int i3;
        final Spanned spanned;
        uj9 uj9Var;
        int spanStart;
        int min;
        ArrayList arrayList = al9Var.n;
        ArrayList arrayList2 = al9Var.o;
        int size = arrayList.size();
        boolean z2 = true;
        int i4 = 0;
        if (z) {
            i3 = 1;
            i2 = 0;
        } else {
            i2 = size - 1;
            i3 = -1;
        }
        while (true) {
            if (z) {
                if (i2 >= size) {
                    break;
                }
                int intValue = ((Integer) arrayList2.get(i2)).intValue();
                CharSequence m = m((ote) arrayList.get(i2));
                int length = (m != null ? 0 : m.length()) + intValue;
                if (z) {
                    if (intValue < i) {
                        break;
                    }
                    i2 += i3;
                } else {
                    if (length > i) {
                        break;
                    }
                    i2 += i3;
                }
            } else {
                if (i2 < 0) {
                    break;
                }
                int intValue2 = ((Integer) arrayList2.get(i2)).intValue();
                CharSequence m2 = m((ote) arrayList.get(i2));
                int length2 = (m2 != null ? 0 : m2.length()) + intValue2;
                if (z) {
                }
            }
        }
        loop1: while (true) {
            if (z) {
                if (i2 >= size) {
                    return null;
                }
            } else if (i2 < 0) {
                return null;
            }
            int intValue3 = ((Integer) arrayList2.get(i2)).intValue();
            CharSequence m3 = m((ote) arrayList.get(i2));
            if (m3 instanceof Spanned) {
                spanned = (Spanned) m3;
                int max = z2 ? Math.max(i4, Math.min(m3.length(), i - intValue3)) : z ? i4 : m3.length();
                uj9[] uj9VarArr = (uj9[]) spanned.getSpans(i4, m3.length(), uj9.class);
                if (uj9VarArr != null && uj9VarArr.length != 0) {
                    Arrays.sort(uj9VarArr, new Comparator() { // from class: cl9
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            uj9 uj9Var2 = (uj9) obj;
                            uj9 uj9Var3 = (uj9) obj2;
                            boolean z3 = z;
                            Spanned spanned2 = spanned;
                            return z3 ? spanned2.getSpanStart(uj9Var2) - spanned2.getSpanStart(uj9Var3) : spanned2.getSpanEnd(uj9Var3) - spanned2.getSpanEnd(uj9Var2);
                        }
                    });
                    int length3 = uj9VarArr.length;
                    for (int i5 = i4; i5 < length3; i5++) {
                        uj9Var = uj9VarArr[i5];
                        if (identityHashMap.containsKey(uj9Var.a)) {
                            spanStart = spanned.getSpanStart(uj9Var);
                            int spanEnd = spanned.getSpanEnd(uj9Var);
                            if (!z) {
                                if (spanStart < max) {
                                    min = Math.min(max, spanEnd);
                                    break loop1;
                                }
                            } else {
                                if (spanEnd > max) {
                                    min = Math.max(max, spanStart);
                                    break loop1;
                                }
                            }
                        }
                    }
                }
            }
            i2 += i3;
            z2 = false;
            i4 = 0;
        }
        int i6 = min - spanStart;
        wr wrVar = new wr();
        wrVar.c = uj9Var;
        wrVar.a = i6;
        wrVar.d = spanned;
        wrVar.b = spanStart;
        return wrVar;
    }

    public static qrc p(qrc qrcVar) {
        qrc qrcVar2;
        if (qrcVar == null || !n(qrcVar)) {
            return qrcVar;
        }
        if (qrcVar instanceof yrc) {
            psc pscVar = new psc();
            pscVar.text_plain = al9.w(qrcVar.text);
            return pscVar;
        }
        int i = 0;
        if (qrcVar instanceof asc) {
            asc ascVar = new asc();
            ArrayList<qrc> arrayList = qrcVar.texts;
            int size = arrayList.size();
            while (i < size) {
                qrc qrcVar3 = arrayList.get(i);
                i++;
                ascVar.texts.add(p(qrcVar3));
            }
            return ascVar;
        }
        try {
            qrcVar2 = (qrc) TLObject.deepCopy(qrcVar, new bl9((byte) 0));
        } catch (Exception e) {
            xc4.g(e, true);
            qrcVar2 = null;
        }
        if (qrcVar2 == null) {
            return null;
        }
        qrcVar2.text = p(qrcVar.text);
        return qrcVar2;
    }
}
