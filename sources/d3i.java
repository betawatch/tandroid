// default package

import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.URLSpan;
import java.util.ArrayList;
import java.util.Collections;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class d3i {
    public static void a(h1d h1dVar) {
        if (TextUtils.isEmpty(h1dVar.text)) {
            return;
        }
        SpannableString spannableString = new SpannableString(h1dVar.text);
        try {
            n57.e(false, spannableString, true, false, false);
            URLSpan[] uRLSpanArr = (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class);
            if (uRLSpanArr != null) {
                for (URLSpan uRLSpan : uRLSpanArr) {
                    int spanStart = spannableString.getSpanStart(uRLSpan);
                    int spanEnd = spannableString.getSpanEnd(uRLSpan);
                    if (spanStart >= 0 && spanEnd > spanStart) {
                        ArrayList<wcc> arrayList = h1dVar.entities;
                        int size = arrayList.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                wcc wccVar = arrayList.get(i);
                                i++;
                                wcc wccVar2 = wccVar;
                                if ((wccVar2 instanceof udc) || (wccVar2 instanceof edc) || (wccVar2 instanceof rdc) || (wccVar2 instanceof fdc) || h(wccVar2)) {
                                    int i2 = wccVar2.offset;
                                    if (i2 < spanEnd && spanStart < i2 + wccVar2.length) {
                                        break;
                                    }
                                }
                            } else {
                                String url = uRLSpan.getURL() == null ? "" : uRLSpan.getURL();
                                char charAt = h1dVar.text.charAt(spanStart);
                                wcc ldcVar = charAt == '#' ? new ldc() : charAt == '@' ? new ndc() : charAt == '/' ? new cdc() : charAt == '$' ? new ddc() : url.startsWith("mailto:") ? new jdc() : url.startsWith("tel:") ? new qdc() : new ydc();
                                ldcVar.offset = spanStart;
                                ldcVar.length = spanEnd - spanStart;
                                h1dVar.entities.add(ldcVar);
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void b(StringBuilder sb, ArrayList arrayList, h1d h1dVar, int i, int i2) {
        int max;
        int min;
        int i3;
        if (i2 > i) {
            int length = sb.length();
            sb.append((CharSequence) h1dVar.text, i, i2);
            ArrayList<wcc> arrayList2 = h1dVar.entities;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                int i4 = 0;
                while (i4 < size) {
                    wcc wccVar = arrayList2.get(i4);
                    i4++;
                    wcc wccVar2 = wccVar;
                    if (wccVar2 != null && (min = Math.min(wccVar2.offset + wccVar2.length, i2)) > (max = Math.max(wccVar2.offset, i)) && (!(wccVar2 instanceof fdc) || (max == (i3 = wccVar2.offset) && min == i3 + wccVar2.length))) {
                        wcc f = f(wccVar2);
                        if (f != null) {
                            f.offset = (max - i) + length;
                            f.length = min - max;
                            arrayList.add(f);
                        }
                    }
                }
            }
        }
    }

    public static String c(String str, String str2) {
        int indexOf = str.indexOf(str2.concat("=\""));
        if (indexOf < 0) {
            return null;
        }
        int length = str2.length() + indexOf + 2;
        int indexOf2 = str.indexOf(34, length);
        return indexOf2 < 0 ? str.substring(length) : str.substring(length, indexOf2);
    }

    public static String d(wcc wccVar) {
        return wccVar instanceof bdc ? "</b>" : wccVar instanceof mdc ? "</i>" : wccVar instanceof wdc ? "</u>" : wccVar instanceof tdc ? "</s>" : wccVar instanceof sdc ? "</spoiler>" : wccVar instanceof zcc ? "</blockquote>" : wccVar instanceof udc ? "</a>" : wccVar instanceof edc ? "</code>" : wccVar instanceof rdc ? TextUtils.isEmpty(wccVar.language) ? "</pre>" : "</code></pre>" : wccVar instanceof fdc ? "</emoji>" : "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x01e3, code lost:
    
        if (r13 != (r15 + r8.length)) goto L95;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static rc6 e(h1d h1dVar, h1d h1dVar2, String str, String str2) {
        boolean z;
        float o;
        float o2;
        int i;
        int max;
        int min;
        boolean z2;
        String str3 = h1dVar.text;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = h1dVar2.text;
        String str5 = str4 != null ? str4 : "";
        int length = str3.length();
        int i2 = 0;
        while (i2 < length && Character.isWhitespace(str3.charAt(i2))) {
            i2++;
        }
        while (length > i2 && Character.isWhitespace(str3.charAt(length - 1))) {
            length--;
        }
        ArrayList l = l(str3, h1dVar.entities, i2, length);
        ArrayList arrayList = new ArrayList();
        int size = l.size();
        int i3 = 0;
        while (true) {
            z = true;
            if (i3 >= size) {
                break;
            }
            Object obj = l.get(i3);
            i3++;
            int[] iArr = (int[]) obj;
            arrayList.add(new int[]{i2, iArr[0]});
            i2 = iArr[1];
        }
        arrayList.add(new int[]{i2, length});
        ArrayList l2 = l(str5, h1dVar2.entities, 0, str5.length());
        int size2 = l2.size();
        int i4 = size2 > 0 ? ((int[]) l2.get(size2 - 1))[1] : 0;
        if (size2 >= arrayList.size()) {
            rc6 rc6Var = new rc6(h1dVar2, str5.length());
            rc6Var.c = h1dVar2;
            rc6Var.d = str5.length();
            rc6Var.h = h1dVar;
            return rc6Var;
        }
        int[] iArr2 = (int[]) arrayList.get(size2);
        int length2 = str5.length() - i4;
        int i5 = 0;
        for (int i6 = 0; i6 < size2; i6++) {
            i5 += ((int[]) arrayList.get(i6))[1] - ((int[]) arrayList.get(i6))[0];
        }
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < size2; i9++) {
            i7 = (((int[]) l2.get(i9))[0] - i8) + i7;
            i8 = ((int[]) l2.get(i9))[1];
        }
        if (i5 <= 40 || i7 <= 0) {
            o = o(str2);
            o2 = o(str);
        } else {
            o = i7;
            o2 = i5;
        }
        float f = o / o2;
        int i10 = iArr2[1];
        int i11 = iArr2[0];
        int i12 = i10 - i11;
        if (length2 <= 0 || i12 <= 0) {
            i = 0;
        } else {
            float f2 = i12;
            i = 0;
            float min2 = Math.min(1.0f, length2 / (Math.max(0.1f, f) * f2));
            int round = Math.round(f2 * min2) + iArr2[0];
            if (str3.indexOf(32, iArr2[0]) >= 0 && str3.indexOf(32, iArr2[0]) < iArr2[1]) {
                while (round < iArr2[1] && !Character.isWhitespace(str3.charAt(round))) {
                    round++;
                }
            }
            i11 = round;
            if (min2 >= 0.98f) {
                i11 = iArr2[1];
            }
        }
        while (i11 < iArr2[1] && Character.isWhitespace(str3.charAt(i11))) {
            i11++;
        }
        StringBuilder sb = new StringBuilder((length - i11) + str5.length() + 1);
        sb.append(str5);
        if (length2 > 0 && i11 < iArr2[1] && !str5.isEmpty() && !Character.isWhitespace(str5.charAt(str5.length() - 1))) {
            sb.append(' ');
        } else if (length2 > 0 && i11 >= iArr2[1] && size2 + 1 < arrayList.size()) {
            i11 = iArr2[1];
        }
        int length3 = sb.length();
        sb.append((CharSequence) str3, i11, length);
        h1d h1dVar3 = new h1d();
        h1dVar3.text = sb.toString();
        h1dVar3.entities = new ArrayList<>(h1dVar2.entities);
        ArrayList<wcc> arrayList2 = h1dVar.entities;
        if (arrayList2 != null) {
            int size3 = arrayList2.size();
            int i13 = i;
            while (i13 < size3) {
                wcc wccVar = arrayList2.get(i13);
                i13++;
                wcc wccVar2 = wccVar;
                if (wccVar2 != null && (min = Math.min(wccVar2.offset + wccVar2.length, length)) > (max = Math.max(wccVar2.offset, i11))) {
                    if (wccVar2 instanceof fdc) {
                        int i14 = wccVar2.offset;
                        if (max == i14) {
                            z2 = z;
                        }
                    } else {
                        z2 = z;
                    }
                    wcc f3 = f(wccVar2);
                    if (f3 != null) {
                        f3.offset = (max - i11) + length3;
                        f3.length = min - max;
                        h1dVar3.entities.add(f3);
                    }
                    z = z2;
                }
            }
        }
        rc6 rc6Var2 = new rc6(h1dVar3, length3);
        rc6Var2.c = h1dVar2;
        rc6Var2.d = i4;
        rc6Var2.e = iArr2[i];
        rc6Var2.f = iArr2[z ? 1 : 0];
        rc6Var2.g = length;
        rc6Var2.h = h1dVar;
        return rc6Var2;
    }

    public static wcc f(wcc wccVar) {
        try {
            SerializedData serializedData = new SerializedData(wccVar.getObjectSize());
            wccVar.serializeToStream(serializedData);
            SerializedData serializedData2 = new SerializedData(serializedData.toByteArray());
            serializedData.cleanup();
            wcc a = wcc.a(serializedData2, serializedData2.readInt32(false), false);
            serializedData2.cleanup();
            if ((a instanceof fdc) && (wccVar instanceof fdc)) {
                ((fdc) a).document = ((fdc) wccVar).document;
            }
            return a;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:192:0x02a6, code lost:
    
        if (r6 == null) goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:197:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02e2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02dd A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static h1d g(String str, boolean z, ArrayList arrayList) {
        int i;
        int i2;
        char c;
        char c2;
        boolean z2;
        sc6 sc6Var;
        int i3;
        wcc bdcVar;
        String str2;
        boolean z3;
        wcc wccVar;
        int i4;
        int parseInt;
        h1d h1dVar = new h1d();
        String str3 = str == null ? "" : str;
        char c3 = '&';
        int i5 = 0;
        int i6 = 62;
        char c4 = '<';
        if (z) {
            int lastIndexOf = str3.lastIndexOf(60);
            if (lastIndexOf >= 0 && str3.indexOf(62, lastIndexOf) < 0) {
                str3 = str3.substring(0, lastIndexOf);
            }
            int lastIndexOf2 = str3.lastIndexOf(38);
            if (lastIndexOf2 >= 0 && str3.length() - lastIndexOf2 <= 5 && str3.indexOf(59, lastIndexOf2) < 0) {
                str3 = str3.substring(0, lastIndexOf2);
            }
        }
        StringBuilder sb = new StringBuilder(str3.length());
        ArrayList arrayList2 = new ArrayList();
        ArrayList<wcc> arrayList3 = new ArrayList<>();
        int length = str3.length();
        while (i5 < length) {
            char charAt = str3.charAt(i5);
            if (charAt == c4) {
                int indexOf = str3.indexOf(i6, i5);
                if (indexOf > i5) {
                    int i7 = indexOf + 1;
                    String substring = str3.substring(i5, i7);
                    wcc wccVar2 = null;
                    if (arrayList != null && substring.startsWith("<a ") && substring.endsWith("/>")) {
                        try {
                            z2 = true;
                            try {
                                parseInt = Integer.parseInt(c(substring, "href"));
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                        }
                        if (parseInt >= 0) {
                            i2 = length;
                            if (parseInt < arrayList.size()) {
                                sc6Var = (sc6) arrayList.get(parseInt);
                                if (sc6Var == null) {
                                    String str4 = sc6Var.a;
                                    wcc f = f(sc6Var.b);
                                    if (f != null) {
                                        f.offset = sb.length();
                                        f.length = str4.length();
                                        arrayList3.add(f);
                                    }
                                    sb.append(str4);
                                    i5 = i7;
                                } else {
                                    int length2 = sb.length();
                                    String lowerCase = substring.toLowerCase();
                                    if (!lowerCase.startsWith("<a ") || !lowerCase.endsWith("/>")) {
                                        String str5 = "s";
                                        if (lowerCase.startsWith("</")) {
                                            String trim = lowerCase.substring(2, lowerCase.length() - 1).trim();
                                            if ("strong".equals(trim)) {
                                                trim = "b";
                                            } else if ("em".equals(trim)) {
                                                trim = "i";
                                            } else if (TeXSymbolParser.DELIMITER_ATTR.equals(trim) || "strike".equals(trim)) {
                                                trim = "s";
                                            } else if ("tg-spoiler".equals(trim)) {
                                                trim = "spoiler";
                                            }
                                            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                                                if (((tc6) arrayList2.get(size)).a.equals(trim)) {
                                                    for (int size2 = arrayList2.size() - 1; size2 >= size; size2--) {
                                                        tc6 tc6Var = (tc6) arrayList2.remove(size2);
                                                        wcc wccVar3 = tc6Var.c;
                                                        if (wccVar3 != null && length2 > (i4 = tc6Var.b)) {
                                                            wccVar3.offset = i4;
                                                            wccVar3.length = length2 - i4;
                                                            arrayList3.add(wccVar3);
                                                        }
                                                    }
                                                }
                                            }
                                            z3 = i(trim);
                                            i3 = i7;
                                            if (!z3) {
                                                i5 = i3;
                                            }
                                        } else {
                                            if (lowerCase.equals("<b>") || lowerCase.equals("<strong>")) {
                                                i3 = i7;
                                                bdcVar = new bdc();
                                                str2 = "b";
                                            } else if (lowerCase.equals("<i>") || lowerCase.equals("<em>")) {
                                                i3 = i7;
                                                bdcVar = new mdc();
                                                str2 = "i";
                                            } else {
                                                if (lowerCase.equals("<u>")) {
                                                    wccVar2 = new wdc();
                                                    str5 = "u";
                                                } else {
                                                    if (lowerCase.equals("<s>") || lowerCase.equals("<del>") || lowerCase.equals("<strike>")) {
                                                        i3 = i7;
                                                        wccVar2 = new tdc();
                                                    } else if (lowerCase.equals("<spoiler>") || lowerCase.equals("<tg-spoiler>")) {
                                                        i3 = i7;
                                                        bdcVar = new sdc();
                                                        str2 = "spoiler";
                                                    } else {
                                                        if (lowerCase.startsWith("<blockquote")) {
                                                            bdcVar = new zcc();
                                                            bdcVar.collapsed = lowerCase.contains("expandable");
                                                            str5 = "blockquote";
                                                            i3 = i7;
                                                        } else if (lowerCase.startsWith("<a ") || lowerCase.equals("<a>")) {
                                                            i3 = i7;
                                                            bdcVar = new udc();
                                                            String c5 = c(substring, "href");
                                                            bdcVar.url = c5;
                                                            str5 = "a";
                                                        } else {
                                                            str2 = "pre";
                                                            if (lowerCase.equals("<pre>")) {
                                                                bdcVar = new rdc();
                                                                bdcVar.language = "";
                                                                i3 = i7;
                                                            } else if (lowerCase.startsWith("<code")) {
                                                                tc6 tc6Var2 = arrayList2.isEmpty() ? null : (tc6) b50.g(z2 ? 1 : 0, arrayList2);
                                                                if (tc6Var2 != null && tc6Var2.a.equals("pre") && tc6Var2.b == length2) {
                                                                    String c6 = c(substring, "class");
                                                                    if (c6 != null && c6.startsWith("language-")) {
                                                                        c6 = c6.substring(9);
                                                                    }
                                                                    if (c6 != null && (wccVar = tc6Var2.c) != null) {
                                                                        wccVar.language = c6;
                                                                    }
                                                                } else {
                                                                    wccVar2 = new edc();
                                                                }
                                                                str5 = "code";
                                                            } else if (lowerCase.startsWith("<emoji")) {
                                                                String c7 = c(substring, "doc-id");
                                                                try {
                                                                    fdc fdcVar = new fdc();
                                                                    i3 = i7;
                                                                    try {
                                                                        fdcVar.document_id = Long.parseLong(c7);
                                                                        wccVar2 = fdcVar;
                                                                    } catch (Exception unused3) {
                                                                    }
                                                                } catch (Exception unused4) {
                                                                    i3 = i7;
                                                                }
                                                                str5 = "emoji";
                                                            } else {
                                                                i3 = i7;
                                                                z3 = i(lowerCase.substring(1, lowerCase.length() - 1).trim());
                                                                if (!z3) {
                                                                }
                                                            }
                                                        }
                                                        str2 = str5;
                                                    }
                                                    bdcVar = wccVar2;
                                                    str2 = str5;
                                                }
                                                i3 = i7;
                                                bdcVar = wccVar2;
                                                str2 = str5;
                                            }
                                            arrayList2.add(new tc6(str2, length2, bdcVar));
                                            z3 = true;
                                            if (!z3) {
                                            }
                                        }
                                    }
                                    z3 = z2;
                                    i3 = i7;
                                    if (!z3) {
                                    }
                                }
                                length = i2;
                                c3 = '&';
                                i6 = 62;
                                c4 = '<';
                            }
                            sc6Var = null;
                            if (sc6Var == null) {
                            }
                            length = i2;
                            c3 = '&';
                            i6 = 62;
                            c4 = '<';
                        }
                        i2 = length;
                        sc6Var = null;
                        if (sc6Var == null) {
                        }
                        length = i2;
                        c3 = '&';
                        i6 = 62;
                        c4 = '<';
                    }
                    i2 = length;
                    z2 = true;
                    sc6Var = null;
                    if (sc6Var == null) {
                    }
                    length = i2;
                    c3 = '&';
                    i6 = 62;
                    c4 = '<';
                } else {
                    i2 = length;
                }
                c = '<';
                i6 = 62;
                c2 = '&';
                sb.append(charAt);
                i5++;
            } else {
                i2 = length;
                if (charAt != c3) {
                    c2 = c3;
                    c = '<';
                    i6 = 62;
                } else if (str3.startsWith("&lt;", i5)) {
                    sb.append('<');
                    i5 += 4;
                    c4 = '<';
                    length = i2;
                    c3 = '&';
                    i6 = 62;
                } else {
                    c = '<';
                    if (str3.startsWith("&gt;", i5)) {
                        i6 = 62;
                        sb.append('>');
                        i5 += 4;
                        c4 = '<';
                        length = i2;
                        c3 = '&';
                    } else {
                        i6 = 62;
                        if (str3.startsWith("&amp;", i5)) {
                            c2 = '&';
                            sb.append('&');
                            i5 += 5;
                        } else {
                            c2 = '&';
                            if (str3.startsWith("&quot;", i5)) {
                                sb.append('\"');
                                i5 += 6;
                            }
                        }
                    }
                }
                sb.append(charAt);
                i5++;
            }
            char c8 = c2;
            c4 = c;
            c3 = c8;
            length = i2;
        }
        for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
            tc6 tc6Var3 = (tc6) arrayList2.get(size3);
            int length3 = sb.length();
            wcc wccVar4 = tc6Var3.c;
            if (wccVar4 != null && length3 > (i = tc6Var3.b)) {
                wccVar4.offset = i;
                wccVar4.length = length3 - i;
                arrayList3.add(wccVar4);
            }
        }
        h1dVar.text = sb.toString();
        h1dVar.entities = arrayList3;
        a(h1dVar);
        return h1dVar;
    }

    public static boolean h(wcc wccVar) {
        return (wccVar instanceof ydc) || (wccVar instanceof ndc) || (wccVar instanceof jdc) || (wccVar instanceof cdc);
    }

    public static boolean i(String str) {
        if (str.isEmpty()) {
            return false;
        }
        int indexOf = str.indexOf(32);
        if (indexOf > 0) {
            str = str.substring(0, indexOf);
        }
        switch (str) {
            case "spoiler":
            case "strike":
            case "strong":
            case "a":
            case "b":
            case "i":
            case "s":
            case "u":
            case "em":
            case "nl":
            case "bqe":
            case "del":
            case "pre":
            case "code":
            case "emoji":
            case "tg-spoiler":
            case "blockquote":
                return true;
            default:
                return str.length() >= 2 && str.length() <= 4 && Character.isLetter(str.charAt(0)) && TextUtils.isDigitsOnly(str.substring(1));
        }
    }

    public static String j(wcc wccVar) {
        if (wccVar instanceof bdc) {
            return "<b>";
        }
        if (wccVar instanceof mdc) {
            return "<i>";
        }
        if (wccVar instanceof wdc) {
            return "<u>";
        }
        if (wccVar instanceof tdc) {
            return "<s>";
        }
        if (wccVar instanceof sdc) {
            return "<spoiler>";
        }
        if (wccVar instanceof zcc) {
            return wccVar.collapsed ? "<blockquote expandable>" : "<blockquote>";
        }
        if (wccVar instanceof udc) {
            StringBuilder sb = new StringBuilder("<a href=\"");
            String str = wccVar.url;
            return b50.k(sb, str != null ? str.replace("\"", "%22") : "", "\">");
        }
        if (wccVar instanceof edc) {
            return "<code>";
        }
        if (!(wccVar instanceof rdc)) {
            return wccVar instanceof fdc ? tm6.s(new StringBuilder("<emoji doc-id=\""), ((fdc) wccVar).document_id, "\">") : "";
        }
        if (TextUtils.isEmpty(wccVar.language)) {
            return "<pre>";
        }
        return "<pre><code class=\"language-" + wccVar.language.replace("\"", "") + "\">";
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c5, code lost:
    
        if (r10 <= r15) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ug0 k(rc6 rc6Var, TextPaint textPaint, int i) {
        String str;
        ug0 ug0Var = new ug0();
        ug0Var.d = rc6Var.a;
        ug0Var.a = rc6Var.b;
        h1d h1dVar = rc6Var.c;
        h1d h1dVar2 = rc6Var.h;
        if (h1dVar != null && h1dVar2 != null && rc6Var.e >= 0 && (str = h1dVar2.text) != null) {
            String str2 = h1dVar.text;
            if (str2 == null) {
                str2 = "";
            }
            int min = Math.min(rc6Var.g, str.length());
            int max = Math.max(0, Math.min(rc6Var.e, min));
            int max2 = Math.max(max, Math.min(rc6Var.f, min));
            int max3 = Math.max(0, Math.min(rc6Var.d, str2.length()));
            String substring = str2.substring(max3);
            boolean z = true;
            StaticLayout build = StaticLayout.Builder.obtain(substring, 0, substring.length(), textPaint, Math.max(1, i)).setBreakStrategy(0).setHyphenationFrequency(0).build();
            String substring2 = str.substring(max, max2);
            StaticLayout build2 = StaticLayout.Builder.obtain(substring2, 0, substring2.length(), textPaint, Math.max(1, i)).setBreakStrategy(0).setHyphenationFrequency(0).build();
            if (build.getLineCount() <= build2.getLineCount()) {
                if (build.getLineCount() == build2.getLineCount()) {
                    float f = 0.0f;
                    float f2 = 0.0f;
                    for (int i2 = 0; i2 < build.getLineCount(); i2++) {
                        f2 = Math.max(f2, build.getLineWidth(i2));
                    }
                    for (int i3 = 0; i3 < build2.getLineCount(); i3++) {
                        f = Math.max(f, build2.getLineWidth(i3));
                    }
                }
                z = false;
            }
            StringBuilder sb = new StringBuilder((str2.length() + min) - max);
            ArrayList<wcc> arrayList = new ArrayList<>();
            b(sb, arrayList, h1dVar, 0, max3);
            if (z) {
                b(sb, arrayList, h1dVar, max3, str2.length());
                ug0Var.a = sb.length();
            } else {
                ug0Var.a = sb.length();
                b(sb, arrayList, h1dVar2, max, max2);
            }
            b(sb, arrayList, h1dVar2, max2, min);
            h1d h1dVar3 = new h1d();
            ug0Var.d = h1dVar3;
            h1dVar3.text = sb.toString();
            ((h1d) ug0Var.d).entities = arrayList;
            ug0Var.b = max3;
            ug0Var.c = Math.max(build.getLineCount(), build2.getLineCount());
        }
        return ug0Var;
    }

    public static ArrayList l(String str, ArrayList arrayList, int i, int i2) {
        int i3;
        ArrayList arrayList2 = new ArrayList();
        while (i < i2) {
            if (str.charAt(i) == '\n') {
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        wcc wccVar = (wcc) obj;
                        if (wccVar == null || !m(wccVar) || (i3 = wccVar.offset) >= i || i >= i3 + wccVar.length) {
                        }
                    }
                }
                int i5 = i;
                while (i5 < i2 && str.charAt(i5) == '\n') {
                    i5++;
                }
                arrayList2.add(new int[]{i, i5});
                i = i5;
            }
            i++;
        }
        return arrayList2;
    }

    public static boolean m(wcc wccVar) {
        return (wccVar instanceof bdc) || (wccVar instanceof mdc) || (wccVar instanceof wdc) || (wccVar instanceof tdc) || (wccVar instanceof sdc) || (wccVar instanceof zcc) || (wccVar instanceof udc) || (wccVar instanceof edc) || (wccVar instanceof rdc) || (wccVar instanceof fdc);
    }

    public static String n(String str, ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3;
        h1d h1dVar;
        ArrayList<wcc> arrayList4;
        int i;
        int i2;
        if (str == null) {
            return "";
        }
        if (arrayList2 == null) {
            arrayList3 = new ArrayList();
        } else {
            h1d h1dVar2 = new h1d();
            h1dVar2.text = str;
            h1dVar2.entities = new ArrayList<>();
            if (arrayList != null) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    wcc wccVar = (wcc) obj;
                    if (wccVar != null) {
                        h1dVar2.entities.add(wccVar);
                    }
                }
            }
            a(h1dVar2);
            ArrayList arrayList5 = new ArrayList();
            ArrayList<wcc> arrayList6 = h1dVar2.entities;
            int size2 = arrayList6.size();
            int i4 = 0;
            while (i4 < size2) {
                wcc wccVar2 = arrayList6.get(i4);
                i4++;
                wcc wccVar3 = wccVar2;
                int i5 = wccVar3.offset;
                int i6 = wccVar3.length + i5;
                if (h(wccVar3) && i5 >= 0 && i6 > i5 && i6 <= str.length()) {
                    ArrayList<wcc> arrayList7 = h1dVar2.entities;
                    int size3 = arrayList7.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size3) {
                            h1dVar = h1dVar2;
                            arrayList4 = arrayList6;
                            arrayList5.add(wccVar3);
                            break;
                        }
                        wcc wccVar4 = arrayList7.get(i7);
                        i7++;
                        wcc wccVar5 = wccVar4;
                        if (wccVar5 != wccVar3 && (m(wccVar5) || h(wccVar5))) {
                            int i8 = wccVar5.offset;
                            h1dVar = h1dVar2;
                            int i9 = wccVar5.length + i8;
                            if (i9 > i5 && i8 < i6) {
                                arrayList4 = arrayList6;
                                if ((wccVar5 instanceof udc) || (wccVar5 instanceof edc) || (wccVar5 instanceof rdc) || (wccVar5 instanceof fdc) || ((h(wccVar5) && (i8 < i5 || (i8 == i5 && i9 > i6))) || i8 > i5 || i9 < i6)) {
                                    break;
                                }
                                h1dVar2 = h1dVar;
                                arrayList6 = arrayList4;
                            } else {
                                h1dVar2 = h1dVar;
                            }
                        }
                    }
                    h1dVar2 = h1dVar;
                    arrayList6 = arrayList4;
                }
            }
            Collections.sort(arrayList5, new ia6((byte) 5));
            for (int size4 = arrayList5.size() - 1; size4 > 0; size4--) {
                int i10 = size4 - 1;
                if (((wcc) arrayList5.get(size4)).offset < ((wcc) arrayList5.get(i10)).offset + ((wcc) arrayList5.get(i10)).length) {
                    arrayList5.remove(size4);
                }
            }
            arrayList3 = arrayList5;
        }
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        byte b = 4;
        if (arrayList != null) {
            int size5 = arrayList.size();
            int i11 = 0;
            while (i11 < size5) {
                Object obj2 = arrayList.get(i11);
                i11++;
                wcc wccVar6 = (wcc) obj2;
                if (wccVar6 != null && m(wccVar6) && wccVar6.length > 0 && (i2 = wccVar6.offset) >= 0 && i2 < str.length()) {
                    arrayList9.add(wccVar6);
                }
            }
            Collections.sort(arrayList9, new ia6(b));
        }
        StringBuilder sb = new StringBuilder(str.length() + (arrayList9.size() << 4));
        ArrayList arrayList10 = new ArrayList();
        int length = str.length();
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i12 <= length) {
            int size6 = arrayList10.size();
            int i15 = 0;
            while (true) {
                if (i15 >= size6) {
                    i = i14;
                    break;
                }
                Object obj3 = arrayList10.get(i15);
                i15++;
                wcc wccVar7 = (wcc) obj3;
                if (Math.min(length, wccVar7.offset + wccVar7.length) == i12) {
                    ArrayList arrayList11 = new ArrayList();
                    int size7 = arrayList10.size();
                    int i16 = 0;
                    while (true) {
                        if (i16 >= arrayList10.size()) {
                            break;
                        }
                        wcc wccVar8 = (wcc) arrayList10.get(i16);
                        if (Math.min(length, wccVar8.offset + wccVar8.length) == i12) {
                            size7 = i16;
                            break;
                        }
                        i16++;
                    }
                    int size8 = arrayList10.size() - 1;
                    while (size8 >= size7) {
                        wcc wccVar9 = (wcc) arrayList10.remove(size8);
                        sb.append(d(wccVar9));
                        int i17 = i14;
                        if (Math.min(length, wccVar9.offset + wccVar9.length) != i12) {
                            arrayList11.add(0, wccVar9);
                        }
                        size8--;
                        i14 = i17;
                    }
                    i = i14;
                    int size9 = arrayList11.size();
                    int i18 = 0;
                    while (i18 < size9) {
                        Object obj4 = arrayList11.get(i18);
                        i18++;
                        wcc wccVar10 = (wcc) obj4;
                        sb.append(j(wccVar10));
                        arrayList10.add(wccVar10);
                    }
                }
            }
            if (i12 == length) {
                break;
            }
            int i19 = i;
            while (i19 < arrayList9.size() && ((wcc) arrayList9.get(i19)).offset == i12) {
                int i20 = i19 + 1;
                wcc wccVar11 = (wcc) arrayList9.get(i19);
                sb.append(j(wccVar11));
                arrayList10.add(wccVar11);
                i19 = i20;
            }
            if (i13 < arrayList3.size() && ((wcc) arrayList3.get(i13)).offset == i12) {
                int i21 = i13 + 1;
                wcc wccVar12 = (wcc) arrayList3.get(i13);
                int size10 = arrayList8.size();
                if (size10 < 16 || sb.length() - ((Integer) arrayList8.get(size10 - 16)).intValue() >= 520) {
                    arrayList8.add(Integer.valueOf(sb.length()));
                    sb.append("<a href=\"");
                    sb.append(arrayList2.size());
                    sb.append("\" />");
                    arrayList2.add(new sc6(str.substring(i12, wccVar12.length + i12), wccVar12));
                    i12 += wccVar12.length - 1;
                    i13 = i21;
                    i12++;
                    i14 = i19;
                } else {
                    i13 = i21;
                }
            }
            char charAt = str.charAt(i12);
            if (charAt == '<') {
                sb.append("&lt;");
            } else if (charAt == '>') {
                sb.append("&gt;");
            } else if (charAt == '&') {
                sb.append("&amp;");
            } else {
                sb.append(charAt);
            }
            i12++;
            i14 = i19;
        }
        for (int size11 = arrayList10.size() - 1; size11 >= 0; size11--) {
            sb.append(d((wcc) arrayList10.get(size11)));
        }
        return sb.toString();
    }

    public static float o(String str) {
        if ("zh".equals(str)) {
            return 0.33f;
        }
        if ("ko".equals(str)) {
            return 0.55f;
        }
        return ("ar".equals(str) || "fa".equals(str)) ? 0.9f : 1.0f;
    }
}
