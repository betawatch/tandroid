package org.telegram.ui.Dictation;

import android.content.Context;
import android.content.SharedPreferences;
import android.icu.util.ULocale;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class DictationAsr {
    public static boolean c;
    public static int j;
    public static volatile yr3[] a = new yr3[0];
    public static volatile String[] b = new String[0];
    public static final String[][] d = {new String[]{"uz-Latn", "uz-Latin-Russian", "uz-Cyrl"}};
    public static final ExecutorService e = Executors.newSingleThreadExecutor();
    public static final ExecutorService f = Executors.newSingleThreadExecutor();
    public static final ExecutorService g = Executors.newSingleThreadExecutor();
    public static final ArrayList h = new ArrayList();
    public static final ConcurrentHashMap i = new ConcurrentHashMap();

    public static boolean A(String str, String str2) {
        String o = o(str2);
        for (String str3 : str.split(",")) {
            if (o(str3).equals(o)) {
                return true;
            }
        }
        return false;
    }

    public static String A0(yr3 yr3Var, String str) {
        String o = o(str);
        if (o != null && !o.equals(str)) {
            for (String str2 : yr3Var.d(o)) {
                if (str2.equalsIgnoreCase(str)) {
                    return str2;
                }
            }
            str = o;
        }
        String[] d2 = yr3Var.d(str);
        if (d2.length == 0) {
            return str;
        }
        String string = ep7.e1().getString("asr_variant_" + str, null);
        int length = d2.length;
        for (int i2 = 0; i2 < length; i2++) {
            String str3 = d2[i2];
            if (str3.equalsIgnoreCase(string)) {
                return str3;
            }
        }
        return d2[0];
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean B(int i2) {
        boolean z;
        if (ztc.q(i2)) {
            ep7 s1 = ep7.s1(i2);
            String str = s1.q4.p0.f;
            if (str != null) {
                int hashCode = str.hashCode();
                if (hashCode != -1609594047) {
                    if (hashCode != -318452137) {
                        if (hashCode == 270940796) {
                            str.equals("disabled");
                        }
                    } else if (str.equals("premium")) {
                        z = s1.getUserConfig().p();
                        if (z) {
                            return true;
                        }
                    }
                } else if (str.equals("enabled")) {
                    z = true;
                    if (z) {
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
        return false;
    }

    public static int B0() {
        int i2 = j;
        if (i2 != 0) {
            return i2;
        }
        try {
            int nativeVersion = nativeVersion();
            j = nativeVersion;
            return nativeVersion;
        } catch (Throwable unused) {
            j = 1;
            return 1;
        }
    }

    public static boolean C() {
        return ep7.e1().getBoolean("asr_auto", true);
    }

    public static void C0(yr3 yr3Var, boolean z, zr3 zr3Var) {
        byte b2 = 1;
        if (yr3Var.f != 0) {
            zr3Var.a(true);
            return;
        }
        if (!D(yr3Var) && !z && !ct3.b()) {
            zr3Var.a(false);
            return;
        }
        yr3Var.o.add(zr3Var);
        if (!D(yr3Var)) {
            w(yr3Var, false);
        } else {
            if (yr3Var.l) {
                return;
            }
            yr3Var.l = true;
            e.execute(new lr3(yr3Var, b2));
        }
    }

    public static boolean D(yr3 yr3Var) {
        return yr3Var != null && new File(u(), yr3Var.b()).exists() && new File(u(), "silero_vad.onnx").exists();
    }

    public static boolean E(yr3 yr3Var) {
        return yr3Var != null && yr3Var.m;
    }

    public static boolean F() {
        return hwa.o() == 2;
    }

    public static boolean G(String str) {
        String string = ep7.e1().getString("asr_langs", null);
        if (string != null) {
            return ny6.m(",", string, ",").contains("," + str + ",");
        }
        if (str != null) {
            yr3[] a0 = a0();
            int length = a0.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                yr3 yr3Var = a0[i2];
                if (!yr3Var.c(str) || !D(yr3Var)) {
                    i2++;
                } else if (ep7.e1().getBoolean("tinyasr_user_lang_".concat(str), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean H() {
        if (C()) {
            return true;
        }
        int i2 = 0;
        for (String str : S()) {
            if (G(str) && (i2 = i2 + 1) > 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean I(yr3 yr3Var) {
        return (yr3Var == null || yr3Var.f == 0) ? false : true;
    }

    public static boolean J(int i2) {
        if (ztc.h(i2).p()) {
            return ep7.e1().getBoolean("asr_local_premium", false);
        }
        return true;
    }

    public static boolean K(int i2) {
        return B(i2) && ct3.h();
    }

    public static boolean L(yr3 yr3Var) {
        if (yr3Var != null) {
            if (ep7.e1().getBoolean("tinyasr_manual_" + yr3Var.a, false)) {
                return true;
            }
        }
        return false;
    }

    public static boolean M(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                byte[] bArr = new byte[4];
                int read = fileInputStream.read(bArr);
                if (read == 4 && bArr[0] == 79 && bArr[1] == 103 && bArr[2] == 103 && bArr[3] == 83) {
                    fileInputStream.close();
                    return true;
                }
                pj4.b("Dictation: tinyasr: isOgg=false read=" + read + " magic=" + String.format(Locale.US, "%02x%02x%02x%02x", Integer.valueOf(bArr[0] & 255), Integer.valueOf(bArr[1] & 255), Integer.valueOf(bArr[2] & 255), Integer.valueOf(bArr[3] & 255)));
                fileInputStream.close();
                return false;
            } finally {
            }
        } catch (IOException e2) {
            pj4.b("Dictation: tinyasr: isOgg io error: " + e2);
            return false;
        }
    }

    public static boolean N() {
        return ep7.e1().getBoolean("asr_paragraphs", true);
    }

    public static boolean O() {
        boolean z = g31.a;
        return ep7.e1().getBoolean("asr_show_detected", false);
    }

    public static boolean P() {
        return B(ztc.w0) && ct3.h();
    }

    public static boolean Q() {
        if (P()) {
            return m() || ct3.b();
        }
        return false;
    }

    public static void R(String str, boolean[] zArr, llc llcVar, re3 re3Var) {
        float[] fArr;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        byte b2 = 0;
        try {
            File file = new File(str);
            if (M(str)) {
                int[] iArr = new int[3];
                fArr = nativeDecode(str, iArr);
                if (fArr == null) {
                    pj4.b("Dictation: tinyasr: nativeDecode failed err=" + iArr[0] + " errno=" + iArr[1] + " read=" + iArr[2] + " len=" + file.length());
                }
            } else {
                long[] jArr = ppb.K;
                fArr = ppb.c(new iga(file.getAbsolutePath(), file, (byte) 4), 0L, 0L, new long[1], null, null);
                if (fArr == null) {
                    pj4.b("Dictation: tinyasr: decodeAudio returned null (not ogg, exists=" + file.exists() + " canRead=" + file.canRead() + " len=" + file.length() + ")");
                }
            }
        } catch (Throwable th) {
            pj4.e("Dictation: tinyasr: decode failed", th);
            fArr = null;
        }
        if (fArr == null) {
            pj4.b("Dictation: tinyasr: can't decode " + str);
            cm.f3(new qr3(zArr, llcVar, b2));
            return;
        }
        pj4.b("Dictation: tinyasr: " + (fArr.length / 16) + " ms of audio decoded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        cm.f3(new rr3(zArr, !zArr[0] ? s(re3Var, fArr, null) : re3Var, llcVar, fArr));
    }

    public static String[] S() {
        if (!c) {
            g0();
        }
        return b;
    }

    public static String T(String[] strArr, re3 re3Var) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (((List) re3Var.d) != null && C()) {
            linkedHashSet.addAll((List) re3Var.d);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && Y(str, re3Var, false, false) != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void U(yr3 yr3Var) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        File file = new File(u(), yr3Var.b());
        File file2 = new File(u(), "silero_vad.onnx");
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        try {
            long nativeLoad = nativeLoad(file.getAbsolutePath(), file2.getAbsolutePath(), null);
            if (nativeLoad == 0) {
                pj4.d("Dictation: tinyasr: " + yr3Var.a + " rejected (" + file.length() + " + " + file2.length() + " bytes)");
                file.delete();
                ct3.g(file);
                SharedPreferences.Editor edit = ep7.e1().edit();
                StringBuilder sb = new StringBuilder("tinyasr_checked_");
                sb.append(yr3Var.a);
                edit.remove(sb.toString()).apply();
                yr3Var.l = false;
                if (yr3Var.f == 0) {
                    cm.f3(new pr3(z, yr3Var, objArr4 == true ? 1 : 0));
                }
                p();
                return;
            }
            String[] nativeLangs = nativeLangs(nativeLoad);
            if (nativeLangs != null && nativeLangs.length > 0) {
                yr3Var.d = nativeLangs;
            }
            synchronized (yr3Var) {
                long j2 = yr3Var.f;
                yr3Var.f = nativeLoad;
                if (j2 != 0) {
                    if (yr3Var.j > 0) {
                        yr3Var.k.add(Long.valueOf(j2));
                    } else {
                        nativeFree(j2);
                    }
                }
                j0(yr3Var);
            }
            pj4.b("Dictation: tinyasr: " + yr3Var.a + " loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            cm.f3(new pr3(true, yr3Var, objArr3 == true ? 1 : 0));
        } catch (Throwable th) {
            pj4.e("Dictation: tinyasr: load failed", th);
            yr3Var.l = false;
            cm.f3(new pr3(objArr2 == true ? 1 : 0, yr3Var, objArr == true ? 1 : 0));
        }
    }

    public static void V(String str) {
        if (str == null) {
            return;
        }
        ep7.e1().edit().putBoolean("tinyasr_user_lang_".concat(str), true).apply();
    }

    public static void W(String str) {
        if (i.remove(str) != null) {
            p();
        }
    }

    public static boolean X(long[] jArr) {
        long j2 = 0;
        long j3 = 0;
        for (long[] jArr2 : i.values()) {
            long j4 = jArr2[0];
            j2 += j4;
            j3 += Math.max(j4, jArr2[1]);
        }
        jArr[0] = j2;
        jArr[1] = j3;
        return !r0.isEmpty();
    }

    public static yr3 Y(String str, re3 re3Var, boolean z, boolean z2) {
        List list;
        String o = o(str);
        if (z || C() || G(o)) {
            List list2 = z ? null : (List) re3Var.d;
            yr3 yr3Var = (yr3) re3Var.b;
            if (yr3Var.c(o) && l(o, yr3Var, list2)) {
                return yr3Var;
            }
            boolean z3 = z || z2 || (list2 != null && list2.contains(o)) || (!C() && G(o));
            for (yr3 yr3Var2 : a0()) {
                if (yr3Var2.c(o) && D(yr3Var2) && ((z3 || L(yr3Var2)) && l(o, yr3Var2, list2))) {
                    return yr3Var2;
                }
            }
            yr3 Z = Z(o);
            if (Z != null && (((list = (List) re3Var.d) != null && list.contains(o)) || (z2 && l(o, Z, list2)))) {
                return Z;
            }
        }
        return null;
    }

    public static yr3 Z(String str) {
        yr3 yr3Var = null;
        for (yr3 yr3Var2 : a0()) {
            if (yr3Var2.c(str) && (yr3Var == null || f0(yr3Var2, str) > f0(yr3Var, str))) {
                yr3Var = yr3Var2;
            }
        }
        return yr3Var;
    }

    public static yr3[] a0() {
        if (!c) {
            g0();
        }
        return a;
    }

    public static String b0(String[] strArr) {
        for (String str : strArr) {
            if (str.indexOf(45) >= 0) {
                return TextUtils.join("+", strArr);
            }
        }
        return TextUtils.join("-", strArr);
    }

    public static boolean c0(yr3 yr3Var) {
        return (yr3Var == null || yr3Var.f != 0 || D(yr3Var) || ct3.b()) ? false : true;
    }

    public static void d0() {
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
    }

    public static void e0(xr3 xr3Var, boolean[] zArr, String str, ArrayList arrayList, boolean z) {
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        cm.f3(new bn7((Object) zArr, (Object) xr3Var, (Object) str, (Object) iArr, z, (byte) 9));
    }

    public static int f0(yr3 yr3Var, String str) {
        String[] d2 = yr3Var.d(str);
        int length = d2.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = 1;
            if (i2 >= length) {
                return (d2.length << 1) + i3;
            }
            if (d2[i2].indexOf(45) < 0) {
                i4 = 0;
            }
            i3 |= i4;
            i2++;
        }
    }

    public static synchronized void g0() {
        yr3 yr3Var;
        int i2;
        String[] strArr;
        synchronized (DictationAsr.class) {
            c = true;
            yr3[] yr3VarArr = a;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            File[] listFiles = u().listFiles();
            int i3 = 0;
            if (listFiles != null) {
                for (File file : listFiles) {
                    String name = file.getName();
                    if (name.endsWith(".tzf")) {
                        String substring = name.substring(0, name.length() - 4);
                        if (substring.indexOf(43) < 0) {
                            String[] split = substring.split("-");
                            int length = split.length;
                            int i4 = 0;
                            while (true) {
                                if (i4 >= length) {
                                    strArr = split;
                                    break;
                                } else {
                                    if (!split[i4].matches("[a-z]{2,3}")) {
                                        strArr = new String[]{substring};
                                        break;
                                    }
                                    i4++;
                                }
                            }
                        } else {
                            strArr = substring.split("\\+");
                        }
                        arrayList2.add(strArr);
                    }
                }
            }
            ArrayList a2 = ct3.a();
            if (a2 != null) {
                int size = a2.size();
                int i5 = 0;
                while (i5 < size) {
                    int i6 = i5 + 1;
                    TLRPC.TL_transcriptionModel tL_transcriptionModel = (TLRPC.TL_transcriptionModel) a2.get(i5);
                    if (ct3.j(tL_transcriptionModel)) {
                        String[] strArr2 = (String[]) tL_transcriptionModel.languages.toArray(new String[0]);
                        int size2 = arrayList2.size();
                        String[] strArr3 = strArr2;
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList2.get(i7);
                            i7++;
                            String[] strArr4 = (String[]) obj;
                            if (q0(strArr4, strArr2)) {
                                strArr3 = strArr4;
                            }
                        }
                        k(arrayList, yr3VarArr, strArr3, strArr2, tL_transcriptionModel.document.size);
                    }
                    i5 = i6;
                }
            }
            int size3 = arrayList2.size();
            int i8 = 0;
            while (i8 < size3) {
                int i9 = i8 + 1;
                String[] strArr5 = (String[]) arrayList2.get(i8);
                int size4 = arrayList.size();
                boolean z = false;
                int i10 = 0;
                while (i10 < size4) {
                    Object obj2 = arrayList.get(i10);
                    i10++;
                    z |= q0(((yr3) obj2).c, strArr5);
                }
                if (!z) {
                    k(arrayList, yr3VarArr, strArr5, strArr5, new File(u(), b0(strArr5) + ".tzf").length());
                }
                i8 = i9;
            }
            loop6: while (true) {
                int size5 = arrayList.size();
                int i11 = i3;
                while (i11 < size5) {
                    Object obj3 = arrayList.get(i11);
                    i11++;
                    yr3Var = (yr3) obj3;
                    String[] strArr6 = yr3Var.b;
                    int length2 = strArr6.length;
                    int i12 = i3;
                    int i13 = i12;
                    while (i12 < length2) {
                        String str = strArr6[i12];
                        int f0 = f0(yr3Var, str);
                        int size6 = arrayList.size();
                        int i14 = i3;
                        int i15 = i14;
                        while (i15 < size6) {
                            Object obj4 = arrayList.get(i15);
                            i15++;
                            yr3 yr3Var2 = (yr3) obj4;
                            if (yr3Var2 != yr3Var) {
                                i14 = Math.max(i14, f0(yr3Var2, str));
                            }
                        }
                        if (i14 < f0 || i14 == 0) {
                            i2 = i3;
                            break;
                        } else {
                            i13 |= i14 > f0 ? 1 : i3;
                            i12++;
                        }
                    }
                    i2 = 1;
                    int size7 = arrayList.size();
                    int i16 = i3;
                    while (i16 < size7) {
                        Object obj5 = arrayList.get(i16);
                        i16++;
                        yr3 yr3Var3 = (yr3) obj5;
                        if (i13 == 0 && yr3Var3 != yr3Var) {
                            int length3 = yr3Var3.b.length;
                            String[] strArr7 = yr3Var.b;
                            if (length3 > strArr7.length) {
                                int length4 = strArr7.length;
                                boolean z2 = true;
                                for (int i17 = i3; i17 < length4; i17++) {
                                    String str2 = strArr7[i17];
                                    z2 &= f0(yr3Var3, str2) >= f0(yr3Var, str2);
                                }
                                if (z2) {
                                    i2 = 1;
                                    i13 = 1;
                                }
                            }
                        }
                        i3 = 0;
                    }
                    if (i2 == 0 || i13 == 0) {
                        i3 = 0;
                    }
                }
                arrayList.remove(yr3Var);
                i3 = 0;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size8 = arrayList.size();
            int i18 = 0;
            while (i18 < size8) {
                Object obj6 = arrayList.get(i18);
                i18++;
                Collections.addAll(linkedHashSet, ((yr3) obj6).b);
            }
            a = (yr3[]) arrayList.toArray(new yr3[0]);
            b = (String[]) linkedHashSet.toArray(new String[0]);
        }
    }

    public static long h(yr3 yr3Var) {
        long j2;
        synchronized (yr3Var) {
            if (yr3Var.f != 0) {
                yr3Var.j++;
            }
            j2 = yr3Var.f;
        }
        return j2;
    }

    public static void h0(yr3 yr3Var) {
        synchronized (yr3Var) {
            int i2 = yr3Var.j - 1;
            yr3Var.j = i2;
            if (i2 > 0) {
                return;
            }
            ArrayList arrayList = yr3Var.k;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                nativeFree(((Long) obj).longValue());
            }
            yr3Var.k.clear();
        }
    }

    public static long i(yr3 yr3Var) {
        boolean z;
        long j2;
        if (!N() || !new File(u(), "tinypar.tpar").exists()) {
            return h(yr3Var);
        }
        synchronized (yr3Var.i) {
            synchronized (yr3Var) {
                try {
                    z = (yr3Var.g != 0 || yr3Var.h || yr3Var.f == 0) ? false : true;
                } finally {
                }
            }
            if (z) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    j2 = nativeLoad(new File(u(), yr3Var.b()).getAbsolutePath(), new File(u(), "silero_vad.onnx").getAbsolutePath(), new File(u(), "tinypar.tpar").getAbsolutePath());
                } catch (Throwable th) {
                    pj4.e("Dictation: tinyasr: load with tinypar failed", th);
                    j2 = 0;
                }
                synchronized (yr3Var) {
                    try {
                        if (j2 == 0) {
                            yr3Var.h = true;
                            pj4.d("Dictation: tinyasr: " + yr3Var.a + " with tinypar rejected: no paragraphs");
                        } else if (yr3Var.g == 0 && yr3Var.f != 0 && N()) {
                            yr3Var.g = j2;
                            pj4.b("Dictation: tinyasr: " + yr3Var.a + " with tinypar loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                        } else {
                            nativeFree(j2);
                        }
                    } finally {
                    }
                }
            }
            synchronized (yr3Var) {
                long j3 = yr3Var.g;
                if (j3 == 0) {
                    return h(yr3Var);
                }
                yr3Var.j++;
                return j3;
            }
        }
    }

    public static void i0(Runnable runnable) {
        h.remove(runnable);
    }

    public static void j(Runnable runnable) {
        h.add(runnable);
    }

    public static void j0(yr3 yr3Var) {
        long j2 = yr3Var.g;
        if (j2 != 0) {
            if (yr3Var.j > 0) {
                yr3Var.k.add(Long.valueOf(j2));
            } else {
                nativeFree(j2);
            }
            yr3Var.g = 0L;
        }
        yr3Var.h = false;
    }

    public static void k(ArrayList arrayList, yr3[] yr3VarArr, String[] strArr, String[] strArr2, long j2) {
        String b0 = b0(strArr);
        List asList = Arrays.asList(strArr2);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = asList.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(o((String) it.next()));
        }
        String[] strArr3 = (String[]) linkedHashSet.toArray(new String[0]);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((yr3) obj).a.equals(b0)) {
                return;
            }
        }
        for (yr3 yr3Var : yr3VarArr) {
            if (yr3Var.a.equals(b0)) {
                if (j2 > 0) {
                    yr3Var.e = j2;
                }
                yr3Var.c = strArr2;
                arrayList.add(yr3Var);
                return;
            }
        }
        arrayList.add(new yr3(b0, strArr3, strArr2, j2));
    }

    public static re3 k0(String str, ArrayList arrayList, ArrayList arrayList2) {
        yr3 Z = Z(str);
        int i2 = 0;
        if (Z != null) {
            int i3 = -1;
            for (yr3 yr3Var : a0()) {
                if (yr3Var.c(str)) {
                    int f0 = (D(yr3Var) ? 1 : 0) + (f0(yr3Var, str) * 1000);
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        String str2 = (String) obj;
                        if (!str.equals(str2) && yr3Var.c(str2)) {
                            f0 += 10;
                        }
                    }
                    if (f0 > i3) {
                        Z = yr3Var;
                        i3 = f0;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder(str);
        int size2 = arrayList.size();
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str3 = (String) obj2;
            if (!str3.equals(str) && Z.c(str3)) {
                sb.append(',');
                sb.append(str3);
            }
        }
        return new re3((Object) Z, (Object) sb.toString(), (Object) arrayList2, (byte) 4);
    }

    public static boolean l(String str, yr3 yr3Var, List list) {
        if (list == null || "en".equals(str) || list.contains(str) || (!C() && G(str))) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!"en".equals(str2) && yr3Var.c(str2)) {
                return false;
            }
        }
        return true;
    }

    public static re3 l0(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                String language = Locale.forLanguageTag((String) obj).getLanguage();
                if (!TextUtils.isEmpty(language) && !arrayList2.contains(language)) {
                    arrayList2.add(language);
                }
            }
        }
        if (!C()) {
            ArrayList arrayList3 = new ArrayList();
            for (String str : S()) {
                if (G(str)) {
                    arrayList3.add(str);
                }
            }
            if (!arrayList3.isEmpty()) {
                String str2 = (String) arrayList3.get(0);
                int size2 = arrayList2.size();
                while (true) {
                    if (i2 >= size2) {
                        break;
                    }
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    String str3 = (String) obj2;
                    if (arrayList3.contains(str3)) {
                        str2 = str3;
                        break;
                    }
                }
                return k0(str2, arrayList3, arrayList2);
            }
        }
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            String str4 = (String) obj3;
            if (Z(str4) != null) {
                return k0(str4, arrayList2, arrayList2);
            }
        }
        yr3[] a0 = a0();
        yr3 yr3Var = null;
        if (a0.length == 0) {
            ct3.k();
            return null;
        }
        int length = a0.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                break;
            }
            yr3 yr3Var2 = a0[i5];
            if (D(yr3Var2) && L(yr3Var2)) {
                yr3Var = yr3Var2;
                break;
            }
            i5++;
        }
        for (yr3 yr3Var3 : a0) {
            if (yr3Var == null && D(yr3Var3)) {
                yr3Var = yr3Var3;
            }
        }
        if (yr3Var == null) {
            yr3Var = a0[0];
        }
        return new re3((Object) yr3Var, (Object) TextUtils.join(",", yr3Var.b), (Object) arrayList2, (byte) 4);
    }

    public static boolean m() {
        for (yr3 yr3Var : a0()) {
            if (D(yr3Var)) {
                return true;
            }
        }
        return false;
    }

    public static re3 m0(re3 re3Var, float[] fArr, String[] strArr) {
        re3 n0 = n0(strArr, fArr, re3Var, false);
        return (n0 == null || C() || ((String) n0.c).indexOf(44) < 0) ? n0 : new re3(n0.b, (Object) n0.q(), n0.d, (byte) 4);
    }

    public static void n(StringBuilder sb, JSONArray jSONArray, ArrayList arrayList, int i2) {
        if (jSONArray != null) {
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i3);
                String optString = optJSONObject != null ? optJSONObject.optString("text") : "";
                if (!optString.isEmpty()) {
                    if (!"\n".equals(optString) && !"\n\n".equals(optString)) {
                        if (sb.length() > 0 && !optJSONObject.optBoolean("join")) {
                            sb.append(' ');
                        }
                        if (arrayList != null) {
                            arrayList.add(Integer.valueOf(sb.length()));
                            arrayList.add(Integer.valueOf(optString.length() + sb.length()));
                            arrayList.add(Integer.valueOf(Math.round(((float) optJSONObject.optDouble("start")) * 1000.0f) + i2));
                            arrayList.add(Integer.valueOf(Math.round(((float) optJSONObject.optDouble("end")) * 1000.0f) + i2));
                        }
                        sb.append(optString);
                    } else if (sb.length() > 0) {
                        sb.append(optString);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static re3 n0(String[] strArr, float[] fArr, re3 re3Var, boolean z) {
        if (strArr == null || fArr == null || strArr.length != fArr.length) {
            return null;
        }
        yr3[] a0 = a0();
        if (a0.length == 0) {
            return null;
        }
        yr3[] yr3VarArr = new yr3[fArr.length];
        float[] fArr2 = new float[a0.length];
        Object[] objArr = 0;
        for (int i2 = 0; i2 < fArr.length; i2++) {
            if (fArr[i2] >= 0.1f) {
                yr3 Y = Y(strArr[i2], re3Var, z, false);
                yr3VarArr[i2] = Y;
                if (Y != null) {
                    for (int i3 = 0; i3 < a0.length; i3++) {
                        if (a0[i3] == yr3VarArr[i2]) {
                            fArr2[i3] = fArr2[i3] + fArr[i2];
                        }
                    }
                }
            }
        }
        int i4 = 0;
        for (int i5 = 1; i5 < a0.length; i5++) {
            if (fArr2[i5] > fArr2[i4]) {
                i4 = i5;
            }
        }
        if (fArr2[i4] == 0.0f) {
            return null;
        }
        yr3 yr3Var = a0[i4];
        StringBuilder sb = new StringBuilder();
        int length = fArr.length;
        Integer[] numArr = new Integer[length];
        for (int i6 = 0; i6 < length; i6++) {
            numArr[i6] = Integer.valueOf(i6);
        }
        Arrays.sort(numArr, new nr3(fArr, objArr == true ? 1 : 0));
        for (int i7 = 0; i7 < length; i7++) {
            int intValue = numArr[i7].intValue();
            if (fArr[intValue] >= 0.1f && yr3VarArr[intValue] == yr3Var) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(strArr[intValue]);
            }
        }
        String q = re3Var.q();
        if (yr3Var.c(q) && !A(sb.toString(), q)) {
            sb.append(',');
            sb.append(q);
        }
        return new re3((Object) yr3Var, (Object) sb.toString(), re3Var.d, (byte) 4);
    }

    private static native float[] nativeDecode(String str, int[] iArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeFileFree(long j2);

    private static native String nativeFileLang(long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeFileNew(long j2, float[] fArr, String str, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native String nativeFileNext(long j2);

    private static native void nativeFree(long j2);

    private static native String[] nativeLangs(long j2);

    private static native long nativeLoad(String str, String str2, String str3);

    private static native void nativePinFast();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String nativeSessionFinish(long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeSessionFree(long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeSessionNew(long j2, String str, String str2, int i2, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native String nativeSessionPush(long j2, byte[] bArr, int i2, int i3);

    private static native int nativeVersion();

    public static String o(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(45);
        if (indexOf >= 0) {
            str = str.substring(0, indexOf);
        }
        return str.toLowerCase(Locale.ROOT);
    }

    public static re3 o0(String str, re3 re3Var) {
        yr3 Y = Y(str, re3Var, false, false);
        if (Y == null) {
            return null;
        }
        return new re3((Object) Y, (Object) str, re3Var.d, (byte) 4);
    }

    public static void p() {
        cm.f3(new ur3((byte) 0));
    }

    public static re3 p0(String str, re3 re3Var, boolean z) {
        yr3 Y = Y(str, re3Var, z, true);
        if (Y == null) {
            return null;
        }
        return new re3((Object) Y, (Object) str, re3Var.d, (byte) 4);
    }

    public static String q(String str, String str2, boolean z) {
        return str.isEmpty() ? str2 : str2.isEmpty() ? str : z ? str.concat(str2) : ny6.m(str, " ", str2);
    }

    public static boolean q0(String[] strArr, String[] strArr2) {
        String[] strArr3 = new String[strArr.length];
        String[] strArr4 = new String[strArr2.length];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            strArr3[i2] = strArr[i2].toLowerCase(Locale.ROOT);
        }
        for (int i3 = 0; i3 < strArr2.length; i3++) {
            strArr4[i3] = strArr2[i3].toLowerCase(Locale.ROOT);
        }
        Arrays.sort(strArr3);
        Arrays.sort(strArr4);
        return Arrays.equals(strArr3, strArr4);
    }

    public static void r() {
        for (yr3 yr3Var : a0()) {
            synchronized (yr3Var) {
                if (yr3Var.f != 0) {
                    if (yr3Var.j > 0) {
                        yr3Var.k.add(Long.valueOf(yr3Var.f));
                    } else {
                        nativeFree(yr3Var.f);
                    }
                    yr3Var.f = 0L;
                }
                j0(yr3Var);
                yr3Var.l = false;
            }
            synchronized (yr3Var.p) {
                yr3Var.p.clear();
            }
        }
        File[] listFiles = u().listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                file.delete();
            }
        }
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        File file2 = new File(context.getApplicationContext().getFilesDir(), "tinylid.bin");
        file2.delete();
        ct3.g(file2);
        ep7.e1().edit().remove("tinylid_etag").remove("tinylid_checked").remove("tinylid_lang").apply();
        DictationLid.e = false;
        DictationLid.a.execute(new ur3((byte) 1));
        SharedPreferences.Editor edit = ep7.e1().edit();
        for (String str : ep7.e1().getAll().keySet()) {
            if (str.startsWith("tinyasr_etag_") || str.startsWith("tinyasr_checked_") || str.startsWith("tinyasr_manual_") || str.startsWith("tinyasr_user_lang_")) {
                edit.remove(str);
            }
        }
        edit.apply();
        SharedPreferences.Editor edit2 = ep7.e1().edit();
        for (String str2 : ep7.e1().getAll().keySet()) {
            if (str2.startsWith("speech_doc_")) {
                edit2.remove(str2);
            }
        }
        edit2.apply();
        g0();
        pj4.b("Dictation: tinyasr: models, VAD, tinypar and tinylid deleted");
        p();
    }

    public static void r0(String str) {
        ep7.e1().edit().putBoolean("asr_auto", false).putString("asr_langs", str).apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static re3 s(re3 re3Var, float[] fArr, String[] strArr) {
        byte b2;
        float[] fArr2;
        ys3 n;
        int min = Math.min(fArr.length, 1440000);
        byte[] bArr = new byte[min << 1];
        int i2 = 0;
        while (true) {
            b2 = 1;
            if (i2 >= min) {
                break;
            }
            int max = Math.max(-32768, Math.min(32767, Math.round(fArr[i2] * 32768.0f)));
            int i3 = i2 << 1;
            bArr[i3] = (byte) max;
            bArr[i3 + 1] = (byte) (max >> 8);
            i2++;
        }
        int[] iArr = {0};
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ExecutorService executorService = DictationLid.a;
        long elapsedRealtime2 = SystemClock.elapsedRealtime() + 30000;
        synchronized (DictationLid.i) {
            while (true) {
                if ((DictationLid.c != 0 && !DictationLid.h) || (!DictationLid.f && !DictationLid.g)) {
                    break;
                }
                long elapsedRealtime3 = elapsedRealtime2 - SystemClock.elapsedRealtime();
                if (elapsedRealtime3 <= 0) {
                    break;
                }
                try {
                    DictationLid.i.wait(elapsedRealtime3);
                } catch (InterruptedException unused) {
                }
            }
        }
        ExecutorService executorService2 = DictationLid.a;
        List list = (List) re3Var.d;
        String T = T(DictationLid.d, new re3(re3Var.b, re3Var.c, (list == null || list.isEmpty()) ? ts3.h(a.b) : (List) re3Var.d, (byte) 4));
        re3 re3Var2 = null;
        if (DictationLid.c != 0) {
            try {
                fArr2 = (float[]) DictationLid.a.submit(new kj3(bArr, iArr, T, b2)).get();
            } catch (Exception unused2) {
            }
            n = DictationLid.n(0.6f, fArr2);
            if (n != null) {
                if (n.c) {
                    if (strArr != null) {
                        strArr[0] = n.a;
                    }
                    re3Var2 = p0(n.a, re3Var, true);
                } else if (!"other".equals(n.a) || n.b < 0.6f) {
                    re3Var2 = n0(DictationLid.d, fArr2, re3Var, true);
                }
            }
            if (re3Var2 == null || (n != null && !"nospeech".equals(n.a))) {
                re3Var = re3Var2;
            }
            StringBuilder sb = new StringBuilder("Dictation: tinylid: file, ");
            sb.append(iArr[0]);
            sb.append(" ms speech in ");
            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            sb.append(" ms");
            sb.append((iArr[0] < 5000 || fArr2 == null || TextUtils.isEmpty(T)) ? "" : y40.i(" among ", T));
            sb.append(": ");
            sb.append(n);
            sb.append(" → ");
            sb.append(re3Var == null ? re3Var : "unknown language");
            pj4.b(sb.toString());
            return re3Var;
        }
        fArr2 = null;
        n = DictationLid.n(0.6f, fArr2);
        if (n != null) {
        }
        if (re3Var2 == null) {
        }
        re3Var = re3Var2;
        StringBuilder sb2 = new StringBuilder("Dictation: tinylid: file, ");
        sb2.append(iArr[0]);
        sb2.append(" ms speech in ");
        sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
        sb2.append(" ms");
        sb2.append((iArr[0] < 5000 || fArr2 == null || TextUtils.isEmpty(T)) ? "" : y40.i(" among ", T));
        sb2.append(": ");
        sb2.append(n);
        sb2.append(" → ");
        sb2.append(re3Var == null ? re3Var : "unknown language");
        pj4.b(sb2.toString());
        return re3Var;
    }

    public static void s0(boolean z) {
        ep7.e1().edit().putBoolean("asr_auto", z).apply();
    }

    public static re3 t(float[] fArr, String[] strArr, boolean[] zArr) {
        boolean z;
        String[] strArr2;
        re3 s;
        String str;
        if (strArr != null) {
            strArr[0] = null;
        }
        zArr[0] = false;
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        yr3[] a0 = a0();
        int length = a0.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                z = false;
                break;
            }
            yr3 yr3Var = a0[i2];
            if (D(yr3Var) && L(yr3Var)) {
                z = true;
                break;
            }
            i2++;
        }
        DictationLid.a(context, z, true);
        re3 l0 = l0(null);
        if (l0 == null || fArr == null || fArr.length == 0 || (s = s(l0, fArr, (strArr2 = new String[1]))) == l0) {
            return null;
        }
        if (strArr2[0] != null && strArr != null) {
            if (s != null) {
                str = (String) s.c;
            } else {
                str = "-" + strArr2[0];
            }
            strArr[0] = str;
        }
        zArr[0] = (strArr2[0] == null || s == null) ? false : true;
        return s;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void t0(String str, boolean z) {
        int i2;
        StringBuilder sb = new StringBuilder();
        String[] S = S();
        int length = S.length;
        while (i2 < length) {
            String str2 = S[i2];
            if (str2.equals(str)) {
                i2 = z ? 0 : i2 + 1;
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(str2);
            } else {
                if (!G(str2)) {
                }
                if (sb.length() > 0) {
                }
                sb.append(str2);
            }
        }
        SharedPreferences.Editor putString = ep7.e1().edit().putString("asr_langs", sb.toString());
        if (sb.length() == 0) {
            putString.putBoolean("asr_auto", true);
        }
        putString.apply();
    }

    public static File u() {
        return new File(a.b.getFilesDir(), "tinyasr");
    }

    public static void u0(String str, String str2) {
        ep7.e1().edit().putString("asr_variant_" + str, str2).apply();
    }

    public static void v(yr3 yr3Var, String str) {
        if (yr3Var != null) {
            if (D(yr3Var)) {
                if (str != null) {
                    V(str);
                    p();
                    return;
                }
                return;
            }
            ep7.e1().edit().putBoolean("tinyasr_manual_" + yr3Var.a, true).apply();
            if (str != null) {
                synchronized (yr3Var.p) {
                    yr3Var.p.add(str);
                }
                if (yr3Var.m) {
                    p();
                    return;
                }
            }
            w(yr3Var, false);
            Context context = a.b;
            if (context == null) {
                ExecutorService executorService = DictationLid.a;
            } else {
                DictationLid.a(context, true, true);
            }
        }
    }

    public static String v0() {
        if (C()) {
            return null;
        }
        String str = null;
        for (String str2 : S()) {
            if (G(str2)) {
                if (str != null) {
                    return null;
                }
                str = str2;
            }
        }
        return str;
    }

    public static void w(yr3 yr3Var, boolean z) {
        long j2;
        if (yr3Var.m) {
            return;
        }
        byte b2 = 1;
        yr3Var.m = true;
        yr3Var.n = 0.0f;
        if (!new File(u(), "silero_vad.onnx").exists()) {
            TLRPC.TL_transcriptionModel f2 = ct3.f(ct3.a(), "silero-vad");
            if ((f2 != null ? f2.document.size : 0L) > 0) {
                TLRPC.TL_transcriptionModel f3 = ct3.f(ct3.a(), "silero-vad");
                j2 = f3 != null ? f3.document.size : 0L;
            } else {
                j2 = 2300000;
            }
            i.putIfAbsent("silero_vad.onnx", new long[]{0, j2});
            p();
        }
        if (!new File(u(), yr3Var.b()).exists()) {
            i.putIfAbsent(yr3Var.b(), new long[]{0, yr3Var.e});
            p();
        }
        p();
        y(z);
        f.execute(new pr3(z, yr3Var, b2));
    }

    public static void w0(float[] fArr, re3 re3Var, xr3 xr3Var, boolean[] zArr, boolean z) {
        long nativeFileNew;
        String nativeFileNext;
        boolean z2;
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
        yr3 yr3Var = (yr3) re3Var.b;
        long i2 = z ? i(yr3Var) : h(yr3Var);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (i2 == 0) {
            nativeFileNew = 0;
        } else {
            nativeFileNew = nativeFileNew(i2, fArr, yr3Var.a((String) re3Var.c), F() ? 4 : 2);
        }
        if (nativeFileNew == 0) {
            if (i2 != 0) {
                h0(yr3Var);
            }
            pj4.b("Dictation: tinyasr: can't transcribe");
            cm.f3(new gj3(zArr, xr3Var, (byte) 14));
            return;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        boolean z3 = true;
        while (!zArr[0] && (nativeFileNext = nativeFileNext(nativeFileNew)) != null) {
            try {
                if (z3) {
                    pj4.b("Dictation: tinyasr: file, first words in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                    z2 = false;
                } else {
                    z2 = z3;
                }
                try {
                    n(sb, new JSONArray(nativeFileNext), arrayList, 0);
                } catch (Exception e2) {
                    pj4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e2.getClass().getSimpleName());
                }
                e0(xr3Var, zArr, sb.toString(), arrayList, false);
                z3 = z2;
            } catch (Throwable th) {
                nativeFileFree(nativeFileNew);
                h0(yr3Var);
                throw th;
            }
        }
        pj4.b("Dictation: tinyasr: file " + re3Var + " in " + nativeFileLang(nativeFileNew) + ", " + sb.length() + " chars in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        nativeFileFree(nativeFileNew);
        h0(yr3Var);
        e0(xr3Var, zArr, sb.toString(), arrayList, true);
    }

    public static int x(String str, TLRPC.TL_transcriptionModel tL_transcriptionModel, yr3 yr3Var, boolean z) {
        File file = new File(u(), str);
        if (tL_transcriptionModel == null && !file.exists()) {
            pj4.b("Dictation: tinyasr: " + str + " isn't on the server");
        }
        try {
            return ct3.c(tL_transcriptionModel, file, z, new by2((Object) str, (Object) yr3Var, (Object) new long[]{0}, (byte) 7));
        } finally {
            W(str);
        }
    }

    public static yr3 x0(String str) {
        for (yr3 yr3Var : a0()) {
            if (yr3Var.c(str) && D(yr3Var)) {
                ArrayList a2 = ct3.a();
                if (ct3.i(ct3.f(a2, yr3Var.c), new File(u(), yr3Var.b())) || ct3.i(ct3.f(a2, "silero-vad"), new File(u(), "silero_vad.onnx")) || (N() && ct3.i(ct3.f(a2, "tinypar"), new File(u(), "tinypar.tpar")))) {
                    return yr3Var;
                }
            }
        }
        return null;
    }

    public static void y(boolean z) {
        if (N()) {
            g.execute(new mr3((byte) 0, z));
        }
    }

    public static float y0(String str) {
        float f2 = 0.0f;
        if (str == null) {
            return 0.0f;
        }
        for (yr3 yr3Var : a0()) {
            if (yr3Var.c(str) && E(yr3Var)) {
                synchronized (yr3Var.p) {
                    if (yr3Var.p.contains(str)) {
                        f2 = Math.max(f2, yr3Var.n);
                    }
                }
            }
        }
        return f2;
    }

    public static boolean z(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            jSONArray = jSONArray2;
        }
        JSONObject optJSONObject = jSONArray != null ? jSONArray.optJSONObject(0) : null;
        return optJSONObject != null && optJSONObject.optBoolean("join");
    }

    public static String z0(ArrayList arrayList) {
        if (arrayList.size() < 2) {
            return null;
        }
        int i2 = 0;
        String o = o((String) arrayList.get(0));
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            String str = (String) obj;
            if (str.equalsIgnoreCase(o)) {
                return str;
            }
        }
        if (Build.VERSION.SDK_INT < 24) {
            return null;
        }
        String script = ULocale.addLikelySubtags(a3.a(o)).getScript();
        if (TextUtils.isEmpty(script)) {
            return null;
        }
        int size2 = arrayList.size();
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str2 = (String) obj2;
            String[] split = str2.split("-");
            if (split.length == 2 && split[1].equalsIgnoreCase(script)) {
                return str2;
            }
        }
        return null;
    }
}
