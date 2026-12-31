// default package

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class tn9 {
    public static Object a(Spanned spanned, int i, int i2, Class cls) {
        for (Object obj : spanned.getSpans(i, Math.max(i, i2), cls)) {
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (spanStart <= i && spanEnd >= i2) {
                return obj;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ArrayList b(CharSequence charSequence) {
        qk2 qk2Var;
        int i;
        boolean z;
        ArrayList arrayList = new ArrayList();
        if (charSequence == null) {
            ilc ilcVar = new ilc();
            ilcVar.text = new isc();
            arrayList.add(ilcVar);
            return arrayList;
        }
        Spanned spanned = charSequence instanceof Spanned ? (Spanned) charSequence : null;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            if (charSequence.charAt(i2) == '\n') {
                arrayList2.add(Integer.valueOf(i2 + 1));
            }
        }
        int size = arrayList2.size();
        int[] iArr = new int[size];
        for (int i3 = 0; i3 < size; i3++) {
            iArr[i3] = ((Integer) arrayList2.get(i3)).intValue();
        }
        int length = charSequence.length();
        int i4 = 0;
        while (i4 < size) {
            int i5 = iArr[i4];
            i4++;
            boolean z2 = true;
            int i6 = i4 < size ? iArr[i4] - 1 : length;
            qk2 qk2Var2 = spanned == null ? null : (qk2) a(spanned, i5, i6, qk2.class);
            q69 q69Var = (spanned == null || qk2Var2 != null) ? 0 : (q69) a(spanned, i5, i6, q69.class);
            if (qk2Var2 != null) {
                qk2Var = qk2Var2;
            } else if (q69Var == 0) {
                CharSequence subSequence = charSequence.subSequence(i5, i6);
                ilc ilcVar2 = new ilc();
                ilcVar2.text = eq9.f(subSequence);
                arrayList.add(ilcVar2);
            } else {
                qk2Var = q69Var;
            }
            while (true) {
                if (i4 >= size) {
                    i = length;
                    z = z2;
                    break;
                }
                int i7 = iArr[i4];
                z = z2;
                int i8 = i4 + 1;
                if (i8 < size) {
                    i = length;
                    length = iArr[i8] - 1;
                } else {
                    i = length;
                }
                if ((qk2Var2 != null ? a(spanned, i7, length, qk2.class) : a(spanned, i7, length, q69.class)) != qk2Var) {
                    break;
                }
                i6 = length;
                i4 = i8;
                z2 = z;
                length = i;
            }
            CharSequence subSequence2 = charSequence.subSequence(i5, i6);
            if (qk2Var2 != null) {
                llc llcVar = new llc();
                llcVar.text = eq9.f(subSequence2);
                String str = qk2Var2.a;
                if (str == null) {
                    str = "";
                }
                llcVar.language = str;
                arrayList.add(llcVar);
            } else {
                dkc dkcVar = new dkc();
                dkcVar.text = eq9.f(subSequence2);
                dkcVar.caption_text = new isc();
                dkcVar.collapsed = (q69Var == 0 || !q69Var.e) ? false : z;
                arrayList.add(dkcVar);
            }
            length = i;
        }
        if (arrayList.isEmpty()) {
            ilc ilcVar3 = new ilc();
            ilcVar3.text = new isc();
            arrayList.add(ilcVar3);
        }
        return arrayList;
    }

    public static boolean c(urc urcVar) {
        if (urcVar == null || (urcVar instanceof isc) || (urcVar instanceof ssc) || (urcVar instanceof esc)) {
            return false;
        }
        if (!(urcVar instanceof dsc)) {
            if ((urcVar instanceof nsc) || (urcVar instanceof vsc) || (urcVar instanceof wsc) || (urcVar instanceof osc) || (urcVar instanceof TL_iv.textButton)) {
                return true;
            }
            return c(urcVar.text);
        }
        ArrayList<urc> arrayList = ((dsc) urcVar).texts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            urc urcVar2 = arrayList.get(i);
            i++;
            if (c(urcVar2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean d(ArrayList arrayList, HashMap hashMap) {
        boolean z;
        urc urcVar;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                hm0 hm0Var = (hm0) obj;
                if (hm0Var == null) {
                    z = false;
                } else {
                    ArrayList arrayList2 = hm0Var.k;
                    if (!hm0Var.i && hm0Var.c <= 0) {
                        wjc wjcVar = hm0Var.b;
                        if (!(wjcVar instanceof mlc)) {
                            boolean z2 = wjcVar instanceof dkc;
                            if (arrayList2.size() + (z2 ? 1 : 0) <= 1 && (!z2 || (urcVar = ((dkc) wjcVar).caption_text) == null || (urcVar instanceof isc) || eq9.l(urcVar).isEmpty())) {
                                if (hashMap != null && !arrayList2.isEmpty()) {
                                    int size2 = arrayList2.size();
                                    int i2 = 0;
                                    while (i2 < size2) {
                                        Object obj2 = arrayList2.get(i2);
                                        i2++;
                                        urc urcVar2 = (urc) hashMap.get((Long) obj2);
                                        if (urcVar2 != null && !(urcVar2 instanceof isc) && !eq9.l(urcVar2).isEmpty()) {
                                            break;
                                        }
                                    }
                                }
                                if ((wjcVar instanceof ilc) || (wjcVar instanceof llc) || z2) {
                                    z = c(wjcVar.text);
                                }
                            }
                        }
                    }
                    z = true;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    public static SpannableStringBuilder e(hm0 hm0Var, boolean z) {
        SpannableStringBuilder r;
        if (z) {
            wjc wjcVar = hm0Var.b;
            r = eq9.r(wjcVar != null ? wjcVar.text : null, wjcVar, false);
        } else {
            wjc wjcVar2 = hm0Var.b;
            r = eq9.r(wjcVar2 != null ? wjcVar2.text : null, wjcVar2, true);
        }
        if (!(hm0Var.b instanceof llc)) {
            return r;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(r);
        spannableStringBuilder.setSpan(new qk2(((llc) hm0Var.b).language, spannableStringBuilder.toString(), true), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder f(ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (arrayList != null && i < arrayList.size()) {
            hm0 hm0Var = (hm0) arrayList.get(i);
            if (hm0Var.k.isEmpty()) {
                wjc wjcVar = hm0Var.b;
                if ((wjcVar instanceof dkc) || (wjcVar instanceof mlc)) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z ? eq9.r(wjcVar.text, wjcVar, false) : eq9.r(wjcVar.text, wjcVar, true));
                    wjc wjcVar2 = hm0Var.b;
                    boolean z2 = (wjcVar2 instanceof dkc) && ((dkc) wjcVar2).collapsed;
                    if (spannableStringBuilder.length() > 0) {
                        q69.d(spannableStringBuilder, 0, spannableStringBuilder.length(), z2);
                    }
                    arrayList2.add(spannableStringBuilder);
                } else {
                    arrayList2.add(e(hm0Var, z));
                }
                i++;
            } else {
                long longValue = ((Long) hm0Var.k.get(0)).longValue();
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                int i2 = i;
                while (i2 < arrayList.size() && !((hm0) arrayList.get(i2)).k.isEmpty() && ((Long) ((hm0) arrayList.get(i2)).k.get(0)).longValue() == longValue) {
                    if (i2 > i) {
                        spannableStringBuilder2.append('\n');
                    }
                    spannableStringBuilder2.append((CharSequence) e((hm0) arrayList.get(i2), z));
                    i2++;
                }
                if (spannableStringBuilder2.length() > 0) {
                    q69.d(spannableStringBuilder2, 0, spannableStringBuilder2.length(), false);
                }
                arrayList2.add(spannableStringBuilder2);
                i = i2;
            }
        }
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            if (i3 > 0) {
                spannableStringBuilder3.append('\n');
            }
            spannableStringBuilder3.append((CharSequence) arrayList2.get(i3));
        }
        return spannableStringBuilder3;
    }

    public static SpannableStringBuilder g(ArrayList arrayList) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(f(arrayList, true));
        int length = spannableStringBuilder.length();
        eq9.o(spannableStringBuilder, 0, length, 65536, false, null);
        eq9.o(spannableStringBuilder, 0, length, TLObject.FLAG_14, false, null);
        eq9.o(spannableStringBuilder, 0, length, 32768, false, null);
        for (tp6 tp6Var : (tp6[]) spannableStringBuilder.getSpans(0, length, tp6.class)) {
            spannableStringBuilder.removeSpan(tp6Var);
        }
        return spannableStringBuilder;
    }
}
