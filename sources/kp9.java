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
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kp9 {
    public final ArrayList a;
    public final int b;

    public kp9(ArrayList arrayList, int i) {
        this.a = arrayList;
        this.b = i;
    }

    public static void a(urc urcVar, ArrayList arrayList) {
        if (urcVar == null || h(urcVar) <= 0) {
            return;
        }
        arrayList.add(urcVar);
    }

    public static void b(urc urcVar, StringBuilder sb, ArrayList arrayList) {
        fec fecVar;
        int length;
        if (urcVar == null || (urcVar instanceof isc) || (urcVar instanceof lsc)) {
            return;
        }
        if (urcVar instanceof ssc) {
            String str = ((ssc) urcVar).text_plain;
            if (str != null) {
                sb.append(str);
                return;
            }
            return;
        }
        if (urcVar instanceof osc) {
            String str2 = ((osc) urcVar).source;
            if (str2 != null) {
                sb.append(str2);
                return;
            }
            return;
        }
        int length2 = sb.length();
        if (urcVar instanceof esc) {
            esc escVar = (esc) urcVar;
            sb.append(TextUtils.isEmpty(escVar.alt) ? "😀" : escVar.alt);
            if (arrayList != null) {
                nec necVar = new nec();
                necVar.document_id = escVar.document_id;
                int length3 = sb.length();
                if (length3 > length2) {
                    necVar.offset = length2;
                    necVar.length = length3 - length2;
                    arrayList.add(necVar);
                    return;
                }
                return;
            }
            return;
        }
        if (urcVar instanceof dsc) {
            ArrayList<urc> arrayList2 = urcVar.texts;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                urc urcVar2 = arrayList2.get(i);
                i++;
                b(urcVar2, sb, arrayList);
            }
            return;
        }
        if (urcVar instanceof gsc) {
            gsc gscVar = (gsc) urcVar;
            b(eq9.j(gscVar.new_text) ? gscVar.old_text : gscVar.new_text, sb, arrayList);
            return;
        }
        b(urcVar.text, sb, arrayList);
        if (arrayList != null) {
            if (urcVar instanceof asc) {
                fecVar = new jec();
            } else if (urcVar instanceof msc) {
                fecVar = new uec();
            } else if (urcVar instanceof ysc) {
                fecVar = new dfc();
            } else if (urcVar instanceof usc) {
                fecVar = new afc();
            } else if (urcVar instanceof jsc) {
                fecVar = new mec();
            } else if (urcVar instanceof tsc) {
                fecVar = new zec();
            } else if (urcVar instanceof zsc) {
                bfc bfcVar = new bfc();
                bfcVar.url = ((zsc) urcVar).url;
                fecVar = bfcVar;
            } else {
                fecVar = null;
            }
            if (fecVar == null || (length = sb.length()) <= length2) {
                return;
            }
            fecVar.offset = length2;
            fecVar.length = length - length2;
            arrayList.add(fecVar);
        }
    }

    public static boolean c(z77 z77Var) {
        fac facVar;
        trc trcVar;
        fp9 fp9Var;
        return (z77Var == null || (facVar = z77Var.k) == null || (trcVar = facVar.rich_message) == null || (fp9Var = z77Var.z2) == null || fp9Var.c != trcVar) ? false : true;
    }

    public static void d(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                wjc wjcVar = (wjc) obj;
                if ((wjcVar instanceof ilc) || (wjcVar instanceof wkc) || (wjcVar instanceof xkc) || (wjcVar instanceof ykc) || (wjcVar instanceof zkc) || (wjcVar instanceof alc) || (wjcVar instanceof blc) || (wjcVar instanceof tkc) || (wjcVar instanceof tlc) || (wjcVar instanceof llc)) {
                    a(wjcVar.text, arrayList2);
                } else if (wjcVar instanceof flc) {
                    String str = ((flc) wjcVar).source;
                    if (!TextUtils.isEmpty(str)) {
                        osc oscVar = new osc();
                        oscVar.source = str;
                        arrayList2.add(oscVar);
                    }
                } else if (wjcVar instanceof dkc) {
                    a(wjcVar.text, arrayList2);
                    a(((dkc) wjcVar).caption_text, arrayList2);
                } else if (wjcVar instanceof ekc) {
                    ekc ekcVar = (ekc) wjcVar;
                    d(ekcVar.blocks, arrayList2);
                    a(ekcVar.caption_text, arrayList2);
                } else if (wjcVar instanceof mlc) {
                    a(wjcVar.text, arrayList2);
                    a(((mlc) wjcVar).caption_text, arrayList2);
                } else if (wjcVar instanceof dlc) {
                    ArrayList<zlc> arrayList3 = ((dlc) wjcVar).items;
                    int size2 = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        zlc zlcVar = arrayList3.get(i2);
                        i2++;
                        zlc zlcVar2 = zlcVar;
                        if (zlcVar2 instanceof cmc) {
                            a(((cmc) zlcVar2).text, arrayList2);
                        } else if (zlcVar2 instanceof amc) {
                            d(((amc) zlcVar2).blocks, arrayList2);
                        }
                    }
                } else if (wjcVar instanceof glc) {
                    ArrayList<emc> arrayList4 = ((glc) wjcVar).items;
                    int size3 = arrayList4.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        emc emcVar = arrayList4.get(i3);
                        i3++;
                        emc emcVar2 = emcVar;
                        if (emcVar2 instanceof hmc) {
                            a(((hmc) emcVar2).text, arrayList2);
                        } else if (emcVar2 instanceof fmc) {
                            d(((fmc) emcVar2).blocks, arrayList2);
                        }
                    }
                } else if (wjcVar instanceof slc) {
                    slc slcVar = (slc) wjcVar;
                    a(slcVar.title, arrayList2);
                    ArrayList<lmc> arrayList5 = slcVar.rows;
                    int size4 = arrayList5.size();
                    int i4 = 0;
                    while (i4 < size4) {
                        lmc lmcVar = arrayList5.get(i4);
                        i4++;
                        ArrayList<kmc> arrayList6 = lmcVar.cells;
                        int size5 = arrayList6.size();
                        int i5 = 0;
                        while (i5 < size5) {
                            kmc kmcVar = arrayList6.get(i5);
                            i5++;
                            a(kmcVar.text, arrayList2);
                        }
                    }
                } else if (wjcVar instanceof mkc) {
                    mkc mkcVar = (mkc) wjcVar;
                    a(mkcVar.title, arrayList2);
                    d(mkcVar.blocks, arrayList2);
                } else if ((wjcVar instanceof jlc) || (wjcVar instanceof wlc) || (wjcVar instanceof zjc) || (wjcVar instanceof elc)) {
                    ylc ylcVar = wjcVar.caption;
                    if (ylcVar != null) {
                        a(ylcVar.text, arrayList2);
                        a(ylcVar.credit, arrayList2);
                    }
                } else if (wjcVar instanceof jkc) {
                    d(((jkc) wjcVar).items, arrayList2);
                    ylc ylcVar2 = wjcVar.caption;
                    if (ylcVar2 != null) {
                        a(ylcVar2.text, arrayList2);
                        a(ylcVar2.credit, arrayList2);
                    }
                } else if (wjcVar instanceof olc) {
                    d(((olc) wjcVar).items, arrayList2);
                    ylc ylcVar3 = wjcVar.caption;
                    if (ylcVar3 != null) {
                        a(ylcVar3.text, arrayList2);
                        a(ylcVar3.credit, arrayList2);
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public static ArrayList e(trc trcVar) {
        ArrayList arrayList = new ArrayList();
        if (trcVar != null) {
            d(trcVar.blocks, arrayList);
        }
        return arrayList;
    }

    public static void f(jhc jhcVar) {
        if (jhcVar.quote_rich == null || jhcVar.quote_text != null) {
            return;
        }
        a.l();
        ArrayList<fec> arrayList = new ArrayList<>();
        jhcVar.quote_text = i(jhcVar.quote_rich, arrayList);
        jhcVar.flags |= 64;
        jhcVar.quote_entities = arrayList;
        if (arrayList.isEmpty()) {
            return;
        }
        jhcVar.flags |= 128;
    }

    public static int[] g(z77 z77Var, String str, int i) {
        ArrayList arrayList;
        int[] iArr = null;
        if (z77Var == null || z77Var.z2 == null || TextUtils.isEmpty(str)) {
            return null;
        }
        fp9 fp9Var = z77Var.z2;
        trc trcVar = fp9Var.c;
        ArrayList arrayList2 = fp9Var.n;
        ArrayList e = e(trcVar);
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
            b((urc) e.get(i3), sb, null);
        }
        int Z = z77.Z(i, sb.toString(), str);
        if (Z < 0) {
            return null;
        }
        int length = str.length() + Z;
        IdentityHashMap identityHashMap = new IdentityHashMap();
        int i4 = 0;
        while (i4 < arrayList2.size()) {
            CharSequence m = m((kte) arrayList2.get(i4));
            if (m instanceof Spanned) {
                Spanned spanned = (Spanned) m;
                int intValue = ((Integer) fp9Var.o.get(i4)).intValue();
                zn9[] zn9VarArr = (zn9[]) spanned.getSpans(i2, m.length(), zn9.class);
                int length2 = zn9VarArr.length;
                int i5 = i2;
                while (i5 < length2) {
                    zn9 zn9Var = zn9VarArr[i5];
                    int[] iArr3 = iArr;
                    if (identityHashMap.containsKey(zn9Var.a)) {
                        arrayList = arrayList2;
                    } else {
                        arrayList = arrayList2;
                        identityHashMap.put(zn9Var.a, new int[]{spanned.getSpanStart(zn9Var) + intValue, spanned.getSpanEnd(zn9Var) + intValue, zn9Var.b});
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
            int h = h((urc) e.get(i8)) + iArr2[i8];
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
        int j = j(fp9Var, (urc) e.get(i6), iArr5[2], Math.max(0, Z - iArr2[i6]), false);
        int j2 = j(fp9Var, (urc) e.get(i7), iArr6[2], Math.min(h((urc) e.get(i7)), length - iArr2[i7]), true);
        int i9 = iArr5[0];
        int min = Math.min(j, iArr5[1] - i9) + i9;
        int i10 = iArr6[0];
        int min2 = Math.min(j2, iArr6[1] - i10) + i10;
        return min2 <= min ? iArr4 : new int[]{min, min2};
    }

    public static int h(urc urcVar) {
        StringBuilder sb = new StringBuilder();
        b(urcVar, sb, null);
        return sb.toString().length();
    }

    public static String i(ArrayList arrayList, ArrayList arrayList2) {
        StringBuilder sb = new StringBuilder();
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (i > 0) {
                    sb.append('\n');
                }
                b((urc) arrayList.get(i), sb, arrayList2);
            }
        }
        return sb.toString();
    }

    public static int j(fp9 fp9Var, urc urcVar, int i, int i2, boolean z) {
        IdentityHashMap identityHashMap = new IdentityHashMap();
        SpannableStringBuilder o = fp9Var.o(urcVar, i, identityHashMap);
        int k = k(urcVar, identityHashMap, i2, z, new int[]{0});
        return k < 0 ? o.length() : k;
    }

    public static int k(urc urcVar, IdentityHashMap identityHashMap, int i, boolean z, int[] iArr) {
        if (urcVar == null || (urcVar instanceof isc) || (urcVar instanceof lsc)) {
            return -1;
        }
        int[] iArr2 = (int[]) identityHashMap.get(urcVar);
        int i2 = 0;
        if (urcVar instanceof dsc) {
            ArrayList<urc> arrayList = urcVar.texts;
            int size = arrayList.size();
            while (i2 < size) {
                urc urcVar2 = arrayList.get(i2);
                i2++;
                int k = k(urcVar2, identityHashMap, i, z, iArr);
                if (k >= 0) {
                    return k;
                }
            }
            return -1;
        }
        if (urcVar instanceof gsc) {
            gsc gscVar = (gsc) urcVar;
            return k(eq9.j(gscVar.new_text) ? gscVar.old_text : gscVar.new_text, identityHashMap, i, z, iArr);
        }
        boolean z2 = urcVar instanceof ssc;
        if (!z2 && !(urcVar instanceof osc) && !(urcVar instanceof esc) && !(urcVar instanceof TL_iv.textButton)) {
            return k(urcVar.text, identityHashMap, i, z, iArr);
        }
        int h = h(urcVar);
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

    public static kp9 l(int i, int i2, z77 z77Var) {
        int intValue;
        int intValue2;
        boolean z;
        int j;
        urc b;
        int i3;
        if (c(z77Var)) {
            fp9 fp9Var = z77Var.z2;
            int f = gg7.w1(z77Var.K1).r4.f2.f();
            ArrayList e = e(fp9Var.c);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            for (int i4 = 0; i4 < e.size(); i4++) {
                identityHashMap.put((urc) e.get(i4), Integer.valueOf(i4));
            }
            boolean z2 = true;
            wr o = o(fp9Var, Math.min(i, i2), true, identityHashMap);
            wr o2 = o(fp9Var, Math.max(i, i2), false, identityHashMap);
            if (o != null) {
                int i5 = o.a;
                if (o2 != null && (intValue = ((Integer) identityHashMap.get(((zn9) o.c).a)).intValue()) <= (intValue2 = ((Integer) identityHashMap.get(((zn9) o2.c).a)).intValue()) && (intValue != intValue2 || i5 < o2.a)) {
                    jp9 a = jp9.a(fp9Var, o);
                    jp9 a2 = intValue == intValue2 ? a : jp9.a(fp9Var, o2);
                    if (a != null && a2 != null) {
                        ip9 ip9Var = new ip9(fp9Var, e, intValue, o.a, a, intValue2, o2.a, a2);
                        if ((intValue2 - intValue) + 1 > 32) {
                            int i6 = intValue + 31;
                            if (i6 != intValue2) {
                                ip9Var.h = null;
                            }
                            ip9Var.f = i6;
                            ip9Var.g = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        }
                        int i7 = 0;
                        loop1: while (i7 < 8 && ip9Var.f >= intValue) {
                            int i8 = intValue;
                            int i9 = 0;
                            while (i8 <= ip9Var.f) {
                                urc a3 = ip9Var.a(i8);
                                StringBuilder sb = new StringBuilder();
                                b(a3, sb, null);
                                String sb2 = sb.toString();
                                int codePointCount = sb2.codePointCount(0, sb2.length()) + i9;
                                if (codePointCount > f) {
                                    int i10 = f - i9;
                                    int i11 = ip9Var.d;
                                    if (i10 <= 0) {
                                        j = -1;
                                        z = z2;
                                    } else {
                                        int offsetByCodePoints = sb2.offsetByCodePoints(0, i10);
                                        z = z2;
                                        jp9 b2 = ip9Var.b(i8);
                                        if (i8 == intValue && i11 > 0 && (b = ip9Var.e.b(0, i11)) != null) {
                                            offsetByCodePoints += h(b);
                                        }
                                        j = j(ip9Var.a, (urc) ip9Var.b.get(i8), b2.d, offsetByCodePoints, false);
                                    }
                                    if (i10 > 0) {
                                        if (i8 != ip9Var.c) {
                                            i11 = 0;
                                        }
                                        if (j > i11 && (i8 != (i3 = ip9Var.f) || j < ip9Var.g)) {
                                            if (i8 != i3) {
                                                ip9Var.h = null;
                                            }
                                            ip9Var.f = i8;
                                            ip9Var.g = j;
                                            i7++;
                                            z2 = z;
                                        }
                                    }
                                    int i12 = i8 - 1;
                                    if (i12 != ip9Var.f) {
                                        ip9Var.h = null;
                                    }
                                    ip9Var.f = i12;
                                    ip9Var.g = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                    i7++;
                                    z2 = z;
                                } else {
                                    i8++;
                                    i9 = codePointCount;
                                }
                            }
                        }
                        if (ip9Var.f >= intValue) {
                            ArrayList arrayList = new ArrayList();
                            for (int i13 = intValue; i13 <= ip9Var.f; i13++) {
                                urc p = p(ip9Var.a(i13));
                                if (p != null && h(p) > 0) {
                                    arrayList.add(p);
                                }
                            }
                            if (!arrayList.isEmpty() && arrayList.size() <= 32) {
                                int i14 = 0;
                                for (int i15 = 0; i15 < intValue; i15++) {
                                    i14 += h((urc) e.get(i15)) + 1;
                                }
                                urc b3 = a.b(0, i5);
                                if (b3 != null) {
                                    i14 += h(b3);
                                }
                                return new kp9(arrayList, i14);
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static CharSequence m(kte kteVar) {
        Layout a = kteVar == null ? null : kteVar.a();
        if (a == null) {
            return null;
        }
        return a.getText();
    }

    public static boolean n(urc urcVar) {
        if (urcVar == null) {
            return false;
        }
        if (urcVar instanceof TL_iv.textButton) {
            return true;
        }
        if (!(urcVar instanceof dsc)) {
            return n(urcVar.text);
        }
        ArrayList<urc> arrayList = urcVar.texts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            urc urcVar2 = arrayList.get(i);
            i++;
            if (n(urcVar2)) {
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
    public static wr o(fp9 fp9Var, int i, final boolean z, IdentityHashMap identityHashMap) {
        int i2;
        int i3;
        final Spanned spanned;
        zn9 zn9Var;
        int spanStart;
        int min;
        ArrayList arrayList = fp9Var.n;
        ArrayList arrayList2 = fp9Var.o;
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
                CharSequence m = m((kte) arrayList.get(i2));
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
                CharSequence m2 = m((kte) arrayList.get(i2));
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
            CharSequence m3 = m((kte) arrayList.get(i2));
            if (m3 instanceof Spanned) {
                spanned = (Spanned) m3;
                int max = z2 ? Math.max(i4, Math.min(m3.length(), i - intValue3)) : z ? i4 : m3.length();
                zn9[] zn9VarArr = (zn9[]) spanned.getSpans(i4, m3.length(), zn9.class);
                if (zn9VarArr != null && zn9VarArr.length != 0) {
                    Arrays.sort(zn9VarArr, new Comparator() { // from class: hp9
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            zn9 zn9Var2 = (zn9) obj;
                            zn9 zn9Var3 = (zn9) obj2;
                            boolean z3 = z;
                            Spanned spanned2 = spanned;
                            return z3 ? spanned2.getSpanStart(zn9Var2) - spanned2.getSpanStart(zn9Var3) : spanned2.getSpanEnd(zn9Var3) - spanned2.getSpanEnd(zn9Var2);
                        }
                    });
                    int length3 = zn9VarArr.length;
                    for (int i5 = i4; i5 < length3; i5++) {
                        zn9Var = zn9VarArr[i5];
                        if (identityHashMap.containsKey(zn9Var.a)) {
                            spanStart = spanned.getSpanStart(zn9Var);
                            int spanEnd = spanned.getSpanEnd(zn9Var);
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
        wrVar.c = zn9Var;
        wrVar.a = i6;
        wrVar.d = spanned;
        wrVar.b = spanStart;
        return wrVar;
    }

    public static urc p(urc urcVar) {
        urc urcVar2;
        if (urcVar == null || !n(urcVar)) {
            return urcVar;
        }
        if (urcVar instanceof TL_iv.textButton) {
            ssc sscVar = new ssc();
            sscVar.text_plain = fp9.w(urcVar.text);
            return sscVar;
        }
        int i = 0;
        if (urcVar instanceof dsc) {
            dsc dscVar = new dsc();
            ArrayList<urc> arrayList = urcVar.texts;
            int size = arrayList.size();
            while (i < size) {
                urc urcVar3 = arrayList.get(i);
                i++;
                dscVar.texts.add(p(urcVar3));
            }
            return dscVar;
        }
        try {
            urcVar2 = (urc) TLObject.deepCopy(urcVar, new gp9((byte) 0));
        } catch (Exception e) {
            qe4.g(e, true);
            urcVar2 = null;
        }
        if (urcVar2 == null) {
            return null;
        }
        urcVar2.text = p(urcVar.text);
        return urcVar2;
    }
}
