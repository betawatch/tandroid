// default package

import android.graphics.Paint;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public abstract class gr9 {
    public static final int[] a = {1, 2, 16, 8, 4, 256, TLObject.FLAG_14, 32768, 65536};

    public static void a(SpannableStringBuilder spannableStringBuilder, TL_iv.RichText richText, int i, TL_iv.PageBlock pageBlock, boolean z) {
        String str;
        if (richText == null || (richText instanceof TL_iv.textEmpty)) {
            return;
        }
        int i2 = 0;
        if (richText instanceof TL_iv.textConcat) {
            ArrayList<TL_iv.RichText> arrayList = ((TL_iv.textConcat) richText).texts;
            int size = arrayList.size();
            while (i2 < size) {
                TL_iv.RichText richText2 = arrayList.get(i2);
                i2++;
                a(spannableStringBuilder, richText2, i, pageBlock, z);
            }
            return;
        }
        if (richText instanceof TL_iv.textDiff) {
            TL_iv.textDiff textdiff = (TL_iv.textDiff) richText;
            boolean j = j(textdiff.text);
            boolean j2 = j(textdiff.old_text);
            int length = spannableStringBuilder.length();
            if (j) {
                a(spannableStringBuilder, textdiff.old_text, i, pageBlock, z);
                if (spannableStringBuilder.length() > length) {
                    wrb wrbVar = new wrb();
                    wrbVar.a = TLObject.FLAG_13;
                    spannableStringBuilder.setSpan(new xrb(wrbVar, 0), length, spannableStringBuilder.length(), 33);
                    return;
                }
                return;
            }
            a(spannableStringBuilder, textdiff.text, i, pageBlock, z);
            if (!j2) {
                if (spannableStringBuilder.length() > length) {
                    spannableStringBuilder.setSpan(new wua(), length, spannableStringBuilder.length(), 33);
                    return;
                }
                return;
            } else {
                if (spannableStringBuilder.length() > length) {
                    wrb wrbVar2 = new wrb();
                    wrbVar2.a = TLObject.FLAG_12;
                    spannableStringBuilder.setSpan(new xrb(wrbVar2, 0), length, spannableStringBuilder.length(), 33);
                    return;
                }
                return;
            }
        }
        if (richText instanceof TL_iv.textPlain) {
            b(spannableStringBuilder, ((TL_iv.textPlain) richText).text, i, pageBlock);
            return;
        }
        if (richText instanceof TL_iv.textCustomEmoji) {
            TL_iv.textCustomEmoji textcustomemoji = (TL_iv.textCustomEmoji) richText;
            String str2 = textcustomemoji.alt;
            CharSequence charSequence = (str2 == null || str2.isEmpty()) ? "😀" : textcustomemoji.alt;
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append(charSequence);
            gm gmVar = new gm(textcustomemoji.document_id, (Paint.FontMetricsInt) null);
            gmVar.cacheType = vl.f();
            spannableStringBuilder.setSpan(gmVar, length2, spannableStringBuilder.length(), 33);
            if (i != 0) {
                spannableStringBuilder.setSpan(p(i, pageBlock), length2, spannableStringBuilder.length(), 33);
                return;
            }
            return;
        }
        if (richText instanceof TL_iv.textUrl) {
            TL_iv.textUrl texturl = (TL_iv.textUrl) richText;
            int length3 = spannableStringBuilder.length();
            a(spannableStringBuilder, texturl.text, i, pageBlock, z);
            if (spannableStringBuilder.length() <= length3 || (str = texturl.url) == null) {
                return;
            }
            spannableStringBuilder.setSpan(k(str), length3, spannableStringBuilder.length(), 33);
            return;
        }
        if (richText instanceof TL_iv.textDate) {
            TL_iv.textDate textdate = (TL_iv.textDate) richText;
            int length4 = spannableStringBuilder.length();
            a(spannableStringBuilder, textdate.text, i, pageBlock, z);
            if (spannableStringBuilder.length() > length4) {
                String charSequence2 = spannableStringBuilder.subSequence(length4, spannableStringBuilder.length()).toString();
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.flags = textdate.flags;
                tL_messageEntityFormattedDate.date = textdate.date;
                tL_messageEntityFormattedDate.applyFlags();
                wrb wrbVar3 = new wrb();
                wrbVar3.a |= 128;
                spannableStringBuilder.setSpan(new mq4(charSequence2, wrbVar3, tL_messageEntityFormattedDate), length4, spannableStringBuilder.length(), 33);
                return;
            }
            return;
        }
        if (richText instanceof TL_iv.textMath) {
            TL_iv.textMath textmath = (TL_iv.textMath) richText;
            int length5 = spannableStringBuilder.length();
            spannableStringBuilder.append(" ");
            Object a2 = so6.a(textmath.source, etb.w0(null, etb.G6, false), gl.M(wja.S0 + 4));
            if (a2 != null) {
                spannableStringBuilder.setSpan(a2, length5, spannableStringBuilder.length(), 33);
            } else {
                int length6 = spannableStringBuilder.length();
                CharSequence charSequence3 = textmath.source;
                if (charSequence3 == null) {
                    charSequence3 = "";
                }
                spannableStringBuilder.replace(length5, length6, charSequence3);
            }
            if (spannableStringBuilder.length() <= length5 || i == 0) {
                return;
            }
            spannableStringBuilder.setSpan(p(i, pageBlock), length5, spannableStringBuilder.length(), 33);
            return;
        }
        if (richText instanceof TL_iv.textButton) {
            TL_iv.textButton textbutton = (TL_iv.textButton) richText;
            int length7 = spannableStringBuilder.length();
            a(spannableStringBuilder, textbutton.text, i, pageBlock, z);
            if (z && spannableStringBuilder.length() > length7 && wn9.c(textbutton.type)) {
                spannableStringBuilder.setSpan(new wn9(textbutton), length7, spannableStringBuilder.length(), 33);
                return;
            }
            return;
        }
        if (richText instanceof TL_iv.textBold) {
            i2 = 1;
        } else if (richText instanceof TL_iv.textItalic) {
            i2 = 2;
        } else if (richText instanceof TL_iv.textUnderline) {
            i2 = 16;
        } else if (richText instanceof TL_iv.textStrike) {
            i2 = 8;
        } else if (richText instanceof TL_iv.textFixed) {
            i2 = 4;
        } else if (richText instanceof TL_iv.textSpoiler) {
            i2 = 256;
        } else if (richText instanceof TL_iv.textSubscript) {
            i2 = TLObject.FLAG_14;
        } else if (richText instanceof TL_iv.textSuperscript) {
            i2 = 32768;
        } else if (richText instanceof TL_iv.textMarked) {
            i2 = 65536;
        }
        if (i2 != 0) {
            a(spannableStringBuilder, richText.text, i | i2, pageBlock, z);
        } else {
            b(spannableStringBuilder, l(richText), i, pageBlock);
        }
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, String str, int i, TL_iv.PageBlock pageBlock) {
        if (str == null || str.isEmpty()) {
            return;
        }
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str);
        if (i != 0) {
            spannableStringBuilder.setSpan(p(i, pageBlock), length, spannableStringBuilder.length(), 33);
        }
    }

    public static void c(Spannable spannable, int i, int i2, int i3, TL_iv.PageBlock pageBlock) {
        if (i >= i2 || i3 == 0) {
            return;
        }
        spannable.setSpan(p(i3, pageBlock), i, i2, 33);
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
        gm[] gmVarArr = (gm[]) spanned.getSpans(0, charSequence.length(), gm.class);
        for (gm gmVar : gmVarArr) {
            arrayList.add(gmVar);
        }
        for (vw3 vw3Var : (vw3[]) spanned.getSpans(0, charSequence.length(), vw3.class)) {
            int spanStart = spanned.getSpanStart(vw3Var);
            int spanEnd = spanned.getSpanEnd(vw3Var);
            int length = gmVarArr.length;
            while (true) {
                if (i >= length) {
                    arrayList.add(vw3Var);
                    break;
                }
                gm gmVar2 = gmVarArr[i];
                i = (spanned.getSpanStart(gmVar2) == spanStart && spanned.getSpanEnd(gmVar2) == spanEnd) ? 0 : i + 1;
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
        xrb[] xrbVarArr = (xrb[]) spanned.getSpans(i, i2, xrb.class);
        int i3 = 0;
        for (xrb xrbVar : xrbVarArr) {
            int i4 = xrbVar.b.a;
            if ((i4 & 512) != 0) {
                i4 |= 256;
            }
            i3 |= i4;
        }
        return i3 & 114975;
    }

    public static TL_iv.RichText f(CharSequence charSequence) {
        int length = charSequence == null ? 0 : charSequence.length();
        if (length == 0) {
            return new TL_iv.textEmpty();
        }
        if (!(charSequence instanceof Spanned)) {
            String charSequence2 = charSequence.toString();
            TL_iv.textPlain textplain = new TL_iv.textPlain();
            textplain.text = charSequence2;
            return textplain;
        }
        Spanned spanned = (Spanned) charSequence;
        ArrayList<TL_iv.RichText> arrayList = new ArrayList<>();
        fr9 fr9Var = null;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int nextSpanTransition = spanned.nextSpanTransition(i, length, CharacterStyle.class);
            fr9 fr9Var2 = new fr9();
            fr9Var2.a = e(spanned, i, nextSpanTransition);
            if (((kdc[]) spanned.getSpans(i, nextSpanTransition, kdc.class)).length > 0) {
                fr9Var2.a |= 4;
            }
            ndc[] ndcVarArr = (ndc[]) spanned.getSpans(i, nextSpanTransition, ndc.class);
            if (ndcVarArr.length > 0) {
                fr9Var2.c = ndcVarArr[0].getURL();
            }
            mq4[] mq4VarArr = (mq4[]) spanned.getSpans(i, nextSpanTransition, mq4.class);
            if (mq4VarArr.length > 0) {
                fr9Var2.e = mq4VarArr[0];
            }
            gm[] gmVarArr = (gm[]) spanned.getSpans(i, nextSpanTransition, gm.class);
            if (gmVarArr.length > 0) {
                fr9Var2.b = gmVarArr[0].getDocumentId();
            }
            so6[] so6VarArr = (so6[]) spanned.getSpans(i, nextSpanTransition, so6.class);
            if (so6VarArr.length > 0) {
                fr9Var2.d = so6VarArr[0].a;
            }
            wn9[] wn9VarArr = (wn9[]) spanned.getSpans(i, nextSpanTransition, wn9.class);
            if (wn9VarArr.length > 0) {
                fr9Var2.f = wn9VarArr[0];
            }
            if (fr9Var != null) {
                wn9 wn9Var = (wn9) fr9Var.f;
                wn9 wn9Var2 = (wn9) fr9Var2.f;
                if (wn9Var == null) {
                    if (wn9Var2 == null && fr9Var.b == 0 && fr9Var2.b == 0 && ((String) fr9Var.d) == null && ((String) fr9Var2.d) == null && fr9Var.a == fr9Var2.a) {
                        String str = (String) fr9Var.c;
                        String str2 = (String) fr9Var2.c;
                        if (str != null ? str.equals(str2) : str2 == null) {
                            if (((mq4) fr9Var.e) == ((mq4) fr9Var2.e)) {
                                i = nextSpanTransition;
                            }
                        }
                    }
                    arrayList.add(s(charSequence.subSequence(i2, i).toString(), fr9Var));
                    i2 = i;
                } else {
                    if (wn9Var == wn9Var2) {
                        i = nextSpanTransition;
                    }
                    arrayList.add(s(charSequence.subSequence(i2, i).toString(), fr9Var));
                    i2 = i;
                }
            }
            fr9Var = fr9Var2;
            i = nextSpanTransition;
        }
        String charSequence3 = charSequence.subSequence(i2, length).toString();
        if (fr9Var == null) {
            fr9Var = new fr9();
        }
        arrayList.add(s(charSequence3, fr9Var));
        if (arrayList.size() == 1) {
            return arrayList.get(0);
        }
        TL_iv.textConcat textconcat = new TL_iv.textConcat();
        textconcat.texts = arrayList;
        return textconcat;
    }

    public static boolean g(Editable editable, int i, int i2) {
        int length = editable == null ? 0 : editable.length();
        int max = Math.max(0, Math.min(i, length));
        int max2 = Math.max(0, Math.min(i2, length));
        if (max < max2 && zo8.A(editable)) {
            while (max < max2) {
                int nextSpanTransition = editable.nextSpanTransition(max, max2, mq4.class);
                if (((mq4[]) editable.getSpans(max, nextSpanTransition, mq4.class)).length != 0) {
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
        if (max < max2 && zo8.A(editable)) {
            while (max < max2) {
                int nextSpanTransition = editable.nextSpanTransition(max, max2, ndc.class);
                if (((ndc[]) editable.getSpans(max, nextSpanTransition, ndc.class)).length != 0) {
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
            int nextSpanTransition = spanned.nextSpanTransition(max, max2, xrb.class);
            if ((e(spanned, max, nextSpanTransition) & i3) == 0) {
                return false;
            }
            max = nextSpanTransition;
        }
        return true;
    }

    public static boolean j(TL_iv.RichText richText) {
        if (richText == null || (richText instanceof TL_iv.textEmpty)) {
            return true;
        }
        if (richText instanceof TL_iv.textPlain) {
            String str = ((TL_iv.textPlain) richText).text;
            return str == null || str.isEmpty();
        }
        if (richText instanceof TL_iv.textCustomEmoji) {
            return false;
        }
        if (richText instanceof TL_iv.textMath) {
            String str2 = ((TL_iv.textMath) richText).source;
            return str2 == null || str2.isEmpty();
        }
        if (!(richText instanceof TL_iv.textConcat)) {
            if (!(richText instanceof TL_iv.textDiff)) {
                return j(richText.text);
            }
            TL_iv.textDiff textdiff = (TL_iv.textDiff) richText;
            return j(textdiff.text) && j(textdiff.old_text);
        }
        ArrayList<TL_iv.RichText> arrayList = ((TL_iv.textConcat) richText).texts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TL_iv.RichText richText2 = arrayList.get(i);
            i++;
            if (!j(richText2)) {
                return false;
            }
        }
        return true;
    }

    public static ndc k(String str) {
        wrb wrbVar = new wrb();
        wrbVar.a = 1024;
        return new ndc(str, wrbVar);
    }

    public static String l(TL_iv.RichText richText) {
        if (richText == null || (richText instanceof TL_iv.textEmpty)) {
            return "";
        }
        if (richText instanceof TL_iv.textPlain) {
            String str = ((TL_iv.textPlain) richText).text;
            return str == null ? "" : str;
        }
        if (richText instanceof TL_iv.textCustomEmoji) {
            String str2 = ((TL_iv.textCustomEmoji) richText).alt;
            return str2 == null ? "" : str2;
        }
        if (richText instanceof TL_iv.textMath) {
            return " ";
        }
        if (!(richText instanceof TL_iv.textConcat)) {
            if (!(richText instanceof TL_iv.textDiff)) {
                return l(richText.text);
            }
            TL_iv.textDiff textdiff = (TL_iv.textDiff) richText;
            return j(textdiff.text) ? l(textdiff.old_text) : l(textdiff.text);
        }
        StringBuilder sb = new StringBuilder();
        ArrayList<TL_iv.RichText> arrayList = ((TL_iv.textConcat) richText).texts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TL_iv.RichText richText2 = arrayList.get(i);
            i++;
            sb.append(l(richText2));
        }
        return sb.toString();
    }

    public static void m(Editable editable, int i, int i2) {
        int length = editable.length();
        int max = Math.max(0, Math.min(i, length));
        int max2 = Math.max(0, Math.min(i2, length));
        if (max < max2) {
            for (mq4 mq4Var : (mq4[]) editable.getSpans(max, max2, mq4.class)) {
                editable.removeSpan(mq4Var);
            }
        }
    }

    public static void n(Editable editable, int i, int i2) {
        int length = editable.length();
        int max = Math.max(0, Math.min(i, length));
        int max2 = Math.max(0, Math.min(i2, length));
        if (max < max2) {
            for (ndc ndcVar : (ndc[]) editable.getSpans(max, max2, ndc.class)) {
                int spanStart = editable.getSpanStart(ndcVar);
                int spanEnd = editable.getSpanEnd(ndcVar);
                editable.removeSpan(ndcVar);
                if (spanStart < max) {
                    editable.setSpan(k(ndcVar.getURL()), spanStart, max, 33);
                }
                if (spanEnd > max2) {
                    editable.setSpan(k(ndcVar.getURL()), max2, spanEnd, 33);
                }
            }
        }
    }

    public static void o(Spannable spannable, int i, int i2, int i3, boolean z, TL_iv.PageBlock pageBlock) {
        int length = spannable.length();
        int max = Math.max(0, Math.min(i, length));
        int max2 = Math.max(0, Math.min(i2, length));
        if (max < max2) {
            for (xrb xrbVar : (xrb[]) spannable.getSpans(max, max2, xrb.class)) {
                int spanStart = spannable.getSpanStart(xrbVar);
                int spanEnd = spannable.getSpanEnd(xrbVar);
                int i4 = xrbVar.b.a;
                spannable.removeSpan(xrbVar);
                c(spannable, spanStart, max, i4, pageBlock);
                c(spannable, max2, spanEnd, i4, pageBlock);
                c(spannable, Math.max(spanStart, max), Math.min(spanEnd, max2), z ? i4 | i3 : i4 & (~i3), pageBlock);
            }
            if (z) {
                while (max < max2) {
                    int nextSpanTransition = spannable.nextSpanTransition(max, max2, xrb.class);
                    if (e(spannable, max, nextSpanTransition) == 0) {
                        c(spannable, max, nextSpanTransition, i3, pageBlock);
                    }
                    max = nextSpanTransition;
                }
            }
        }
    }

    public static xrb p(int i, TL_iv.PageBlock pageBlock) {
        wrb wrbVar = new wrb();
        wrbVar.a = i;
        wrbVar.e = (pageBlock instanceof TL_iv.pageBlockTitle) || (pageBlock instanceof TL_iv.pageBlockSubheader) || (pageBlock instanceof TL_iv.pageBlockHeader) || (pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6);
        return new xrb(wrbVar, 0);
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

    public static SpannableStringBuilder r(TL_iv.RichText richText, TL_iv.PageBlock pageBlock, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        a(spannableStringBuilder, richText, 0, pageBlock, z);
        return spannableStringBuilder;
    }

    public static TL_iv.RichText s(String str, fr9 fr9Var) {
        TL_iv.RichText richText;
        wn9 wn9Var = (wn9) fr9Var.f;
        if (wn9Var != null) {
            return wn9Var.a;
        }
        if (((String) fr9Var.d) != null) {
            TL_iv.textMath textmath = new TL_iv.textMath();
            textmath.source = (String) fr9Var.d;
            return textmath;
        }
        long j = fr9Var.b;
        if (j != 0) {
            TL_iv.textCustomEmoji textcustomemoji = new TL_iv.textCustomEmoji();
            textcustomemoji.document_id = j;
            if (str == null) {
                str = "";
            }
            textcustomemoji.alt = str;
            richText = textcustomemoji;
        } else {
            TL_iv.textPlain textplain = new TL_iv.textPlain();
            textplain.text = str;
            richText = textplain;
        }
        int i = fr9Var.a;
        TL_iv.RichText richText2 = richText;
        if ((i & 1) != 0) {
            TL_iv.RichText textbold = new TL_iv.textBold();
            textbold.text = richText;
            richText2 = textbold;
        }
        TL_iv.RichText richText3 = richText2;
        if ((i & 2) != 0) {
            TL_iv.RichText textitalic = new TL_iv.textItalic();
            textitalic.text = richText2;
            richText3 = textitalic;
        }
        TL_iv.RichText richText4 = richText3;
        if ((i & 16) != 0) {
            TL_iv.RichText textunderline = new TL_iv.textUnderline();
            textunderline.text = richText3;
            richText4 = textunderline;
        }
        TL_iv.RichText richText5 = richText4;
        if ((i & 8) != 0) {
            TL_iv.RichText textstrike = new TL_iv.textStrike();
            textstrike.text = richText4;
            richText5 = textstrike;
        }
        TL_iv.RichText richText6 = richText5;
        if ((i & 4) != 0) {
            TL_iv.RichText textfixed = new TL_iv.textFixed();
            textfixed.text = richText5;
            richText6 = textfixed;
        }
        TL_iv.RichText richText7 = richText6;
        if ((i & 256) != 0) {
            TL_iv.RichText textspoiler = new TL_iv.textSpoiler();
            textspoiler.text = richText6;
            richText7 = textspoiler;
        }
        TL_iv.RichText richText8 = richText7;
        if ((i & TLObject.FLAG_14) != 0) {
            TL_iv.RichText textsubscript = new TL_iv.textSubscript();
            textsubscript.text = richText7;
            richText8 = textsubscript;
        }
        TL_iv.RichText richText9 = richText8;
        if ((32768 & i) != 0) {
            TL_iv.RichText textsuperscript = new TL_iv.textSuperscript();
            textsuperscript.text = richText8;
            richText9 = textsuperscript;
        }
        TL_iv.RichText richText10 = richText9;
        if ((i & 65536) != 0) {
            TL_iv.RichText textmarked = new TL_iv.textMarked();
            textmarked.text = richText9;
            richText10 = textmarked;
        }
        TL_iv.RichText richText11 = richText10;
        if (((String) fr9Var.c) != null) {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = richText10;
            texturl.url = (String) fr9Var.c;
            richText11 = texturl;
        }
        mq4 mq4Var = (mq4) fr9Var.e;
        if (mq4Var == null) {
            return richText11;
        }
        TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = mq4Var.b;
        TL_iv.textDate textdate = new TL_iv.textDate();
        textdate.text = richText11;
        textdate.flags = tL_messageEntityFormattedDate.flags;
        textdate.relative = tL_messageEntityFormattedDate.relative;
        textdate.short_time = tL_messageEntityFormattedDate.short_time;
        textdate.long_time = tL_messageEntityFormattedDate.long_time;
        textdate.short_date = tL_messageEntityFormattedDate.short_date;
        textdate.long_date = tL_messageEntityFormattedDate.long_date;
        textdate.day_of_week = tL_messageEntityFormattedDate.day_of_week;
        textdate.date = tL_messageEntityFormattedDate.date;
        return textdate;
    }
}
