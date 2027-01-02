// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import j$.util.Comparator$-CC;
import j$.util.DesugarCollections;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class cn6 {
    public static final Pattern a = Pattern.compile("^\\[\\^([^\\]]+)\\]:[ \\t]*(.*)$");
    public static final Pattern b = Pattern.compile("\\[\\^([^\\]]+)\\]");
    public static final Pattern c = Pattern.compile("^(\\d+)[.)]\\s");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b7, code lost:
    
        if (r5.equals("py") == false) goto L71;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(String str) {
        char c2 = '\t';
        int indexOf = str.indexOf(9);
        if (indexOf >= 0) {
            str = str.substring(0, indexOf);
        }
        String trim = str.trim();
        int lastIndexOf = trim.lastIndexOf(32);
        if (lastIndexOf >= 0) {
            trim = trim.substring(lastIndexOf + 1);
        }
        int lastIndexOf2 = trim.lastIndexOf(46);
        if (lastIndexOf2 < 0 || lastIndexOf2 < trim.lastIndexOf(47)) {
            return "";
        }
        String lowerCase = trim.substring(lastIndexOf2 + 1).toLowerCase();
        lowerCase.getClass();
        switch (lowerCase.hashCode()) {
            case -1237894073:
                if (lowerCase.equals("gradle")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case jq7.o1 /* 104 */:
                if (lowerCase.equals("h")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case jq7.t1 /* 109 */:
                if (lowerCase.equals("m")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 3168:
                if (lowerCase.equals("cc")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 3184:
                if (lowerCase.equals("cs")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 3328:
                if (lowerCase.equals("hh")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 3433:
                if (lowerCase.equals("kt")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case 3479:
                if (lowerCase.equals("md")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case 3488:
                if (lowerCase.equals("mm")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case 3593:
                break;
            case 3632:
                if (lowerCase.equals("rb")) {
                    c2 = '\n';
                    break;
                }
                c2 = 65535;
                break;
            case 3649:
                if (lowerCase.equals("rs")) {
                    c2 = 11;
                    break;
                }
                c2 = 65535;
                break;
            case 3669:
                if (lowerCase.equals("sh")) {
                    c2 = '\f';
                    break;
                }
                c2 = 65535;
                break;
            case 98979:
                if (lowerCase.equals("cxx")) {
                    c2 = '\r';
                    break;
                }
                c2 = 65535;
                break;
            case 103528:
                if (lowerCase.equals("hpp")) {
                    c2 = 14;
                    break;
                }
                c2 = 65535;
                break;
            case 103649:
                if (lowerCase.equals("htm")) {
                    c2 = 15;
                    break;
                }
                c2 = 65535;
                break;
            case 106538:
                if (lowerCase.equals("kts")) {
                    c2 = 16;
                    break;
                }
                c2 = 65535;
                break;
            case 119768:
                if (lowerCase.equals("yml")) {
                    c2 = 17;
                    break;
                }
                c2 = 65535;
                break;
            case 120911:
                if (lowerCase.equals("zsh")) {
                    c2 = 18;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
                return "groovy";
            case 1:
                return "c";
            case 2:
            case '\b':
                return "objectivec";
            case 3:
            case 5:
            case '\r':
            case 14:
                return "cpp";
            case 4:
                return "csharp";
            case 6:
            case 16:
                return "kotlin";
            case 7:
                return "markdown";
            case '\t':
                return "python";
            case '\n':
                return "ruby";
            case 11:
                return "rust";
            case '\f':
            case 18:
                return "bash";
            case 15:
                return "html";
            case 17:
                return "yaml";
            default:
                return lowerCase;
        }
    }

    public static qrc b(qrc qrcVar) {
        if (qrcVar == null) {
            return null;
        }
        if (m(qrcVar) <= 8192) {
            return qrcVar;
        }
        String o = o(qrcVar);
        return l(o.substring(0, Math.min(o.length(), TLObject.FLAG_13)));
    }

    public static void c(ArrayList arrayList, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            uj5 uj5Var = (uj5) it.next();
            arrayList.add(uj5Var);
            ArrayList arrayList2 = uj5Var.f;
            c(arrayList, arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2));
        }
    }

    public static hdd d(n57 n57Var) {
        String str;
        dsb I0;
        File f;
        dsb I02;
        File f2;
        boolean g = g(n57Var);
        a9c a9cVar = n57Var.k;
        str = "";
        if (g) {
            if (a9cVar != null && (I02 = n57Var.I0()) != null && (f2 = f(n57Var)) != null && f2.length() <= 2097152) {
                jsb jsbVar = (jsb) pm.W(jsb.class, I02.attributes);
                String str2 = jsbVar != null ? jsbVar.file_name : null;
                hdd hddVar = new hdd();
                hddVar.url = str2 == null ? "" : str2;
                hddVar.display_url = str2 == null ? "" : str2;
                if (!TextUtils.isEmpty(str2)) {
                    hddVar.title = str2;
                }
                flc flcVar = new flc();
                flcVar.local = f2;
                flcVar.url = hddVar.url;
                try {
                    StringBuilder sb = new StringBuilder();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(f2), StandardCharsets.UTF_8));
                    int i = 0;
                    int i2 = 0;
                    dkc dkcVar = null;
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            if (readLine.length() > 400) {
                                readLine = readLine.substring(0, 400) + "…";
                            }
                            boolean z = readLine.startsWith("diff ") || readLine.startsWith("Index: ");
                            boolean startsWith = readLine.startsWith("@@");
                            if (i > 0 && (z || i >= 160 || (i >= 80 && startsWith))) {
                                ArrayList<oic> arrayList = flcVar.blocks;
                                dkc dkcVar2 = new dkc();
                                dkcVar2.text = l(sb.toString());
                                dkcVar2.language = str;
                                dkcVar2.diff = true;
                                if (dkcVar != null) {
                                    dkcVar.continuesNext = true;
                                    dkcVar2.continuesPrev = true;
                                }
                                arrayList.add(dkcVar2);
                                sb.setLength(0);
                                i = 0;
                                dkcVar = dkcVar2;
                            }
                            if (z) {
                                str = a(readLine);
                            } else if (readLine.startsWith("+++ ") && !readLine.startsWith("+++ /dev/null")) {
                                str = a(readLine);
                            }
                            if (i > 0) {
                                sb.append('\n');
                            }
                            sb.append(readLine);
                            i++;
                            int length = readLine.length();
                            for (int i3 = 0; i3 < readLine.length(); i3++) {
                                if (readLine.charAt(i3) == '\t') {
                                    length += 3;
                                }
                            }
                            i2 = Math.max(i2, length);
                        } finally {
                        }
                    }
                    bufferedReader.close();
                    if (i > 0) {
                        ArrayList<oic> arrayList2 = flcVar.blocks;
                        dkc dkcVar3 = new dkc();
                        dkcVar3.text = l(sb.toString());
                        dkcVar3.language = str;
                        dkcVar3.diff = true;
                        if (dkcVar != null) {
                            dkcVar.continuesNext = true;
                            dkcVar3.continuesPrev = true;
                        }
                        arrayList2.add(dkcVar3);
                    }
                    if (!flcVar.blocks.isEmpty()) {
                        int i4 = 0;
                        for (int i5 = 0; i5 < flcVar.blocks.size(); i5++) {
                            i4 += o(flcVar.blocks.get(i5).text).length();
                        }
                        for (int i6 = 0; i6 < flcVar.blocks.size(); i6++) {
                            ((dkc) flcVar.blocks.get(i6)).codeLength = i4;
                            ((dkc) flcVar.blocks.get(i6)).diffColumns = i2;
                        }
                        hddVar.cached_page = flcVar;
                        return hddVar;
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                    return null;
                }
            }
        } else if (a9cVar != null && (I0 = n57Var.I0()) != null && (f = f(n57Var)) != null && f.length() <= 65536) {
            jsb jsbVar2 = (jsb) pm.W(jsb.class, I0.attributes);
            String str3 = jsbVar2 != null ? jsbVar2.file_name : null;
            hdd hddVar2 = new hdd();
            hddVar2.url = str3 == null ? "" : str3;
            hddVar2.display_url = str3 != null ? str3 : "";
            if (!TextUtils.isEmpty(str3)) {
                hddVar2.title = str3;
            }
            flc flcVar2 = new flc();
            flcVar2.local = f;
            flcVar2.url = hddVar2.url;
            try {
                FileInputStream fileInputStream = new FileInputStream(f);
                try {
                    byte[] bArr = new byte[(int) f.length()];
                    fileInputStream.read(bArr);
                    String str4 = new String(bArr, StandardCharsets.UTF_8);
                    fileInputStream.close();
                    if (str4.length() <= 65536) {
                        String k = k(str4, flcVar2.blocks);
                        if (!TextUtils.isEmpty(k)) {
                            hddVar2.title = k;
                        }
                        hddVar2.cached_page = flcVar2;
                        return hddVar2;
                    }
                } finally {
                }
            } catch (Exception e2) {
                xc4.g(e2, true);
            }
        }
        return null;
    }

    public static int e(int i, CharSequence charSequence) {
        char charAt;
        if (i >= charSequence.length() || (charAt = charSequence.charAt(i)) == '\n' || charAt == ' ') {
            return 0;
        }
        if (charAt != '+' && charAt != '-') {
            return 3;
        }
        int i2 = i + 3;
        if (i2 < charSequence.length() && charSequence.charAt(i + 1) == charAt && charSequence.charAt(i + 2) == charAt && charSequence.charAt(i2) == ' ') {
            return 3;
        }
        return charAt == '+' ? 1 : 2;
    }

    public static File f(n57 n57Var) {
        a9c a9cVar = n57Var.k;
        int i = n57Var.K1;
        File file = !TextUtils.isEmpty(a9cVar.attachPath) ? new File(n57Var.k.attachPath) : null;
        if (file == null || !file.exists()) {
            sc4.I(i);
            file = sc4.P(n57Var.k, false, true);
        }
        if (file == null || !file.exists()) {
            sc4.I(i);
            file = sc4.P(n57Var.k, true, true);
        }
        if (file == null || !file.exists()) {
            return null;
        }
        return file;
    }

    public static boolean g(n57 n57Var) {
        String U0 = n57Var.U0();
        if ("diff".equalsIgnoreCase(U0) || "patch".equalsIgnoreCase(U0)) {
            return true;
        }
        String y1 = n57Var.y1();
        if (y1 == null) {
            return false;
        }
        String lowerCase = y1.toLowerCase();
        return lowerCase.startsWith("text/x-diff") || lowerCase.startsWith("text/x-patch");
    }

    public static lsc h(String str) {
        lsc lscVar = new lsc();
        String trim = str == null ? "" : str.trim();
        lscVar.source = trim;
        lscVar.tried = true;
        c16 a2 = c16.a(trim, pm.M(20.0f), true);
        if (a2 != null) {
            lscVar.w = a2.b;
            lscVar.h = a2.c;
            lscVar.depth = a2.d;
            lscVar.bitmap = a2.a;
        }
        return lscVar;
    }

    public static qrc i(qrc qrcVar) {
        if (qrcVar == null) {
            return null;
        }
        if (qrcVar instanceof asc) {
            asc ascVar = (asc) qrcVar;
            for (int i = 0; i < ascVar.texts.size(); i++) {
                ArrayList<qrc> arrayList = ascVar.texts;
                arrayList.set(i, i(arrayList.get(i)));
            }
            return ascVar;
        }
        if (!(qrcVar instanceof bn6)) {
            qrc qrcVar2 = qrcVar.text;
            if (qrcVar2 != null) {
                qrcVar.text = i(qrcVar2);
            }
            return qrcVar;
        }
        bn6 bn6Var = (bn6) qrcVar;
        qrc i2 = i(bn6Var.text);
        int i3 = bn6Var.a;
        if ((i3 & 4) != 0) {
            gsc gscVar = new gsc();
            gscVar.text = i2;
            i2 = gscVar;
        }
        if ((i3 & 32) != 0) {
            rsc rscVar = new rsc();
            rscVar.text = i2;
            i2 = rscVar;
        }
        if ((i3 & 16) != 0) {
            vsc vscVar = new vsc();
            vscVar.text = i2;
            i2 = vscVar;
        }
        if ((i3 & 64) != 0) {
            ksc kscVar = new ksc();
            kscVar.text = i2;
            i2 = kscVar;
        }
        if ((i3 & 128) != 0) {
            ssc sscVar = new ssc();
            sscVar.text = i2;
            i2 = sscVar;
        }
        if ((i3 & 256) != 0) {
            tsc tscVar = new tsc();
            tscVar.text = i2;
            i2 = tscVar;
        }
        if ((i3 & 2) != 0) {
            jsc jscVar = new jsc();
            jscVar.text = i2;
            i2 = jscVar;
        }
        if ((i3 & 1) == 0) {
            return i2;
        }
        wrc wrcVar = new wrc();
        wrcVar.text = i2;
        return wrcVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x028c A[LOOP:6: B:115:0x028a->B:116:0x028c, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static qrc j(qrc qrcVar) {
        qrc ascVar;
        int i;
        char c2;
        psc pscVar;
        String str;
        if (qrcVar == null) {
            return null;
        }
        if (qrcVar instanceof asc) {
            asc ascVar2 = (asc) qrcVar;
            for (int i2 = 0; i2 < ascVar2.texts.size(); i2++) {
                ArrayList<qrc> arrayList = ascVar2.texts;
                arrayList.set(i2, j(arrayList.get(i2)));
            }
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            fn6 fn6Var = new fn6(new cj2((byte) 22), new kfi());
            ArrayList<qrc> arrayList4 = ascVar2.texts;
            int size = arrayList4.size();
            int i3 = 0;
            while (i3 < size) {
                int i4 = i3 + 1;
                qrc qrcVar2 = arrayList4.get(i3);
                if ((qrcVar2 instanceof psc) && (str = (pscVar = (psc) qrcVar2).text_plain) != null && str.length() >= 2 && str.charAt(0) == '<' && str.charAt(str.length() - 1) == '>') {
                    int length = sb.length();
                    try {
                        fn6Var.b(sb, ((psc) qrcVar2).text_plain);
                    } catch (Throwable th) {
                        xc4.g(th, true);
                        sb.append(pscVar.text_plain);
                    }
                    int length2 = sb.length();
                    if (length2 > length) {
                        arrayList2.add(l(sb.substring(length, length2)));
                        arrayList3.add(new int[]{length, length2});
                    }
                } else {
                    String o = o(qrcVar2);
                    int length3 = sb.length();
                    sb.append(o);
                    int length4 = sb.length();
                    arrayList2.add(qrcVar2);
                    arrayList3.add(new int[]{length3, length4});
                }
                i3 = i4;
            }
            ArrayList arrayList5 = new ArrayList();
            int i5 = -1;
            try {
                int length5 = sb.length();
                ArrayList arrayList6 = fn6Var.a;
                if (arrayList6.size() > 0) {
                    if (length5 > -1) {
                        int size2 = arrayList6.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList6.get(i6);
                            i6++;
                            vj5 vj5Var = (vj5) obj;
                            if (vj5Var.d <= -1) {
                                vj5Var.d = length5;
                            }
                        }
                    }
                    arrayList5.addAll(DesugarCollections.unmodifiableList(arrayList6));
                    arrayList6.clear();
                } else {
                    arrayList5.addAll(Collections.EMPTY_LIST);
                }
            } catch (Throwable th2) {
                xc4.g(th2, true);
            }
            try {
                int length6 = sb.length();
                uj5 uj5Var = fn6Var.b;
                while (true) {
                    uj5 uj5Var2 = uj5Var.e;
                    if (uj5Var2 == null) {
                        break;
                    }
                    uj5Var = uj5Var2;
                }
                if (length6 > -1) {
                    uj5Var.b(length6);
                }
                ArrayList arrayList7 = uj5Var.f;
                List unmodifiableList = arrayList7 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList7);
                if (unmodifiableList.size() > 0) {
                    c(arrayList5, unmodifiableList);
                } else {
                    c(arrayList5, Collections.EMPTY_LIST);
                }
                fn6Var.b = new uj5("", 0, Collections.EMPTY_MAP, null);
            } catch (Throwable th3) {
                xc4.g(th3, true);
            }
            Collections.sort(arrayList5, Comparator$-CC.comparingInt(new vn((byte) 7)));
            int size3 = arrayList5.size();
            int i7 = 0;
            while (i7 < size3) {
                Object obj2 = arrayList5.get(i7);
                i7++;
                wj5 wj5Var = (wj5) obj2;
                int i8 = wj5Var.d;
                if (i8 > i5) {
                    int i9 = wj5Var.b;
                    int i10 = i5;
                    int i11 = i10;
                    for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                        int i13 = ((int[]) arrayList3.get(i12))[0];
                        int i14 = ((int[]) arrayList3.get(i12))[1];
                        if (i13 >= i9 && i14 <= i8) {
                            if (i10 == i5) {
                                i10 = i12;
                            }
                            i11 = i12;
                        }
                    }
                    if (i10 != i5) {
                        if (i10 == i11) {
                            ascVar = (qrc) arrayList2.get(i10);
                        } else {
                            ascVar = new asc();
                            for (int i15 = i10; i15 <= i11; i15++) {
                                ascVar.texts.add((qrc) arrayList2.get(i15));
                            }
                        }
                        String str2 = wj5Var.a;
                        if (str2 != null) {
                            String lowerCase = str2.toLowerCase();
                            lowerCase.getClass();
                            i = 4;
                            switch (lowerCase.hashCode()) {
                                case -891985998:
                                    if (lowerCase.equals("strike")) {
                                        c2 = 0;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case -891980137:
                                    if (lowerCase.equals("strong")) {
                                        c2 = 1;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case jq7.i1 /* 98 */:
                                    if (lowerCase.equals("b")) {
                                        c2 = 2;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case jq7.p1 /* 105 */:
                                    if (lowerCase.equals("i")) {
                                        c2 = 3;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case jq7.z1 /* 115 */:
                                    if (lowerCase.equals("s")) {
                                        c2 = 4;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case jq7.B1 /* 117 */:
                                    if (lowerCase.equals("u")) {
                                        c2 = 5;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case 3240:
                                    if (lowerCase.equals("em")) {
                                        c2 = 6;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case 3712:
                                    if (lowerCase.equals("tt")) {
                                        c2 = 7;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case 99339:
                                    if (lowerCase.equals(TeXSymbolParser.DELIMITER_ATTR)) {
                                        c2 = '\b';
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case 104430:
                                    if (lowerCase.equals("ins")) {
                                        c2 = '\t';
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case 114240:
                                    if (lowerCase.equals("sub")) {
                                        c2 = '\n';
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case 114254:
                                    if (lowerCase.equals("sup")) {
                                        c2 = 11;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case 3059181:
                                    if (lowerCase.equals("code")) {
                                        c2 = '\f';
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case 3344077:
                                    if (lowerCase.equals("mark")) {
                                        c2 = '\r';
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                default:
                                    c2 = 65535;
                                    break;
                            }
                            switch (c2) {
                                case 0:
                                case 4:
                                case '\b':
                                    i = 32;
                                    break;
                                case 1:
                                case 2:
                                    i = 1;
                                    break;
                                case 3:
                                case 6:
                                    i = 2;
                                    break;
                                case 5:
                                case '\t':
                                    i = 16;
                                    break;
                                case '\n':
                                    i = 128;
                                    break;
                                case 11:
                                    i = 256;
                                    break;
                                case '\r':
                                    i = 64;
                                    break;
                            }
                            if (i != 0) {
                                if (ascVar instanceof bn6) {
                                    ((bn6) ascVar).a |= i;
                                } else {
                                    bn6 bn6Var = new bn6();
                                    bn6Var.a = i;
                                    bn6Var.text = ascVar;
                                    ascVar = bn6Var;
                                }
                            }
                            while (i11 >= i10) {
                                arrayList2.remove(i11);
                                arrayList3.remove(i11);
                                i11--;
                            }
                            arrayList2.add(i10, ascVar);
                            arrayList3.add(i10, new int[]{i9, i8});
                            i5 = -1;
                        }
                        i = 0;
                        if (i != 0) {
                        }
                        while (i11 >= i10) {
                        }
                        arrayList2.add(i10, ascVar);
                        arrayList3.add(i10, new int[]{i9, i8});
                        i5 = -1;
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                return new fsc();
            }
            if (arrayList2.size() == 1) {
                qrc qrcVar3 = (qrc) arrayList2.get(0);
                if ((qrcVar3 instanceof psc) || (qrcVar3 instanceof fsc)) {
                    return qrcVar3;
                }
            }
            asc ascVar3 = new asc();
            ascVar3.texts.addAll(arrayList2);
            return ascVar3;
        }
        qrc qrcVar4 = qrcVar;
        while (true) {
            qrc qrcVar5 = qrcVar4.text;
            if (qrcVar5 == null) {
                return qrcVar;
            }
            if (qrcVar5 instanceof asc) {
                qrcVar4.text = j(qrcVar5);
                return qrcVar;
            }
            qrcVar4 = qrcVar5;
        }
    }

    public static String k(String str, ArrayList arrayList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String[] split = str.split("\n", -1);
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < split.length) {
            Matcher matcher = a.matcher(split[i]);
            if (matcher.matches()) {
                String group = matcher.group(1);
                StringBuilder sb2 = new StringBuilder(matcher.group(2));
                while (true) {
                    i++;
                    while (i < split.length) {
                        String str2 = split[i];
                        if (str2.startsWith("    ") || str2.startsWith("\t")) {
                            sb2.append('\n');
                            sb2.append(str2.startsWith("\t") ? str2.substring(1) : str2.substring(4));
                        } else {
                            if (!str2.trim().isEmpty()) {
                                break;
                            }
                            int i2 = i + 1;
                            int i3 = i2;
                            while (i3 < split.length && split[i3].trim().isEmpty()) {
                                i3++;
                            }
                            if (i3 >= split.length || (!split[i3].startsWith("    ") && !split[i3].startsWith("\t"))) {
                                break;
                            }
                            sb2.append('\n');
                            i = i2;
                        }
                    }
                    break;
                }
                linkedHashMap.put(group, sb2.toString().trim());
            } else {
                sb.append(split[i]);
                if (i < split.length - 1) {
                    sb.append('\n');
                }
                i++;
            }
        }
        Matcher matcher2 = b.matcher(sb.toString());
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher2.find()) {
            String group2 = matcher2.group(1);
            matcher2.appendReplacement(stringBuffer, Matcher.quoteReplacement("<sup>[\\[" + group2 + "\\]](#fn-" + group2 + ")</sup>"));
        }
        matcher2.appendTail(stringBuffer);
        String stringBuffer2 = stringBuffer.toString();
        List<q74> asList = Arrays.asList(new kab((byte) 0), new kab((byte) 1));
        Pattern pattern = gn6.j;
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        arrayList2.addAll(Arrays.asList(new qc0(), new rf0(), new sf0(), new cg0((byte) 0), new bj2(), new s34(), new tj5(), new an7(), new cg0((byte) 1)));
        arrayList3.addAll(Arrays.asList(new sy((byte) 0), new sy((byte) 1)));
        pm.M(18.0f);
        Executors.newCachedThreadPool();
        new Handler(Looper.getMainLooper());
        new HashMap(3);
        arrayList2.add(new lw5());
        arrayList2.add(new an6());
        ll2 ll2Var = new ll2((byte) 11);
        if (asList == null) {
            tag.j("extensions must not be null");
            return null;
        }
        for (q74 q74Var : asList) {
            if (q74Var instanceof kab) {
                switch (((kab) q74Var).a) {
                    case 0:
                        ((ArrayList) ll2Var.b).add(new jab());
                        break;
                    default:
                        ((ArrayList) ll2Var.d).add(new cm0((byte) 7));
                        break;
                }
            }
        }
        ll2Var.f = new nf3(arrayList2, arrayList3, false, (byte) 20);
        ((ArrayList) ll2Var.d).add(new cm0((byte) 5));
        f8a f8aVar = new f8a();
        ArrayList arrayList4 = (ArrayList) ll2Var.d;
        LinkedHashSet linkedHashSet = (LinkedHashSet) ll2Var.e;
        LinkedHashSet linkedHashSet2 = cq3.p;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.addAll(arrayList4);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList5.add(cq3.q.get((Class) it.next()));
        }
        f8aVar.a = arrayList5;
        er5 er5Var = (nf3) ll2Var.f;
        if (er5Var == null) {
            er5Var = new hjh((byte) 24);
        }
        f8aVar.c = er5Var;
        f8aVar.d = (ArrayList) ll2Var.c;
        ArrayList arrayList6 = (ArrayList) ll2Var.b;
        f8aVar.b = arrayList6;
        er5Var.d(new cu3(arrayList6, Collections.EMPTY_MAP, false, (byte) 14));
        ArrayDeque arrayDeque = new ArrayDeque();
        String str3 = null;
        boolean z = false;
        for (String str4 : stringBuffer2.split("\n", -1)) {
            int i4 = 0;
            while (i4 < str4.length() && i4 < 3 && str4.charAt(i4) == ' ') {
                i4++;
            }
            String substring = str4.substring(i4);
            if (!z) {
                String str5 = "```";
                if (!substring.startsWith("```")) {
                    str5 = "~~~";
                    if (!substring.startsWith("~~~")) {
                        Matcher matcher3 = c.matcher(str4);
                        if (matcher3.find()) {
                            arrayDeque.add(matcher3.group(1));
                        }
                    }
                }
                z = true;
                str3 = str5;
            } else if (substring.startsWith(str3)) {
                str3 = null;
                z = false;
            }
        }
        ym6 ym6Var = new ym6(arrayList, arrayDeque);
        ym6Var.v(f8aVar.p0(stringBuffer2));
        ym6Var.y();
        if (!linkedHashMap.isEmpty()) {
            ejc ejcVar = new ejc();
            String M0 = md6.M0(2131748833, null);
            wrc wrcVar = new wrc();
            wrcVar.text = l(M0);
            ejcVar.title = wrcVar;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str6 = (String) entry.getKey();
                String str7 = (String) entry.getValue();
                ArrayList arrayList7 = new ArrayList();
                ym6 ym6Var2 = new ym6(arrayList7, new ArrayDeque());
                ym6Var2.v(f8aVar.p0(str7));
                ym6Var2.y();
                qrc ascVar = new asc();
                int size = arrayList7.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList7.get(i5);
                    i5++;
                    oic oicVar = (oic) obj;
                    qrc qrcVar = oicVar instanceof akc ? ((akc) oicVar).text : oicVar instanceof njc ? ((njc) oicVar).text : oicVar instanceof ikc ? ((ikc) oicVar).text : oicVar instanceof mkc ? ((mkc) oicVar).text : null;
                    if (qrcVar != null && !(qrcVar instanceof fsc)) {
                        if (!ascVar.texts.isEmpty()) {
                            ascVar.texts.add(l("\n\n"));
                        }
                        ascVar.texts.add(qrcVar);
                    }
                }
                if (ascVar.texts.isEmpty()) {
                    ascVar = new fsc();
                } else if (ascVar.texts.size() == 1) {
                    ascVar = ascVar.texts.get(0);
                }
                qrc b2 = b(ascVar);
                rrc rrcVar = new rrc();
                rrcVar.name = b50.i("fn-", str6);
                rrcVar.text = b2;
                akc akcVar = new akc();
                String r = vd4.r(str6, ". ");
                wrc wrcVar2 = new wrc();
                wrcVar2.text = l(r);
                qrc[] qrcVarArr = {wrcVar2, rrcVar};
                asc ascVar2 = new asc();
                for (int i6 = 0; i6 < 2; i6++) {
                    ascVar2.texts.add(qrcVarArr[i6]);
                }
                akcVar.text = ascVar2;
                ejcVar.blocks.add(akcVar);
            }
            arrayList.add(ejcVar);
        }
        qrc qrcVar2 = ym6Var.b;
        if (qrcVar2 != null) {
            return o(qrcVar2);
        }
        return null;
    }

    public static psc l(String str) {
        psc pscVar = new psc();
        if (str == null) {
            str = "";
        }
        pscVar.text_plain = str;
        return pscVar;
    }

    public static int m(qrc qrcVar) {
        int i = 0;
        if (qrcVar == null || (qrcVar instanceof fsc)) {
            return 0;
        }
        if (qrcVar instanceof psc) {
            String str = ((psc) qrcVar).text_plain;
            if (str == null) {
                return 0;
            }
            return str.length();
        }
        if (!(qrcVar instanceof asc)) {
            return m(qrcVar.text);
        }
        ArrayList<qrc> arrayList = qrcVar.texts;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            qrc qrcVar2 = arrayList.get(i2);
            i2++;
            i += m(qrcVar2);
        }
        return i;
    }

    public static qrc n(wk6 wk6Var, oic oicVar) {
        zm6 zm6Var = new zm6(oicVar);
        wk6Var.a(zm6Var);
        return i(j(zm6.x(zm6Var.c)));
    }

    public static String o(qrc qrcVar) {
        if (qrcVar == null || (qrcVar instanceof fsc)) {
            return "";
        }
        if (qrcVar instanceof psc) {
            return ((psc) qrcVar).text_plain;
        }
        if (!(qrcVar instanceof asc)) {
            return o(qrcVar.text);
        }
        StringBuilder sb = new StringBuilder();
        ArrayList<qrc> arrayList = qrcVar.texts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            qrc qrcVar2 = arrayList.get(i);
            i++;
            sb.append(o(qrcVar2));
        }
        return sb.toString();
    }

    public static List p(qrc qrcVar) {
        int i;
        if (qrcVar == null) {
            return Collections.singletonList(l(""));
        }
        if (m(qrcVar) <= 8192) {
            return Collections.singletonList(qrcVar);
        }
        String o = o(qrcVar);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < o.length()) {
            if (o.length() - i2 <= 8192) {
                arrayList.add(l(o.substring(i2)));
                return arrayList;
            }
            int i3 = i2 + TLObject.FLAG_13;
            int i4 = i2 + 8191;
            int lastIndexOf = o.lastIndexOf(10, i4);
            if (lastIndexOf <= i2) {
                lastIndexOf = o.lastIndexOf(32, i4);
            }
            if (lastIndexOf <= i2) {
                i = 0;
            } else {
                i = 1;
                i3 = lastIndexOf;
            }
            arrayList.add(l(o.substring(i2, i3)));
            i2 = i3 + i;
        }
        return arrayList;
    }
}
