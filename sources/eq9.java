// default package

import android.graphics.Paint;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class eq9 {
    public static final int[] a = {1, 2, 16, 8, 4, 256, TLObject.FLAG_14, 32768, 65536};

    public static void a(SpannableStringBuilder spannableStringBuilder, urc urcVar, int i, wjc wjcVar, boolean z) {
        String str;
        if (urcVar == null || (urcVar instanceof isc)) {
            return;
        }
        int i2 = 0;
        if (urcVar instanceof dsc) {
            ArrayList<urc> arrayList = ((dsc) urcVar).texts;
            int size = arrayList.size();
            while (i2 < size) {
                urc urcVar2 = arrayList.get(i2);
                i2++;
                a(spannableStringBuilder, urcVar2, i, wjcVar, z);
            }
            return;
        }
        if (urcVar instanceof gsc) {
            gsc gscVar = (gsc) urcVar;
            boolean j = j(gscVar.new_text);
            boolean j2 = j(gscVar.old_text);
            int length = spannableStringBuilder.length();
            if (j) {
                a(spannableStringBuilder, gscVar.old_text, i, wjcVar, z);
                if (spannableStringBuilder.length() > length) {
                    qte qteVar = new qte();
                    qteVar.a = TLObject.FLAG_13;
                    spannableStringBuilder.setSpan(new rte(qteVar, 0), length, spannableStringBuilder.length(), 33);
                    return;
                }
                return;
            }
            a(spannableStringBuilder, gscVar.new_text, i, wjcVar, z);
            if (!j2) {
                if (spannableStringBuilder.length() > length) {
                    spannableStringBuilder.setSpan(new cta(), length, spannableStringBuilder.length(), 33);
                    return;
                }
                return;
            } else {
                if (spannableStringBuilder.length() > length) {
                    qte qteVar2 = new qte();
                    qteVar2.a = TLObject.FLAG_12;
                    spannableStringBuilder.setSpan(new rte(qteVar2, 0), length, spannableStringBuilder.length(), 33);
                    return;
                }
                return;
            }
        }
        if (urcVar instanceof ssc) {
            b(spannableStringBuilder, ((ssc) urcVar).text_plain, i, wjcVar);
            return;
        }
        if (urcVar instanceof esc) {
            esc escVar = (esc) urcVar;
            String str2 = escVar.alt;
            CharSequence charSequence = (str2 == null || str2.isEmpty()) ? "😀" : escVar.alt;
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append(charSequence);
            pn pnVar = new pn(escVar.document_id, (Paint.FontMetricsInt) null);
            pnVar.cacheType = en.f();
            spannableStringBuilder.setSpan(pnVar, length2, spannableStringBuilder.length(), 33);
            if (i != 0) {
                spannableStringBuilder.setSpan(p(i, wjcVar), length2, spannableStringBuilder.length(), 33);
                return;
            }
            return;
        }
        if (urcVar instanceof zsc) {
            zsc zscVar = (zsc) urcVar;
            int length3 = spannableStringBuilder.length();
            a(spannableStringBuilder, zscVar.text, i, wjcVar, z);
            if (spannableStringBuilder.length() <= length3 || (str = zscVar.url) == null) {
                return;
            }
            spannableStringBuilder.setSpan(k(str), length3, spannableStringBuilder.length(), 33);
            return;
        }
        if (urcVar instanceof fsc) {
            fsc fscVar = (fsc) urcVar;
            int length4 = spannableStringBuilder.length();
            a(spannableStringBuilder, fscVar.text, i, wjcVar, z);
            if (spannableStringBuilder.length() > length4) {
                String charSequence2 = spannableStringBuilder.subSequence(length4, spannableStringBuilder.length()).toString();
                sec secVar = new sec();
                secVar.date = fscVar.date;
                mbi.a(secVar, fscVar.flags);
                qte qteVar3 = new qte();
                qteVar3.a |= 128;
                spannableStringBuilder.setSpan(new tq4(charSequence2, qteVar3, secVar), length4, spannableStringBuilder.length(), 33);
                return;
            }
            return;
        }
        if (urcVar instanceof osc) {
            osc oscVar = (osc) urcVar;
            int length5 = spannableStringBuilder.length();
            spannableStringBuilder.append(" ");
            Object a2 = tp6.a(oscVar.source, ave.v0(null, ave.A6, false), pm.M(oia.S0 + 4));
            if (a2 != null) {
                spannableStringBuilder.setSpan(a2, length5, spannableStringBuilder.length(), 33);
            } else {
                int length6 = spannableStringBuilder.length();
                CharSequence charSequence3 = oscVar.source;
                if (charSequence3 == null) {
                    charSequence3 = "";
                }
                spannableStringBuilder.replace(length5, length6, charSequence3);
            }
            if (spannableStringBuilder.length() <= length5 || i == 0) {
                return;
            }
            spannableStringBuilder.setSpan(p(i, wjcVar), length5, spannableStringBuilder.length(), 33);
            return;
        }
        if (urcVar instanceof TL_iv.textButton) {
            TL_iv.textButton textbutton = (TL_iv.textButton) urcVar;
            int length7 = spannableStringBuilder.length();
            a(spannableStringBuilder, textbutton.text, i, wjcVar, z);
            if (z && spannableStringBuilder.length() > length7 && cn9.c(textbutton.type)) {
                spannableStringBuilder.setSpan(new cn9(textbutton), length7, spannableStringBuilder.length(), 33);
                return;
            }
            return;
        }
        if (urcVar instanceof asc) {
            i2 = 1;
        } else if (urcVar instanceof msc) {
            i2 = 2;
        } else if (urcVar instanceof ysc) {
            i2 = 16;
        } else if (urcVar instanceof usc) {
            i2 = 8;
        } else if (urcVar instanceof jsc) {
            i2 = 4;
        } else if (urcVar instanceof tsc) {
            i2 = 256;
        } else if (urcVar instanceof vsc) {
            i2 = TLObject.FLAG_14;
        } else if (urcVar instanceof wsc) {
            i2 = 32768;
        } else if (urcVar instanceof nsc) {
            i2 = 65536;
        }
        if (i2 != 0) {
            a(spannableStringBuilder, urcVar.text, i | i2, wjcVar, z);
        } else {
            b(spannableStringBuilder, l(urcVar), i, wjcVar);
        }
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, String str, int i, wjc wjcVar) {
        if (str == null || str.isEmpty()) {
            return;
        }
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str);
        if (i != 0) {
            spannableStringBuilder.setSpan(p(i, wjcVar), length, spannableStringBuilder.length(), 33);
        }
    }

    public static void c(Spannable spannable, int i, int i2, int i3, wjc wjcVar) {
        if (i >= i2 || i3 == 0) {
            return;
        }
        spannable.setSpan(p(i3, wjcVar), i, i2, 33);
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
        for (tx3 tx3Var : (tx3[]) spanned.getSpans(0, charSequence.length(), tx3.class)) {
            int spanStart = spanned.getSpanStart(tx3Var);
            int spanEnd = spanned.getSpanEnd(tx3Var);
            int length = pnVarArr.length;
            while (true) {
                if (i >= length) {
                    arrayList.add(tx3Var);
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
        rte[] rteVarArr = (rte[]) spanned.getSpans(i, i2, rte.class);
        int i3 = 0;
        for (rte rteVar : rteVarArr) {
            int i4 = rteVar.b.a;
            if ((i4 & 512) != 0) {
                i4 |= 256;
            }
            i3 |= i4;
        }
        return i3 & 114975;
    }

    public static urc f(CharSequence charSequence) {
        int length = charSequence == null ? 0 : charSequence.length();
        if (length == 0) {
            return new isc();
        }
        if (!(charSequence instanceof Spanned)) {
            String charSequence2 = charSequence.toString();
            ssc sscVar = new ssc();
            sscVar.text_plain = charSequence2;
            return sscVar;
        }
        Spanned spanned = (Spanned) charSequence;
        ArrayList<urc> arrayList = new ArrayList<>();
        dq9 dq9Var = null;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int nextSpanTransition = spanned.nextSpanTransition(i, length, CharacterStyle.class);
            dq9 dq9Var2 = new dq9();
            dq9Var2.a = e(spanned, i, nextSpanTransition);
            if (((dff[]) spanned.getSpans(i, nextSpanTransition, dff.class)).length > 0) {
                dq9Var2.a |= 4;
            }
            gff[] gffVarArr = (gff[]) spanned.getSpans(i, nextSpanTransition, gff.class);
            if (gffVarArr.length > 0) {
                dq9Var2.c = gffVarArr[0].getURL();
            }
            tq4[] tq4VarArr = (tq4[]) spanned.getSpans(i, nextSpanTransition, tq4.class);
            if (tq4VarArr.length > 0) {
                dq9Var2.e = tq4VarArr[0];
            }
            pn[] pnVarArr = (pn[]) spanned.getSpans(i, nextSpanTransition, pn.class);
            if (pnVarArr.length > 0) {
                dq9Var2.b = pnVarArr[0].getDocumentId();
            }
            tp6[] tp6VarArr = (tp6[]) spanned.getSpans(i, nextSpanTransition, tp6.class);
            if (tp6VarArr.length > 0) {
                dq9Var2.d = tp6VarArr[0].a;
            }
            cn9[] cn9VarArr = (cn9[]) spanned.getSpans(i, nextSpanTransition, cn9.class);
            if (cn9VarArr.length > 0) {
                dq9Var2.f = cn9VarArr[0];
            }
            if (dq9Var != null) {
                cn9 cn9Var = (cn9) dq9Var.f;
                cn9 cn9Var2 = (cn9) dq9Var2.f;
                if (cn9Var == null) {
                    if (cn9Var2 == null && dq9Var.b == 0 && dq9Var2.b == 0 && ((String) dq9Var.d) == null && ((String) dq9Var2.d) == null && dq9Var.a == dq9Var2.a) {
                        String str = (String) dq9Var.c;
                        String str2 = (String) dq9Var2.c;
                        if (str != null ? str.equals(str2) : str2 == null) {
                            if (((tq4) dq9Var.e) == ((tq4) dq9Var2.e)) {
                                i = nextSpanTransition;
                            }
                        }
                    }
                    arrayList.add(s(charSequence.subSequence(i2, i).toString(), dq9Var));
                    i2 = i;
                } else {
                    if (cn9Var == cn9Var2) {
                        i = nextSpanTransition;
                    }
                    arrayList.add(s(charSequence.subSequence(i2, i).toString(), dq9Var));
                    i2 = i;
                }
            }
            dq9Var = dq9Var2;
            i = nextSpanTransition;
        }
        String charSequence3 = charSequence.subSequence(i2, length).toString();
        if (dq9Var == null) {
            dq9Var = new dq9();
        }
        arrayList.add(s(charSequence3, dq9Var));
        if (arrayList.size() == 1) {
            return arrayList.get(0);
        }
        dsc dscVar = new dsc();
        dscVar.texts = arrayList;
        return dscVar;
    }

    public static boolean g(Editable editable, int i, int i2) {
        int length = editable == null ? 0 : editable.length();
        int max = Math.max(0, Math.min(i, length));
        int max2 = Math.max(0, Math.min(i2, length));
        if (max < max2 && qp8.B(editable)) {
            while (max < max2) {
                int nextSpanTransition = editable.nextSpanTransition(max, max2, tq4.class);
                if (((tq4[]) editable.getSpans(max, nextSpanTransition, tq4.class)).length != 0) {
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
        if (max < max2 && qp8.B(editable)) {
            while (max < max2) {
                int nextSpanTransition = editable.nextSpanTransition(max, max2, gff.class);
                if (((gff[]) editable.getSpans(max, nextSpanTransition, gff.class)).length != 0) {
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
            int nextSpanTransition = spanned.nextSpanTransition(max, max2, rte.class);
            if ((e(spanned, max, nextSpanTransition) & i3) == 0) {
                return false;
            }
            max = nextSpanTransition;
        }
        return true;
    }

    public static boolean j(urc urcVar) {
        if (urcVar == null || (urcVar instanceof isc)) {
            return true;
        }
        if (urcVar instanceof ssc) {
            String str = ((ssc) urcVar).text_plain;
            return str == null || str.isEmpty();
        }
        if (urcVar instanceof esc) {
            return false;
        }
        if (urcVar instanceof osc) {
            String str2 = ((osc) urcVar).source;
            return str2 == null || str2.isEmpty();
        }
        if (!(urcVar instanceof dsc)) {
            if (!(urcVar instanceof gsc)) {
                return j(urcVar.text);
            }
            gsc gscVar = (gsc) urcVar;
            return j(gscVar.new_text) && j(gscVar.old_text);
        }
        ArrayList<urc> arrayList = ((dsc) urcVar).texts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            urc urcVar2 = arrayList.get(i);
            i++;
            if (!j(urcVar2)) {
                return false;
            }
        }
        return true;
    }

    public static gff k(String str) {
        qte qteVar = new qte();
        qteVar.a = 1024;
        return new gff(str, qteVar);
    }

    public static String l(urc urcVar) {
        if (urcVar == null || (urcVar instanceof isc)) {
            return "";
        }
        if (urcVar instanceof ssc) {
            String str = ((ssc) urcVar).text_plain;
            return str == null ? "" : str;
        }
        if (urcVar instanceof esc) {
            String str2 = ((esc) urcVar).alt;
            return str2 == null ? "" : str2;
        }
        if (urcVar instanceof osc) {
            return " ";
        }
        if (!(urcVar instanceof dsc)) {
            if (!(urcVar instanceof gsc)) {
                return l(urcVar.text);
            }
            gsc gscVar = (gsc) urcVar;
            return j(gscVar.new_text) ? l(gscVar.old_text) : l(gscVar.new_text);
        }
        StringBuilder sb = new StringBuilder();
        ArrayList<urc> arrayList = ((dsc) urcVar).texts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            urc urcVar2 = arrayList.get(i);
            i++;
            sb.append(l(urcVar2));
        }
        return sb.toString();
    }

    public static void m(Editable editable, int i, int i2) {
        int length = editable.length();
        int max = Math.max(0, Math.min(i, length));
        int max2 = Math.max(0, Math.min(i2, length));
        if (max < max2) {
            for (tq4 tq4Var : (tq4[]) editable.getSpans(max, max2, tq4.class)) {
                editable.removeSpan(tq4Var);
            }
        }
    }

    public static void n(Editable editable, int i, int i2) {
        int length = editable.length();
        int max = Math.max(0, Math.min(i, length));
        int max2 = Math.max(0, Math.min(i2, length));
        if (max < max2) {
            for (gff gffVar : (gff[]) editable.getSpans(max, max2, gff.class)) {
                int spanStart = editable.getSpanStart(gffVar);
                int spanEnd = editable.getSpanEnd(gffVar);
                editable.removeSpan(gffVar);
                if (spanStart < max) {
                    editable.setSpan(k(gffVar.getURL()), spanStart, max, 33);
                }
                if (spanEnd > max2) {
                    editable.setSpan(k(gffVar.getURL()), max2, spanEnd, 33);
                }
            }
        }
    }

    public static void o(Spannable spannable, int i, int i2, int i3, boolean z, wjc wjcVar) {
        int length = spannable.length();
        int max = Math.max(0, Math.min(i, length));
        int max2 = Math.max(0, Math.min(i2, length));
        if (max < max2) {
            for (rte rteVar : (rte[]) spannable.getSpans(max, max2, rte.class)) {
                int spanStart = spannable.getSpanStart(rteVar);
                int spanEnd = spannable.getSpanEnd(rteVar);
                int i4 = rteVar.b.a;
                spannable.removeSpan(rteVar);
                c(spannable, spanStart, max, i4, wjcVar);
                c(spannable, max2, spanEnd, i4, wjcVar);
                c(spannable, Math.max(spanStart, max), Math.min(spanEnd, max2), z ? i4 | i3 : i4 & (~i3), wjcVar);
            }
            if (z) {
                while (max < max2) {
                    int nextSpanTransition = spannable.nextSpanTransition(max, max2, rte.class);
                    if (e(spannable, max, nextSpanTransition) == 0) {
                        c(spannable, max, nextSpanTransition, i3, wjcVar);
                    }
                    max = nextSpanTransition;
                }
            }
        }
    }

    public static rte p(int i, wjc wjcVar) {
        qte qteVar = new qte();
        qteVar.a = i;
        qteVar.e = (wjcVar instanceof ulc) || (wjcVar instanceof qlc) || (wjcVar instanceof vkc) || (wjcVar instanceof wkc) || (wjcVar instanceof xkc) || (wjcVar instanceof ykc) || (wjcVar instanceof zkc) || (wjcVar instanceof alc) || (wjcVar instanceof blc);
        return new rte(qteVar, 0);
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

    public static SpannableStringBuilder r(urc urcVar, wjc wjcVar, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        a(spannableStringBuilder, urcVar, 0, wjcVar, z);
        return spannableStringBuilder;
    }

    public static urc s(String str, dq9 dq9Var) {
        urc urcVar;
        cn9 cn9Var = (cn9) dq9Var.f;
        if (cn9Var != null) {
            return cn9Var.a;
        }
        if (((String) dq9Var.d) != null) {
            osc oscVar = new osc();
            oscVar.source = (String) dq9Var.d;
            return oscVar;
        }
        long j = dq9Var.b;
        if (j != 0) {
            esc escVar = new esc();
            escVar.document_id = j;
            if (str == null) {
                str = "";
            }
            escVar.alt = str;
            urcVar = escVar;
        } else {
            ssc sscVar = new ssc();
            sscVar.text_plain = str;
            urcVar = sscVar;
        }
        int i = dq9Var.a;
        urc urcVar2 = urcVar;
        if ((i & 1) != 0) {
            urc ascVar = new asc();
            ascVar.text = urcVar;
            urcVar2 = ascVar;
        }
        urc urcVar3 = urcVar2;
        if ((i & 2) != 0) {
            urc mscVar = new msc();
            mscVar.text = urcVar2;
            urcVar3 = mscVar;
        }
        urc urcVar4 = urcVar3;
        if ((i & 16) != 0) {
            urc yscVar = new ysc();
            yscVar.text = urcVar3;
            urcVar4 = yscVar;
        }
        urc urcVar5 = urcVar4;
        if ((i & 8) != 0) {
            urc uscVar = new usc();
            uscVar.text = urcVar4;
            urcVar5 = uscVar;
        }
        urc urcVar6 = urcVar5;
        if ((i & 4) != 0) {
            urc jscVar = new jsc();
            jscVar.text = urcVar5;
            urcVar6 = jscVar;
        }
        urc urcVar7 = urcVar6;
        if ((i & 256) != 0) {
            urc tscVar = new tsc();
            tscVar.text = urcVar6;
            urcVar7 = tscVar;
        }
        urc urcVar8 = urcVar7;
        if ((i & TLObject.FLAG_14) != 0) {
            urc vscVar = new vsc();
            vscVar.text = urcVar7;
            urcVar8 = vscVar;
        }
        urc urcVar9 = urcVar8;
        if ((32768 & i) != 0) {
            urc wscVar = new wsc();
            wscVar.text = urcVar8;
            urcVar9 = wscVar;
        }
        urc urcVar10 = urcVar9;
        if ((i & 65536) != 0) {
            urc nscVar = new nsc();
            nscVar.text = urcVar9;
            urcVar10 = nscVar;
        }
        urc urcVar11 = urcVar10;
        if (((String) dq9Var.c) != null) {
            urc zscVar = new zsc();
            zscVar.text = urcVar10;
            zscVar.url = (String) dq9Var.c;
            urcVar11 = zscVar;
        }
        tq4 tq4Var = (tq4) dq9Var.e;
        if (tq4Var == null) {
            return urcVar11;
        }
        sec secVar = tq4Var.b;
        fsc fscVar = new fsc();
        fscVar.text = urcVar11;
        fscVar.flags = secVar.flags;
        fscVar.relative = secVar.relative;
        fscVar.short_time = secVar.short_time;
        fscVar.long_time = secVar.long_time;
        fscVar.short_date = secVar.short_date;
        fscVar.long_date = secVar.long_date;
        fscVar.day_of_week = secVar.day_of_week;
        fscVar.date = secVar.date;
        return fscVar;
    }
}
