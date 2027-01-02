// default package

import android.graphics.Paint;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class gqg {
    public static final int[] a = {1, 2, 16, 8, 4, 256, TLObject.FLAG_14, 32768, 65536};

    public static void a(SpannableStringBuilder spannableStringBuilder, qrc qrcVar, int i, oic oicVar, boolean z) {
        String str;
        if (qrcVar == null || (qrcVar instanceof fsc)) {
            return;
        }
        int i2 = 0;
        if (qrcVar instanceof asc) {
            ArrayList<qrc> arrayList = ((asc) qrcVar).texts;
            int size = arrayList.size();
            while (i2 < size) {
                qrc qrcVar2 = arrayList.get(i2);
                i2++;
                a(spannableStringBuilder, qrcVar2, i, oicVar, z);
            }
            return;
        }
        if (qrcVar instanceof dsc) {
            dsc dscVar = (dsc) qrcVar;
            boolean j = j(dscVar.new_text);
            boolean j2 = j(dscVar.old_text);
            int length = spannableStringBuilder.length();
            if (j) {
                a(spannableStringBuilder, dscVar.old_text, i, oicVar, z);
                if (spannableStringBuilder.length() > length) {
                    ute uteVar = new ute();
                    uteVar.a = TLObject.FLAG_13;
                    spannableStringBuilder.setSpan(new vte(uteVar, 0), length, spannableStringBuilder.length(), 33);
                    return;
                }
                return;
            }
            a(spannableStringBuilder, dscVar.new_text, i, oicVar, z);
            if (!j2) {
                if (spannableStringBuilder.length() > length) {
                    spannableStringBuilder.setSpan(new goa(), length, spannableStringBuilder.length(), 33);
                    return;
                }
                return;
            } else {
                if (spannableStringBuilder.length() > length) {
                    ute uteVar2 = new ute();
                    uteVar2.a = TLObject.FLAG_12;
                    spannableStringBuilder.setSpan(new vte(uteVar2, 0), length, spannableStringBuilder.length(), 33);
                    return;
                }
                return;
            }
        }
        if (qrcVar instanceof psc) {
            b(spannableStringBuilder, ((psc) qrcVar).text_plain, i, oicVar);
            return;
        }
        if (qrcVar instanceof bsc) {
            bsc bscVar = (bsc) qrcVar;
            String str2 = bscVar.alt;
            CharSequence charSequence = (str2 == null || str2.isEmpty()) ? "😀" : bscVar.alt;
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append(charSequence);
            pn pnVar = new pn(bscVar.document_id, (Paint.FontMetricsInt) null);
            pnVar.cacheType = en.f();
            spannableStringBuilder.setSpan(pnVar, length2, spannableStringBuilder.length(), 33);
            if (i != 0) {
                spannableStringBuilder.setSpan(p(i, oicVar), length2, spannableStringBuilder.length(), 33);
                return;
            }
            return;
        }
        if (qrcVar instanceof wsc) {
            wsc wscVar = (wsc) qrcVar;
            int length3 = spannableStringBuilder.length();
            a(spannableStringBuilder, wscVar.text, i, oicVar, z);
            if (spannableStringBuilder.length() <= length3 || (str = wscVar.url) == null) {
                return;
            }
            spannableStringBuilder.setSpan(k(str), length3, spannableStringBuilder.length(), 33);
            return;
        }
        if (qrcVar instanceof csc) {
            csc cscVar = (csc) qrcVar;
            int length4 = spannableStringBuilder.length();
            a(spannableStringBuilder, cscVar.text, i, oicVar, z);
            if (spannableStringBuilder.length() > length4) {
                String charSequence2 = spannableStringBuilder.subSequence(length4, spannableStringBuilder.length()).toString();
                kdc kdcVar = new kdc();
                kdcVar.date = cscVar.date;
                ici.a(kdcVar, cscVar.flags);
                ute uteVar3 = new ute();
                uteVar3.a |= 128;
                spannableStringBuilder.setSpan(new zo4(charSequence2, uteVar3, kdcVar), length4, spannableStringBuilder.length(), 33);
                return;
            }
            return;
        }
        if (qrcVar instanceof lsc) {
            lsc lscVar = (lsc) qrcVar;
            int length5 = spannableStringBuilder.length();
            spannableStringBuilder.append(" ");
            Object a2 = nn6.a(lscVar.source, eve.v0(null, eve.A6, false), pm.M(yda.S0 + 4));
            if (a2 != null) {
                spannableStringBuilder.setSpan(a2, length5, spannableStringBuilder.length(), 33);
            } else {
                int length6 = spannableStringBuilder.length();
                CharSequence charSequence3 = lscVar.source;
                if (charSequence3 == null) {
                    charSequence3 = "";
                }
                spannableStringBuilder.replace(length5, length6, charSequence3);
            }
            if (spannableStringBuilder.length() <= length5 || i == 0) {
                return;
            }
            spannableStringBuilder.setSpan(p(i, oicVar), length5, spannableStringBuilder.length(), 33);
            return;
        }
        if (qrcVar instanceof yrc) {
            yrc yrcVar = (yrc) qrcVar;
            int length7 = spannableStringBuilder.length();
            a(spannableStringBuilder, yrcVar.text, i, oicVar, z);
            if (z && spannableStringBuilder.length() > length7 && zi9.c(yrcVar.type)) {
                spannableStringBuilder.setSpan(new zi9(yrcVar), length7, spannableStringBuilder.length(), 33);
                return;
            }
            return;
        }
        if (qrcVar instanceof wrc) {
            i2 = 1;
        } else if (qrcVar instanceof jsc) {
            i2 = 2;
        } else if (qrcVar instanceof vsc) {
            i2 = 16;
        } else if (qrcVar instanceof rsc) {
            i2 = 8;
        } else if (qrcVar instanceof gsc) {
            i2 = 4;
        } else if (qrcVar instanceof qsc) {
            i2 = 256;
        } else if (qrcVar instanceof ssc) {
            i2 = TLObject.FLAG_14;
        } else if (qrcVar instanceof tsc) {
            i2 = 32768;
        } else if (qrcVar instanceof ksc) {
            i2 = 65536;
        }
        if (i2 != 0) {
            a(spannableStringBuilder, qrcVar.text, i | i2, oicVar, z);
        } else {
            b(spannableStringBuilder, l(qrcVar), i, oicVar);
        }
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, String str, int i, oic oicVar) {
        if (str == null || str.isEmpty()) {
            return;
        }
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str);
        if (i != 0) {
            spannableStringBuilder.setSpan(p(i, oicVar), length, spannableStringBuilder.length(), 33);
        }
    }

    public static void c(Spannable spannable, int i, int i2, int i3, oic oicVar) {
        if (i >= i2 || i3 == 0) {
            return;
        }
        spannable.setSpan(p(i3, oicVar), i, i2, 33);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0087, code lost:
    
        r3 = r3 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int d(CharSequence charSequence) {
        int i;
        if (!(charSequence instanceof Spanned) || charSequence.length() == 0) {
            return 0;
        }
        Spanned spanned = (Spanned) charSequence;
        ArrayList arrayList = new ArrayList();
        pn[] pnVarArr = (pn[]) spanned.getSpans(0, charSequence.length(), pn.class);
        for (pn pnVar : pnVarArr) {
            arrayList.add(pnVar);
        }
        for (iw3 iw3Var : (iw3[]) spanned.getSpans(0, charSequence.length(), iw3.class)) {
            int spanStart = spanned.getSpanStart(iw3Var);
            int spanEnd = spanned.getSpanEnd(iw3Var);
            int length = pnVarArr.length;
            while (true) {
                if (i >= length) {
                    arrayList.add(iw3Var);
                    break;
                }
                pn pnVar2 = pnVarArr[i];
                i = (spanned.getSpanStart(pnVar2) == spanStart && spanned.getSpanEnd(pnVar2) == spanEnd) ? 0 : i + 1;
            }
        }
        if (arrayList.isEmpty()) {
            return 0;
        }
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                if (spanned.getSpanStart(obj) > i2 || spanned.getSpanEnd(obj) <= i2) {
                }
            }
            return 0;
        }
        return arrayList.size();
    }

    public static int e(Spanned spanned, int i, int i2) {
        vte[] vteVarArr = (vte[]) spanned.getSpans(i, i2, vte.class);
        int i3 = 0;
        for (vte vteVar : vteVarArr) {
            int i4 = vteVar.b.a;
            if ((i4 & 512) != 0) {
                i4 |= 256;
            }
            i3 |= i4;
        }
        return i3 & 114975;
    }

    public static qrc f(CharSequence charSequence) {
        int length = charSequence == null ? 0 : charSequence.length();
        if (length == 0) {
            return new fsc();
        }
        if (!(charSequence instanceof Spanned)) {
            String charSequence2 = charSequence.toString();
            psc pscVar = new psc();
            pscVar.text_plain = charSequence2;
            return pscVar;
        }
        Spanned spanned = (Spanned) charSequence;
        ArrayList<qrc> arrayList = new ArrayList<>();
        xl9 xl9Var = null;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int nextSpanTransition = spanned.nextSpanTransition(i, length, CharacterStyle.class);
            xl9 xl9Var2 = new xl9();
            xl9Var2.a = e(spanned, i, nextSpanTransition);
            if (((cff[]) spanned.getSpans(i, nextSpanTransition, cff.class)).length > 0) {
                xl9Var2.a |= 4;
            }
            fff[] fffVarArr = (fff[]) spanned.getSpans(i, nextSpanTransition, fff.class);
            if (fffVarArr.length > 0) {
                xl9Var2.c = fffVarArr[0].getURL();
            }
            zo4[] zo4VarArr = (zo4[]) spanned.getSpans(i, nextSpanTransition, zo4.class);
            if (zo4VarArr.length > 0) {
                xl9Var2.e = zo4VarArr[0];
            }
            pn[] pnVarArr = (pn[]) spanned.getSpans(i, nextSpanTransition, pn.class);
            if (pnVarArr.length > 0) {
                xl9Var2.b = pnVarArr[0].getDocumentId();
            }
            nn6[] nn6VarArr = (nn6[]) spanned.getSpans(i, nextSpanTransition, nn6.class);
            if (nn6VarArr.length > 0) {
                xl9Var2.d = nn6VarArr[0].a;
            }
            zi9[] zi9VarArr = (zi9[]) spanned.getSpans(i, nextSpanTransition, zi9.class);
            if (zi9VarArr.length > 0) {
                xl9Var2.f = zi9VarArr[0];
            }
            if (xl9Var != null) {
                zi9 zi9Var = (zi9) xl9Var.f;
                zi9 zi9Var2 = (zi9) xl9Var2.f;
                if (zi9Var == null) {
                    if (zi9Var2 == null && xl9Var.b == 0 && xl9Var2.b == 0 && ((String) xl9Var.d) == null && ((String) xl9Var2.d) == null && xl9Var.a == xl9Var2.a) {
                        String str = (String) xl9Var.c;
                        String str2 = (String) xl9Var2.c;
                        if (str != null ? str.equals(str2) : str2 == null) {
                            if (((zo4) xl9Var.e) == ((zo4) xl9Var2.e)) {
                                i = nextSpanTransition;
                            }
                        }
                    }
                    arrayList.add(s(charSequence.subSequence(i2, i).toString(), xl9Var));
                    i2 = i;
                } else {
                    if (zi9Var == zi9Var2) {
                        i = nextSpanTransition;
                    }
                    arrayList.add(s(charSequence.subSequence(i2, i).toString(), xl9Var));
                    i2 = i;
                }
            }
            xl9Var = xl9Var2;
            i = nextSpanTransition;
        }
        String charSequence3 = charSequence.subSequence(i2, length).toString();
        if (xl9Var == null) {
            xl9Var = new xl9();
        }
        arrayList.add(s(charSequence3, xl9Var));
        if (arrayList.size() == 1) {
            return arrayList.get(0);
        }
        asc ascVar = new asc();
        ascVar.texts = arrayList;
        return ascVar;
    }

    public static boolean g(Editable editable, int i, int i2) {
        int length = editable == null ? 0 : editable.length();
        int max = Math.max(0, Math.min(i, length));
        int max2 = Math.max(0, Math.min(i2, length));
        if (max < max2 && qm8.B(editable)) {
            while (max < max2) {
                int nextSpanTransition = editable.nextSpanTransition(max, max2, zo4.class);
                if (((zo4[]) editable.getSpans(max, nextSpanTransition, zo4.class)).length != 0) {
                    max = nextSpanTransition;
                }
            }
            return true;
        }
        return false;
    }

    public static boolean h(Editable editable, int i, int i2) {
        int length = editable == null ? 0 : editable.length();
        int max = Math.max(0, Math.min(i, length));
        int max2 = Math.max(0, Math.min(i2, length));
        if (max < max2 && qm8.B(editable)) {
            while (max < max2) {
                int nextSpanTransition = editable.nextSpanTransition(max, max2, fff.class);
                if (((fff[]) editable.getSpans(max, nextSpanTransition, fff.class)).length != 0) {
                    max = nextSpanTransition;
                }
            }
            return true;
        }
        return false;
    }

    public static boolean i(int i, int i2, int i3, CharSequence charSequence) {
        int length = charSequence == null ? 0 : charSequence.length();
        int max = Math.max(0, Math.min(i, length));
        int max2 = Math.max(0, Math.min(i2, length));
        if (max >= max2 || !(charSequence instanceof Spanned)) {
            return false;
        }
        Spanned spanned = (Spanned) charSequence;
        while (max < max2) {
            int nextSpanTransition = spanned.nextSpanTransition(max, max2, vte.class);
            if ((e(spanned, max, nextSpanTransition) & i3) == 0) {
                return false;
            }
            max = nextSpanTransition;
        }
        return true;
    }

    public static boolean j(qrc qrcVar) {
        if (qrcVar == null || (qrcVar instanceof fsc)) {
            return true;
        }
        if (qrcVar instanceof psc) {
            String str = ((psc) qrcVar).text_plain;
            return str == null || str.isEmpty();
        }
        if (qrcVar instanceof bsc) {
            return false;
        }
        if (qrcVar instanceof lsc) {
            String str2 = ((lsc) qrcVar).source;
            return str2 == null || str2.isEmpty();
        }
        if (!(qrcVar instanceof asc)) {
            if (!(qrcVar instanceof dsc)) {
                return j(qrcVar.text);
            }
            dsc dscVar = (dsc) qrcVar;
            return j(dscVar.new_text) && j(dscVar.old_text);
        }
        ArrayList<qrc> arrayList = ((asc) qrcVar).texts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            qrc qrcVar2 = arrayList.get(i);
            i++;
            if (!j(qrcVar2)) {
                return false;
            }
        }
        return true;
    }

    public static fff k(String str) {
        ute uteVar = new ute();
        uteVar.a = 1024;
        return new fff(str, uteVar);
    }

    public static String l(qrc qrcVar) {
        if (qrcVar == null || (qrcVar instanceof fsc)) {
            return "";
        }
        if (qrcVar instanceof psc) {
            String str = ((psc) qrcVar).text_plain;
            return str == null ? "" : str;
        }
        if (qrcVar instanceof bsc) {
            String str2 = ((bsc) qrcVar).alt;
            return str2 == null ? "" : str2;
        }
        if (qrcVar instanceof lsc) {
            return " ";
        }
        if (!(qrcVar instanceof asc)) {
            if (!(qrcVar instanceof dsc)) {
                return l(qrcVar.text);
            }
            dsc dscVar = (dsc) qrcVar;
            return j(dscVar.new_text) ? l(dscVar.old_text) : l(dscVar.new_text);
        }
        StringBuilder sb = new StringBuilder();
        ArrayList<qrc> arrayList = ((asc) qrcVar).texts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            qrc qrcVar2 = arrayList.get(i);
            i++;
            sb.append(l(qrcVar2));
        }
        return sb.toString();
    }

    public static void m(Editable editable, int i, int i2) {
        int length = editable.length();
        int max = Math.max(0, Math.min(i, length));
        int max2 = Math.max(0, Math.min(i2, length));
        if (max < max2) {
            for (zo4 zo4Var : (zo4[]) editable.getSpans(max, max2, zo4.class)) {
                editable.removeSpan(zo4Var);
            }
        }
    }

    public static void n(Editable editable, int i, int i2) {
        int length = editable.length();
        int max = Math.max(0, Math.min(i, length));
        int max2 = Math.max(0, Math.min(i2, length));
        if (max < max2) {
            for (fff fffVar : (fff[]) editable.getSpans(max, max2, fff.class)) {
                int spanStart = editable.getSpanStart(fffVar);
                int spanEnd = editable.getSpanEnd(fffVar);
                editable.removeSpan(fffVar);
                if (spanStart < max) {
                    editable.setSpan(k(fffVar.getURL()), spanStart, max, 33);
                }
                if (spanEnd > max2) {
                    editable.setSpan(k(fffVar.getURL()), max2, spanEnd, 33);
                }
            }
        }
    }

    public static void o(Spannable spannable, int i, int i2, int i3, boolean z, oic oicVar) {
        int length = spannable.length();
        int max = Math.max(0, Math.min(i, length));
        int max2 = Math.max(0, Math.min(i2, length));
        if (max < max2) {
            for (vte vteVar : (vte[]) spannable.getSpans(max, max2, vte.class)) {
                int spanStart = spannable.getSpanStart(vteVar);
                int spanEnd = spannable.getSpanEnd(vteVar);
                int i4 = vteVar.b.a;
                spannable.removeSpan(vteVar);
                c(spannable, spanStart, max, i4, oicVar);
                c(spannable, max2, spanEnd, i4, oicVar);
                c(spannable, Math.max(spanStart, max), Math.min(spanEnd, max2), z ? i4 | i3 : i4 & (~i3), oicVar);
            }
            if (z) {
                while (max < max2) {
                    int nextSpanTransition = spannable.nextSpanTransition(max, max2, vte.class);
                    if (e(spannable, max, nextSpanTransition) == 0) {
                        c(spannable, max, nextSpanTransition, i3, oicVar);
                    }
                    max = nextSpanTransition;
                }
            }
        }
    }

    public static vte p(int i, oic oicVar) {
        ute uteVar = new ute();
        uteVar.a = i;
        uteVar.e = (oicVar instanceof mkc) || (oicVar instanceof ikc) || (oicVar instanceof njc) || (oicVar instanceof ojc) || (oicVar instanceof pjc) || (oicVar instanceof qjc) || (oicVar instanceof rjc) || (oicVar instanceof sjc) || (oicVar instanceof tjc);
        return new vte(uteVar, 0);
    }

    public static int q(int i, int i2, CharSequence charSequence) {
        int i3 = 0;
        for (int i4 = 0; i4 < 9; i4++) {
            int i5 = a[i4];
            if (i(i, i2, i5, charSequence)) {
                i3 |= i5;
            }
        }
        return i3;
    }

    public static SpannableStringBuilder r(qrc qrcVar, oic oicVar, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        a(spannableStringBuilder, qrcVar, 0, oicVar, z);
        return spannableStringBuilder;
    }

    public static qrc s(String str, xl9 xl9Var) {
        qrc qrcVar;
        zi9 zi9Var = (zi9) xl9Var.f;
        if (zi9Var != null) {
            return zi9Var.a;
        }
        if (((String) xl9Var.d) != null) {
            lsc lscVar = new lsc();
            lscVar.source = (String) xl9Var.d;
            return lscVar;
        }
        long j = xl9Var.b;
        if (j != 0) {
            bsc bscVar = new bsc();
            bscVar.document_id = j;
            if (str == null) {
                str = "";
            }
            bscVar.alt = str;
            qrcVar = bscVar;
        } else {
            psc pscVar = new psc();
            pscVar.text_plain = str;
            qrcVar = pscVar;
        }
        int i = xl9Var.a;
        qrc qrcVar2 = qrcVar;
        if ((i & 1) != 0) {
            qrc wrcVar = new wrc();
            wrcVar.text = qrcVar;
            qrcVar2 = wrcVar;
        }
        qrc qrcVar3 = qrcVar2;
        if ((i & 2) != 0) {
            qrc jscVar = new jsc();
            jscVar.text = qrcVar2;
            qrcVar3 = jscVar;
        }
        qrc qrcVar4 = qrcVar3;
        if ((i & 16) != 0) {
            qrc vscVar = new vsc();
            vscVar.text = qrcVar3;
            qrcVar4 = vscVar;
        }
        qrc qrcVar5 = qrcVar4;
        if ((i & 8) != 0) {
            qrc rscVar = new rsc();
            rscVar.text = qrcVar4;
            qrcVar5 = rscVar;
        }
        qrc qrcVar6 = qrcVar5;
        if ((i & 4) != 0) {
            qrc gscVar = new gsc();
            gscVar.text = qrcVar5;
            qrcVar6 = gscVar;
        }
        qrc qrcVar7 = qrcVar6;
        if ((i & 256) != 0) {
            qrc qscVar = new qsc();
            qscVar.text = qrcVar6;
            qrcVar7 = qscVar;
        }
        qrc qrcVar8 = qrcVar7;
        if ((i & TLObject.FLAG_14) != 0) {
            qrc sscVar = new ssc();
            sscVar.text = qrcVar7;
            qrcVar8 = sscVar;
        }
        qrc qrcVar9 = qrcVar8;
        if ((32768 & i) != 0) {
            qrc tscVar = new tsc();
            tscVar.text = qrcVar8;
            qrcVar9 = tscVar;
        }
        qrc qrcVar10 = qrcVar9;
        if ((i & 65536) != 0) {
            qrc kscVar = new ksc();
            kscVar.text = qrcVar9;
            qrcVar10 = kscVar;
        }
        qrc qrcVar11 = qrcVar10;
        if (((String) xl9Var.c) != null) {
            wsc wscVar = new wsc();
            wscVar.text = qrcVar10;
            wscVar.url = (String) xl9Var.c;
            qrcVar11 = wscVar;
        }
        zo4 zo4Var = (zo4) xl9Var.e;
        if (zo4Var == null) {
            return qrcVar11;
        }
        kdc kdcVar = zo4Var.b;
        csc cscVar = new csc();
        cscVar.text = qrcVar11;
        cscVar.flags = kdcVar.flags;
        cscVar.relative = kdcVar.relative;
        cscVar.short_time = kdcVar.short_time;
        cscVar.long_time = kdcVar.long_time;
        cscVar.short_date = kdcVar.short_date;
        cscVar.long_date = kdcVar.long_date;
        cscVar.day_of_week = kdcVar.day_of_week;
        cscVar.date = kdcVar.date;
        return cscVar;
    }
}
