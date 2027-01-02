// default package

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class n8i {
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
        uj2 uj2Var;
        int i;
        boolean z;
        ArrayList arrayList = new ArrayList();
        if (charSequence == null) {
            akc akcVar = new akc();
            akcVar.text = new fsc();
            arrayList.add(akcVar);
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
            uj2 uj2Var2 = spanned == null ? null : (uj2) a(spanned, i5, i6, uj2.class);
            d39 d39Var = (spanned == null || uj2Var2 != null) ? 0 : (d39) a(spanned, i5, i6, d39.class);
            if (uj2Var2 != null) {
                uj2Var = uj2Var2;
            } else if (d39Var == 0) {
                CharSequence subSequence = charSequence.subSequence(i5, i6);
                akc akcVar2 = new akc();
                akcVar2.text = gqg.f(subSequence);
                arrayList.add(akcVar2);
            } else {
                uj2Var = d39Var;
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
                if ((uj2Var2 != null ? a(spanned, i7, length, uj2.class) : a(spanned, i7, length, d39.class)) != uj2Var) {
                    break;
                }
                i6 = length;
                i4 = i8;
                z2 = z;
                length = i;
            }
            CharSequence subSequence2 = charSequence.subSequence(i5, i6);
            if (uj2Var2 != null) {
                dkc dkcVar = new dkc();
                dkcVar.text = gqg.f(subSequence2);
                String str = uj2Var2.a;
                if (str == null) {
                    str = "";
                }
                dkcVar.language = str;
                arrayList.add(dkcVar);
            } else {
                vic vicVar = new vic();
                vicVar.text = gqg.f(subSequence2);
                vicVar.caption_text = new fsc();
                vicVar.collapsed = (d39Var == 0 || !d39Var.e) ? false : z;
                arrayList.add(vicVar);
            }
            length = i;
        }
        if (arrayList.isEmpty()) {
            akc akcVar3 = new akc();
            akcVar3.text = new fsc();
            arrayList.add(akcVar3);
        }
        return arrayList;
    }

    public static boolean c(qrc qrcVar) {
        if (qrcVar == null || (qrcVar instanceof fsc) || (qrcVar instanceof psc) || (qrcVar instanceof bsc)) {
            return false;
        }
        if (!(qrcVar instanceof asc)) {
            if ((qrcVar instanceof ksc) || (qrcVar instanceof ssc) || (qrcVar instanceof tsc) || (qrcVar instanceof lsc) || (qrcVar instanceof yrc)) {
                return true;
            }
            return c(qrcVar.text);
        }
        ArrayList<qrc> arrayList = ((asc) qrcVar).texts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            qrc qrcVar2 = arrayList.get(i);
            i++;
            if (c(qrcVar2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean d(ArrayList arrayList, HashMap hashMap) {
        boolean z;
        qrc qrcVar;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                em0 em0Var = (em0) obj;
                if (em0Var == null) {
                    z = false;
                } else {
                    ArrayList arrayList2 = em0Var.k;
                    if (!em0Var.i && em0Var.c <= 0) {
                        oic oicVar = em0Var.b;
                        if (!(oicVar instanceof ekc)) {
                            boolean z2 = oicVar instanceof vic;
                            if (arrayList2.size() + (z2 ? 1 : 0) <= 1 && (!z2 || (qrcVar = ((vic) oicVar).caption_text) == null || (qrcVar instanceof fsc) || gqg.l(qrcVar).isEmpty())) {
                                if (hashMap != null && !arrayList2.isEmpty()) {
                                    int size2 = arrayList2.size();
                                    int i2 = 0;
                                    while (i2 < size2) {
                                        Object obj2 = arrayList2.get(i2);
                                        i2++;
                                        qrc qrcVar2 = (qrc) hashMap.get((Long) obj2);
                                        if (qrcVar2 != null && !(qrcVar2 instanceof fsc) && !gqg.l(qrcVar2).isEmpty()) {
                                            break;
                                        }
                                    }
                                }
                                if ((oicVar instanceof akc) || (oicVar instanceof dkc) || z2) {
                                    z = c(oicVar.text);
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

    public static SpannableStringBuilder e(em0 em0Var, boolean z) {
        SpannableStringBuilder r;
        if (z) {
            oic oicVar = em0Var.b;
            r = gqg.r(oicVar != null ? oicVar.text : null, oicVar, false);
        } else {
            oic oicVar2 = em0Var.b;
            r = gqg.r(oicVar2 != null ? oicVar2.text : null, oicVar2, true);
        }
        if (!(em0Var.b instanceof dkc)) {
            return r;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(r);
        spannableStringBuilder.setSpan(new uj2(((dkc) em0Var.b).language, spannableStringBuilder.toString(), true), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder f(ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (arrayList != null && i < arrayList.size()) {
            em0 em0Var = (em0) arrayList.get(i);
            if (em0Var.k.isEmpty()) {
                oic oicVar = em0Var.b;
                if ((oicVar instanceof vic) || (oicVar instanceof ekc)) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z ? gqg.r(oicVar.text, oicVar, false) : gqg.r(oicVar.text, oicVar, true));
                    oic oicVar2 = em0Var.b;
                    boolean z2 = (oicVar2 instanceof vic) && ((vic) oicVar2).collapsed;
                    if (spannableStringBuilder.length() > 0) {
                        d39.d(spannableStringBuilder, 0, spannableStringBuilder.length(), z2);
                    }
                    arrayList2.add(spannableStringBuilder);
                } else {
                    arrayList2.add(e(em0Var, z));
                }
                i++;
            } else {
                long longValue = ((Long) em0Var.k.get(0)).longValue();
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                int i2 = i;
                while (i2 < arrayList.size() && !((em0) arrayList.get(i2)).k.isEmpty() && ((Long) ((em0) arrayList.get(i2)).k.get(0)).longValue() == longValue) {
                    if (i2 > i) {
                        spannableStringBuilder2.append('\n');
                    }
                    spannableStringBuilder2.append((CharSequence) e((em0) arrayList.get(i2), z));
                    i2++;
                }
                if (spannableStringBuilder2.length() > 0) {
                    d39.d(spannableStringBuilder2, 0, spannableStringBuilder2.length(), false);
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
        gqg.o(spannableStringBuilder, 0, length, 65536, false, null);
        gqg.o(spannableStringBuilder, 0, length, TLObject.FLAG_14, false, null);
        gqg.o(spannableStringBuilder, 0, length, 32768, false, null);
        for (nn6 nn6Var : (nn6[]) spannableStringBuilder.getSpans(0, length, nn6.class)) {
            spannableStringBuilder.removeSpan(nn6Var);
        }
        return spannableStringBuilder;
    }
}
