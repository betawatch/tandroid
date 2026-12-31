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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class ip6 {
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
            case ws7.o1 /* 104 */:
                if (lowerCase.equals("h")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case ws7.t1 /* 109 */:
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

    public static urc b(urc urcVar) {
        if (urcVar == null) {
            return null;
        }
        if (m(urcVar) <= 8192) {
            return urcVar;
        }
        String o = o(urcVar);
        return l(o.substring(0, Math.min(o.length(), TLObject.FLAG_13)));
    }

    public static void c(ArrayList arrayList, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sl5 sl5Var = (sl5) it.next();
            arrayList.add(sl5Var);
            ArrayList arrayList2 = sl5Var.f;
            c(arrayList, arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2));
        }
    }

    public static edd d(z77 z77Var) {
        String str;
        TLRPC.Document I0;
        File f;
        TLRPC.Document I02;
        File f2;
        boolean g = g(z77Var);
        fac facVar = z77Var.k;
        str = "";
        if (g) {
            if (facVar != null && (I02 = z77Var.I0()) != null && (f2 = f(z77Var)) != null && f2.length() <= 2097152) {
                mvb mvbVar = (mvb) pm.W(mvb.class, I02.attributes);
                String str2 = mvbVar != null ? mvbVar.file_name : null;
                edd eddVar = new edd();
                eddVar.url = str2 == null ? "" : str2;
                eddVar.display_url = str2 == null ? "" : str2;
                if (!TextUtils.isEmpty(str2)) {
                    eddVar.flags |= 4;
                    eddVar.title = str2;
                }
                mmc mmcVar = new mmc();
                mmcVar.local = f2;
                mmcVar.url = eddVar.url;
                try {
                    StringBuilder sb = new StringBuilder();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(f2), StandardCharsets.UTF_8));
                    int i = 0;
                    int i2 = 0;
                    llc llcVar = null;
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
                                ArrayList<wjc> arrayList = mmcVar.blocks;
                                llc llcVar2 = new llc();
                                llcVar2.text = l(sb.toString());
                                llcVar2.language = str;
                                llcVar2.diff = true;
                                if (llcVar != null) {
                                    llcVar.continuesNext = true;
                                    llcVar2.continuesPrev = true;
                                }
                                arrayList.add(llcVar2);
                                sb.setLength(0);
                                i = 0;
                                llcVar = llcVar2;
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
                        ArrayList<wjc> arrayList2 = mmcVar.blocks;
                        llc llcVar3 = new llc();
                        llcVar3.text = l(sb.toString());
                        llcVar3.language = str;
                        llcVar3.diff = true;
                        if (llcVar != null) {
                            llcVar.continuesNext = true;
                            llcVar3.continuesPrev = true;
                        }
                        arrayList2.add(llcVar3);
                    }
                    if (!mmcVar.blocks.isEmpty()) {
                        int i4 = 0;
                        for (int i5 = 0; i5 < mmcVar.blocks.size(); i5++) {
                            i4 += o(mmcVar.blocks.get(i5).text).length();
                        }
                        for (int i6 = 0; i6 < mmcVar.blocks.size(); i6++) {
                            ((llc) mmcVar.blocks.get(i6)).codeLength = i4;
                            ((llc) mmcVar.blocks.get(i6)).diffColumns = i2;
                        }
                        eddVar.flags |= 1024;
                        eddVar.cached_page = mmcVar;
                        return eddVar;
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                    return null;
                }
            }
        } else if (facVar != null && (I0 = z77Var.I0()) != null && (f = f(z77Var)) != null && f.length() <= 65536) {
            mvb mvbVar2 = (mvb) pm.W(mvb.class, I0.attributes);
            String str3 = mvbVar2 != null ? mvbVar2.file_name : null;
            edd eddVar2 = new edd();
            eddVar2.url = str3 == null ? "" : str3;
            eddVar2.display_url = str3 != null ? str3 : "";
            if (!TextUtils.isEmpty(str3)) {
                eddVar2.flags |= 4;
                eddVar2.title = str3;
            }
            mmc mmcVar2 = new mmc();
            mmcVar2.local = f;
            mmcVar2.url = eddVar2.url;
            try {
                FileInputStream fileInputStream = new FileInputStream(f);
                try {
                    byte[] bArr = new byte[(int) f.length()];
                    fileInputStream.read(bArr);
                    String str4 = new String(bArr, StandardCharsets.UTF_8);
                    fileInputStream.close();
                    if (str4.length() <= 65536) {
                        String k = k(str4, mmcVar2.blocks);
                        if (!TextUtils.isEmpty(k)) {
                            eddVar2.flags |= 4;
                            eddVar2.title = k;
                        }
                        eddVar2.flags |= 1024;
                        eddVar2.cached_page = mmcVar2;
                        return eddVar2;
                    }
                } finally {
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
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

    public static File f(z77 z77Var) {
        fac facVar = z77Var.k;
        int i = z77Var.K1;
        File file = !TextUtils.isEmpty(facVar.attachPath) ? new File(z77Var.k.attachPath) : null;
        if (file == null || !file.exists()) {
            le4.I(i);
            file = le4.P(z77Var.k, false, true);
        }
        if (file == null || !file.exists()) {
            le4.I(i);
            file = le4.P(z77Var.k, true, true);
        }
        if (file == null || !file.exists()) {
            return null;
        }
        return file;
    }

    public static boolean g(z77 z77Var) {
        String U0 = z77Var.U0();
        if ("diff".equalsIgnoreCase(U0) || "patch".equalsIgnoreCase(U0)) {
            return true;
        }
        String y1 = z77Var.y1();
        if (y1 == null) {
            return false;
        }
        String lowerCase = y1.toLowerCase();
        return lowerCase.startsWith("text/x-diff") || lowerCase.startsWith("text/x-patch");
    }

    public static osc h(String str) {
        osc oscVar = new osc();
        String trim = str == null ? "" : str.trim();
        oscVar.source = trim;
        oscVar.tried = true;
        g36 a2 = g36.a(trim, pm.M(20.0f), true);
        if (a2 != null) {
            oscVar.w = a2.b;
            oscVar.h = a2.c;
            oscVar.depth = a2.d;
            oscVar.bitmap = a2.a;
        }
        return oscVar;
    }

    public static urc i(urc urcVar) {
        if (urcVar == null) {
            return null;
        }
        if (urcVar instanceof dsc) {
            dsc dscVar = (dsc) urcVar;
            for (int i = 0; i < dscVar.texts.size(); i++) {
                ArrayList<urc> arrayList = dscVar.texts;
                arrayList.set(i, i(arrayList.get(i)));
            }
            return dscVar;
        }
        if (!(urcVar instanceof hp6)) {
            urc urcVar2 = urcVar.text;
            if (urcVar2 != null) {
                urcVar.text = i(urcVar2);
            }
            return urcVar;
        }
        hp6 hp6Var = (hp6) urcVar;
        urc i2 = i(hp6Var.text);
        int i3 = hp6Var.a;
        if ((i3 & 4) != 0) {
            jsc jscVar = new jsc();
            jscVar.text = i2;
            i2 = jscVar;
        }
        if ((i3 & 32) != 0) {
            usc uscVar = new usc();
            uscVar.text = i2;
            i2 = uscVar;
        }
        if ((i3 & 16) != 0) {
            ysc yscVar = new ysc();
            yscVar.text = i2;
            i2 = yscVar;
        }
        if ((i3 & 64) != 0) {
            nsc nscVar = new nsc();
            nscVar.text = i2;
            i2 = nscVar;
        }
        if ((i3 & 128) != 0) {
            vsc vscVar = new vsc();
            vscVar.text = i2;
            i2 = vscVar;
        }
        if ((i3 & 256) != 0) {
            wsc wscVar = new wsc();
            wscVar.text = i2;
            i2 = wscVar;
        }
        if ((i3 & 2) != 0) {
            msc mscVar = new msc();
            mscVar.text = i2;
            i2 = mscVar;
        }
        if ((i3 & 1) == 0) {
            return i2;
        }
        asc ascVar = new asc();
        ascVar.text = i2;
        return ascVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x028c A[LOOP:6: B:115:0x028a->B:116:0x028c, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static urc j(urc urcVar) {
        urc dscVar;
        int i;
        char c2;
        ssc sscVar;
        String str;
        if (urcVar == null) {
            return null;
        }
        if (urcVar instanceof dsc) {
            dsc dscVar2 = (dsc) urcVar;
            for (int i2 = 0; i2 < dscVar2.texts.size(); i2++) {
                ArrayList<urc> arrayList = dscVar2.texts;
                arrayList.set(i2, j(arrayList.get(i2)));
            }
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            lp6 lp6Var = new lp6(new yj2((byte) 22), new rfi());
            ArrayList<urc> arrayList4 = dscVar2.texts;
            int size = arrayList4.size();
            int i3 = 0;
            while (i3 < size) {
                int i4 = i3 + 1;
                urc urcVar2 = arrayList4.get(i3);
                if ((urcVar2 instanceof ssc) && (str = (sscVar = (ssc) urcVar2).text_plain) != null && str.length() >= 2 && str.charAt(0) == '<' && str.charAt(str.length() - 1) == '>') {
                    int length = sb.length();
                    try {
                        lp6Var.b(sb, ((ssc) urcVar2).text_plain);
                    } catch (Throwable th) {
                        qe4.g(th, true);
                        sb.append(sscVar.text_plain);
                    }
                    int length2 = sb.length();
                    if (length2 > length) {
                        arrayList2.add(l(sb.substring(length, length2)));
                        arrayList3.add(new int[]{length, length2});
                    }
                } else {
                    String o = o(urcVar2);
                    int length3 = sb.length();
                    sb.append(o);
                    int length4 = sb.length();
                    arrayList2.add(urcVar2);
                    arrayList3.add(new int[]{length3, length4});
                }
                i3 = i4;
            }
            ArrayList arrayList5 = new ArrayList();
            int i5 = -1;
            try {
                int length5 = sb.length();
                ArrayList arrayList6 = lp6Var.a;
                if (arrayList6.size() > 0) {
                    if (length5 > -1) {
                        int size2 = arrayList6.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj = arrayList6.get(i6);
                            i6++;
                            tl5 tl5Var = (tl5) obj;
                            if (tl5Var.d <= -1) {
                                tl5Var.d = length5;
                            }
                        }
                    }
                    arrayList5.addAll(DesugarCollections.unmodifiableList(arrayList6));
                    arrayList6.clear();
                } else {
                    arrayList5.addAll(Collections.EMPTY_LIST);
                }
            } catch (Throwable th2) {
                qe4.g(th2, true);
            }
            try {
                int length6 = sb.length();
                sl5 sl5Var = lp6Var.b;
                while (true) {
                    sl5 sl5Var2 = sl5Var.e;
                    if (sl5Var2 == null) {
                        break;
                    }
                    sl5Var = sl5Var2;
                }
                if (length6 > -1) {
                    sl5Var.b(length6);
                }
                ArrayList arrayList7 = sl5Var.f;
                List unmodifiableList = arrayList7 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList7);
                if (unmodifiableList.size() > 0) {
                    c(arrayList5, unmodifiableList);
                } else {
                    c(arrayList5, Collections.EMPTY_LIST);
                }
                lp6Var.b = new sl5("", 0, Collections.EMPTY_MAP, null);
            } catch (Throwable th3) {
                qe4.g(th3, true);
            }
            Collections.sort(arrayList5, Comparator$-CC.comparingInt(new vn((byte) 7)));
            int size3 = arrayList5.size();
            int i7 = 0;
            while (i7 < size3) {
                Object obj2 = arrayList5.get(i7);
                i7++;
                ul5 ul5Var = (ul5) obj2;
                int i8 = ul5Var.d;
                if (i8 > i5) {
                    int i9 = ul5Var.b;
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
                            dscVar = (urc) arrayList2.get(i10);
                        } else {
                            dscVar = new dsc();
                            for (int i15 = i10; i15 <= i11; i15++) {
                                dscVar.texts.add((urc) arrayList2.get(i15));
                            }
                        }
                        String str2 = ul5Var.a;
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
                                case ws7.i1 /* 98 */:
                                    if (lowerCase.equals("b")) {
                                        c2 = 2;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case ws7.p1 /* 105 */:
                                    if (lowerCase.equals("i")) {
                                        c2 = 3;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case ws7.z1 /* 115 */:
                                    if (lowerCase.equals("s")) {
                                        c2 = 4;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case ws7.B1 /* 117 */:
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
                                if (dscVar instanceof hp6) {
                                    ((hp6) dscVar).a |= i;
                                } else {
                                    hp6 hp6Var = new hp6();
                                    hp6Var.a = i;
                                    hp6Var.text = dscVar;
                                    dscVar = hp6Var;
                                }
                            }
                            while (i11 >= i10) {
                                arrayList2.remove(i11);
                                arrayList3.remove(i11);
                                i11--;
                            }
                            arrayList2.add(i10, dscVar);
                            arrayList3.add(i10, new int[]{i9, i8});
                            i5 = -1;
                        }
                        i = 0;
                        if (i != 0) {
                        }
                        while (i11 >= i10) {
                        }
                        arrayList2.add(i10, dscVar);
                        arrayList3.add(i10, new int[]{i9, i8});
                        i5 = -1;
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                return new isc();
            }
            if (arrayList2.size() == 1) {
                urc urcVar3 = (urc) arrayList2.get(0);
                if ((urcVar3 instanceof ssc) || (urcVar3 instanceof isc)) {
                    return urcVar3;
                }
            }
            dsc dscVar3 = new dsc();
            dscVar3.texts.addAll(arrayList2);
            return dscVar3;
        }
        urc urcVar4 = urcVar;
        while (true) {
            urc urcVar5 = urcVar4.text;
            if (urcVar5 == null) {
                return urcVar;
            }
            if (urcVar5 instanceof dsc) {
                urcVar4.text = j(urcVar5);
                return urcVar;
            }
            urcVar4 = urcVar5;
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
        List<i94> asList = Arrays.asList(new tfb((byte) 0), new tfb((byte) 1));
        Pattern pattern = mp6.j;
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        arrayList2.addAll(Arrays.asList(new rc0(), new sf0(), new tf0(), new dg0((byte) 0), new xj2(), new j54(), new rl5(), new np7(), new dg0((byte) 1)));
        arrayList3.addAll(Arrays.asList(new ty((byte) 0), new ty((byte) 1)));
        pm.M(18.0f);
        Executors.newCachedThreadPool();
        new Handler(Looper.getMainLooper());
        new HashMap(3);
        arrayList2.add(new oy5());
        arrayList2.add(new gp6());
        hm2 hm2Var = new hm2((byte) 11);
        if (asList == null) {
            scg.i("extensions must not be null");
            return null;
        }
        for (i94 i94Var : asList) {
            if (i94Var instanceof tfb) {
                switch (((tfb) i94Var).a) {
                    case 0:
                        ((ArrayList) hm2Var.b).add(new sfb());
                        break;
                    default:
                        ((ArrayList) hm2Var.d).add(new fm0((byte) 7));
                        break;
                }
            }
        }
        hm2Var.f = new oj3(arrayList2, arrayList3, false, (byte) 17);
        ((ArrayList) hm2Var.d).add(new fm0((byte) 5));
        r7g r7gVar = new r7g();
        ArrayList arrayList4 = (ArrayList) hm2Var.d;
        LinkedHashSet linkedHashSet = (LinkedHashSet) hm2Var.e;
        LinkedHashSet linkedHashSet2 = mr3.p;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.addAll(arrayList4);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList5.add(mr3.q.get((Class) it.next()));
        }
        r7gVar.a = arrayList5;
        ct5 ct5Var = (oj3) hm2Var.f;
        if (ct5Var == null) {
            ct5Var = new ojh((byte) 24);
        }
        r7gVar.c = ct5Var;
        r7gVar.d = (ArrayList) hm2Var.c;
        ArrayList arrayList6 = (ArrayList) hm2Var.b;
        r7gVar.b = arrayList6;
        ct5Var.d(new oj3(arrayList6, Collections.EMPTY_MAP, false, (byte) 14));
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
        ep6 ep6Var = new ep6(arrayList, arrayDeque);
        ep6Var.v(r7gVar.O(stringBuffer2));
        ep6Var.y();
        if (!linkedHashMap.isEmpty()) {
            mkc mkcVar = new mkc();
            String M0 = rf6.M0(2131748833, null);
            asc ascVar = new asc();
            ascVar.text = l(M0);
            mkcVar.title = ascVar;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str6 = (String) entry.getKey();
                String str7 = (String) entry.getValue();
                ArrayList arrayList7 = new ArrayList();
                ep6 ep6Var2 = new ep6(arrayList7, new ArrayDeque());
                ep6Var2.v(r7gVar.O(str7));
                ep6Var2.y();
                urc dscVar = new dsc();
                int size = arrayList7.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList7.get(i5);
                    i5++;
                    wjc wjcVar = (wjc) obj;
                    urc urcVar = wjcVar instanceof ilc ? ((ilc) wjcVar).text : wjcVar instanceof vkc ? ((vkc) wjcVar).text : wjcVar instanceof qlc ? ((qlc) wjcVar).text : wjcVar instanceof ulc ? ((ulc) wjcVar).text : null;
                    if (urcVar != null && !(urcVar instanceof isc)) {
                        if (!dscVar.texts.isEmpty()) {
                            dscVar.texts.add(l("\n\n"));
                        }
                        dscVar.texts.add(urcVar);
                    }
                }
                if (dscVar.texts.isEmpty()) {
                    dscVar = new isc();
                } else if (dscVar.texts.size() == 1) {
                    dscVar = dscVar.texts.get(0);
                }
                urc b2 = b(dscVar);
                vrc vrcVar = new vrc();
                vrcVar.name = c50.i("fn-", str6);
                vrcVar.text = b2;
                ilc ilcVar = new ilc();
                String r = of4.r(str6, ". ");
                asc ascVar2 = new asc();
                ascVar2.text = l(r);
                urc[] urcVarArr = {ascVar2, vrcVar};
                dsc dscVar2 = new dsc();
                for (int i6 = 0; i6 < 2; i6++) {
                    dscVar2.texts.add(urcVarArr[i6]);
                }
                ilcVar.text = dscVar2;
                mkcVar.blocks.add(ilcVar);
            }
            arrayList.add(mkcVar);
        }
        urc urcVar2 = ep6Var.b;
        if (urcVar2 != null) {
            return o(urcVar2);
        }
        return null;
    }

    public static ssc l(String str) {
        ssc sscVar = new ssc();
        if (str == null) {
            str = "";
        }
        sscVar.text_plain = str;
        return sscVar;
    }

    public static int m(urc urcVar) {
        int i = 0;
        if (urcVar == null || (urcVar instanceof isc)) {
            return 0;
        }
        if (urcVar instanceof ssc) {
            String str = ((ssc) urcVar).text_plain;
            if (str == null) {
                return 0;
            }
            return str.length();
        }
        if (!(urcVar instanceof dsc)) {
            return m(urcVar.text);
        }
        ArrayList<urc> arrayList = urcVar.texts;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            urc urcVar2 = arrayList.get(i2);
            i2++;
            i += m(urcVar2);
        }
        return i;
    }

    public static urc n(an6 an6Var, wjc wjcVar) {
        fp6 fp6Var = new fp6(wjcVar);
        an6Var.a(fp6Var);
        return i(j(fp6.x(fp6Var.c)));
    }

    public static String o(urc urcVar) {
        if (urcVar == null || (urcVar instanceof isc)) {
            return "";
        }
        if (urcVar instanceof ssc) {
            return ((ssc) urcVar).text_plain;
        }
        if (!(urcVar instanceof dsc)) {
            return o(urcVar.text);
        }
        StringBuilder sb = new StringBuilder();
        ArrayList<urc> arrayList = urcVar.texts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            urc urcVar2 = arrayList.get(i);
            i++;
            sb.append(o(urcVar2));
        }
        return sb.toString();
    }

    public static List p(urc urcVar) {
        int i;
        if (urcVar == null) {
            return Collections.singletonList(l(""));
        }
        if (m(urcVar) <= 8192) {
            return Collections.singletonList(urcVar);
        }
        String o = o(urcVar);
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
