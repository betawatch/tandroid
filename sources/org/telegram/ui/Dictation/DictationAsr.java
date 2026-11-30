package org.telegram.ui.Dictation;

import android.content.Context;
import android.content.SharedPreferences;
import android.icu.util.ULocale;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class DictationAsr {
    public static boolean c;
    public static int i;
    public static volatile an3[] a = new an3[0];
    public static volatile String[] b = new String[0];
    public static final ExecutorService d = Executors.newSingleThreadExecutor();
    public static final ExecutorService e = Executors.newSingleThreadExecutor();
    public static final ExecutorService f = Executors.newSingleThreadExecutor();
    public static final ArrayList g = new ArrayList();
    public static final ConcurrentHashMap h = new ConcurrentHashMap();

    public static boolean A(String str) {
        String string = ef7.e1().getString("asr_langs", null);
        if (string != null) {
            return uv6.o(",", string, ",").contains("," + str + ",");
        }
        for (an3 an3Var : O()) {
            if (an3Var.c(str) && z(an3Var)) {
                return true;
            }
        }
        return false;
    }

    public static boolean B(an3 an3Var) {
        return (an3Var == null || an3Var.f == 0) ? false : true;
    }

    public static boolean C(int i2) {
        if (wec.h(i2).p()) {
            return ef7.e1().getBoolean("asr_local_premium", false);
        }
        return true;
    }

    public static boolean D(an3 an3Var) {
        if (an3Var != null) {
            if (ef7.e1().getBoolean("tinyasr_manual_" + an3Var.a, false)) {
                return true;
            }
        }
        return false;
    }

    public static boolean E() {
        boolean z = g11.a;
        return ef7.e1().getBoolean("asr_show_detected", false);
    }

    public static boolean F() {
        return x(wec.t0) && do3.h();
    }

    public static boolean G() {
        if (F()) {
            return l() || do3.b();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003f A[Catch: all -> 0x005e, TRY_ENTER, TryCatch #2 {all -> 0x005e, blocks: (B:3:0x0004, B:18:0x002d, B:20:0x003f, B:30:0x0044, B:41:0x003b, B:40:0x0038), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0044 A[Catch: all -> 0x005e, TRY_LEAVE, TryCatch #2 {all -> 0x005e, blocks: (B:3:0x0004, B:18:0x002d, B:20:0x003f, B:30:0x0044, B:41:0x003b, B:40:0x0038), top: B:2:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void H(String str, boolean[] zArr, q6c q6cVar, cn3 cn3Var) {
        boolean z;
        float[] fArr;
        FileInputStream fileInputStream;
        byte[] bArr;
        byte b2 = 0;
        try {
            try {
                fileInputStream = new FileInputStream(str);
                try {
                    bArr = new byte[4];
                } finally {
                }
            } catch (Throwable th) {
                Log.e("Dictation", "tinyasr: decode failed", th);
                fArr = null;
            }
        } catch (IOException unused) {
            z = false;
        }
        if (fileInputStream.read(bArr) == 4 && bArr[0] == 79 && bArr[1] == 103 && bArr[2] == 103) {
            if (bArr[3] == 83) {
                z = true;
                fileInputStream.close();
                if (z) {
                    File file = new File(str);
                    fArr = nbb.b(new gbb(file.getAbsolutePath(), file, b2), 0L, 0L, new long[1], null);
                } else {
                    fArr = nativeDecode(str);
                }
                if (fArr == null) {
                    if (!zArr[0]) {
                        cn3Var = r(fArr, cn3Var);
                    }
                    hl.d3(new sm3(zArr, cn3Var, q6cVar, fArr));
                    return;
                } else {
                    Log.d("Dictation", "tinyasr: can't decode " + str);
                    hl.d3(new rm3(zArr, q6cVar, b2));
                    return;
                }
            }
        }
        z = false;
        fileInputStream.close();
        if (z) {
        }
        if (fArr == null) {
        }
    }

    public static String[] I() {
        if (!c) {
            U();
        }
        return b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void J(an3 an3Var) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        File file = new File(s(), an3Var.b());
        File file2 = new File(s(), "silero_vad.onnx");
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        try {
            long nativeLoad = nativeLoad(file.getAbsolutePath(), file2.getAbsolutePath());
            if (nativeLoad == 0) {
                Log.e("Dictation", "tinyasr: " + an3Var.a + " rejected (" + file.length() + " + " + file2.length() + " bytes)");
                file.delete();
                do3.g(file);
                SharedPreferences.Editor edit = ef7.e1().edit();
                StringBuilder sb = new StringBuilder("tinyasr_checked_");
                sb.append(an3Var.a);
                edit.remove(sb.toString()).apply();
                an3Var.i = false;
                if (an3Var.f == 0) {
                    hl.d3(new tm3(z, an3Var, objArr4 == true ? 1 : 0));
                }
                o();
                return;
            }
            String[] nativeLangs = nativeLangs(nativeLoad);
            if (nativeLangs != null && nativeLangs.length > 0) {
                an3Var.d = nativeLangs;
            }
            synchronized (an3Var) {
                long j = an3Var.f;
                an3Var.f = nativeLoad;
                if (j != 0) {
                    if (an3Var.g > 0) {
                        an3Var.h.add(Long.valueOf(j));
                    } else {
                        nativeFree(j);
                    }
                }
            }
            Log.d("Dictation", "tinyasr: " + an3Var.a + " loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            hl.d3(new tm3(true, an3Var, objArr3 == true ? 1 : 0));
        } catch (Throwable th) {
            Log.e("Dictation", "tinyasr: load failed", th);
            an3Var.i = false;
            hl.d3(new tm3(objArr2 == true ? 1 : 0, an3Var, objArr == true ? 1 : 0));
        }
    }

    public static void K(String str) {
        if (h.remove(str) != null) {
            o();
        }
    }

    public static boolean L(long[] jArr) {
        long j = 0;
        long j2 = 0;
        for (long[] jArr2 : h.values()) {
            long j3 = jArr2[0];
            j += j3;
            j2 += Math.max(j3, jArr2[1]);
        }
        jArr[0] = j;
        jArr[1] = j2;
        return !r0.isEmpty();
    }

    public static an3 M(String str, cn3 cn3Var, boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2 = z ? null : (ArrayList) cn3Var.d;
        an3 an3Var = (an3) cn3Var.b;
        if (an3Var.c(str) && k(str, an3Var, arrayList2)) {
            return an3Var;
        }
        boolean z3 = z || z2 || (arrayList2 != null && arrayList2.contains(str)) || (!y() && A(str));
        for (an3 an3Var2 : O()) {
            if (an3Var2.c(str) && z(an3Var2) && ((z3 || D(an3Var2)) && k(str, an3Var2, arrayList2))) {
                return an3Var2;
            }
        }
        an3 N = N(str);
        if (N == null || (((arrayList = (ArrayList) cn3Var.d) == null || !arrayList.contains(str)) && !(z2 && k(str, N, arrayList2)))) {
            return null;
        }
        return N;
    }

    public static an3 N(String str) {
        an3 an3Var = null;
        for (an3 an3Var2 : O()) {
            if (an3Var2.c(str) && (an3Var == null || T(an3Var2, str) > T(an3Var, str))) {
                an3Var = an3Var2;
            }
        }
        return an3Var;
    }

    public static an3[] O() {
        if (!c) {
            U();
        }
        return a;
    }

    public static String P(String[] strArr) {
        for (String str : strArr) {
            if (str.indexOf(45) >= 0) {
                return TextUtils.join("+", strArr);
            }
        }
        return TextUtils.join("-", strArr);
    }

    public static boolean Q(an3 an3Var) {
        return (an3Var == null || an3Var.f != 0 || z(an3Var) || do3.b()) ? false : true;
    }

    public static void R() {
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
    }

    public static void S(zm3 zm3Var, boolean[] zArr, String str, ArrayList arrayList, boolean z) {
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        hl.d3(new fd7((Object) zArr, (Object) zm3Var, (Object) str, (Object) iArr, z, (byte) 9));
    }

    public static int T(an3 an3Var, String str) {
        String[] d2 = an3Var.d(str);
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

    public static synchronized void U() {
        an3 an3Var;
        int i2;
        String[] strArr;
        synchronized (DictationAsr.class) {
            c = true;
            an3[] an3VarArr = a;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            File[] listFiles = s().listFiles();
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
            ArrayList a2 = do3.a();
            if (a2 != null) {
                int size = a2.size();
                int i5 = 0;
                while (i5 < size) {
                    int i6 = i5 + 1;
                    TLRPC.TL_transcriptionModel tL_transcriptionModel = (TLRPC.TL_transcriptionModel) a2.get(i5);
                    if (!tL_transcriptionModel.languages.isEmpty() && !tL_transcriptionModel.languages.contains("tinylid") && !tL_transcriptionModel.languages.contains("silero-vad")) {
                        String[] strArr2 = (String[]) tL_transcriptionModel.languages.toArray(new String[0]);
                        int size2 = arrayList2.size();
                        String[] strArr3 = strArr2;
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList2.get(i7);
                            i7++;
                            String[] strArr4 = (String[]) obj;
                            if (b0(strArr4, strArr2)) {
                                strArr3 = strArr4;
                            }
                        }
                        j(arrayList, an3VarArr, strArr3, strArr2, tL_transcriptionModel.document.size);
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
                    z |= b0(((an3) obj2).c, strArr5);
                }
                if (!z) {
                    j(arrayList, an3VarArr, strArr5, strArr5, new File(s(), P(strArr5) + ".tzf").length());
                }
                i8 = i9;
            }
            loop6: while (true) {
                int size5 = arrayList.size();
                int i11 = i3;
                while (i11 < size5) {
                    Object obj3 = arrayList.get(i11);
                    i11++;
                    an3Var = (an3) obj3;
                    String[] strArr6 = an3Var.b;
                    int length2 = strArr6.length;
                    int i12 = i3;
                    int i13 = i12;
                    while (i12 < length2) {
                        String str = strArr6[i12];
                        int T = T(an3Var, str);
                        int size6 = arrayList.size();
                        int i14 = i3;
                        int i15 = i14;
                        while (i15 < size6) {
                            Object obj4 = arrayList.get(i15);
                            i15++;
                            an3 an3Var2 = (an3) obj4;
                            if (an3Var2 != an3Var) {
                                i14 = Math.max(i14, T(an3Var2, str));
                            }
                        }
                        if (i14 < T || i14 == 0) {
                            i2 = i3;
                            break;
                        } else {
                            i13 |= i14 > T ? 1 : i3;
                            i12++;
                        }
                    }
                    i2 = 1;
                    int size7 = arrayList.size();
                    int i16 = i3;
                    while (i16 < size7) {
                        Object obj5 = arrayList.get(i16);
                        i16++;
                        an3 an3Var3 = (an3) obj5;
                        if (i13 == 0 && an3Var3 != an3Var) {
                            int length3 = an3Var3.b.length;
                            String[] strArr7 = an3Var.b;
                            if (length3 > strArr7.length) {
                                int length4 = strArr7.length;
                                boolean z2 = true;
                                for (int i17 = i3; i17 < length4; i17++) {
                                    String str2 = strArr7[i17];
                                    z2 &= T(an3Var3, str2) >= T(an3Var, str2);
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
                arrayList.remove(an3Var);
                i3 = 0;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size8 = arrayList.size();
            int i18 = 0;
            while (i18 < size8) {
                Object obj6 = arrayList.get(i18);
                i18++;
                Collections.addAll(linkedHashSet, ((an3) obj6).b);
            }
            a = (an3[]) arrayList.toArray(new an3[0]);
            b = (String[]) linkedHashSet.toArray(new String[0]);
        }
    }

    public static void V(an3 an3Var) {
        synchronized (an3Var) {
            int i2 = an3Var.g - 1;
            an3Var.g = i2;
            if (i2 > 0) {
                return;
            }
            ArrayList arrayList = an3Var.h;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                nativeFree(((Long) obj).longValue());
            }
            an3Var.h.clear();
        }
    }

    public static void W(Runnable runnable) {
        g.remove(runnable);
    }

    public static cn3 X(String str, ArrayList arrayList, ArrayList arrayList2) {
        an3 N = N(str);
        byte b2 = 0;
        if (N != null) {
            int i2 = -1;
            for (an3 an3Var : O()) {
                if (an3Var.c(str)) {
                    int T = (z(an3Var) ? 1 : 0) + (T(an3Var, str) * 1000);
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        String str2 = (String) obj;
                        if (!str.equals(str2) && an3Var.c(str2)) {
                            T += 10;
                        }
                    }
                    if (T > i2) {
                        N = an3Var;
                        i2 = T;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder(str);
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            String str3 = (String) obj2;
            if (!str3.equals(str) && N.c(str3)) {
                sb.append(',');
                sb.append(str3);
            }
        }
        return new cn3(N, sb.toString(), arrayList2, b2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static cn3 Y(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        Object[] objArr = 0;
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
        if (!y()) {
            ArrayList arrayList3 = new ArrayList();
            for (String str : I()) {
                if (A(str)) {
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
                return X(str2, arrayList3, arrayList2);
            }
        }
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            String str4 = (String) obj3;
            if (N(str4) != null) {
                return X(str4, arrayList2, arrayList2);
            }
        }
        an3[] O = O();
        an3 an3Var = null;
        if (O.length == 0) {
            do3.j();
            return null;
        }
        int length = O.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                break;
            }
            an3 an3Var2 = O[i5];
            if (z(an3Var2) && D(an3Var2)) {
                an3Var = an3Var2;
                break;
            }
            i5++;
        }
        for (an3 an3Var3 : O) {
            if (an3Var == null && z(an3Var3)) {
                an3Var = an3Var3;
            }
        }
        if (an3Var == null) {
            an3Var = O[0];
        }
        return new cn3((Object) an3Var, (Object) TextUtils.join(",", an3Var.b), (Object) arrayList2, (byte) (objArr == true ? 1 : 0));
    }

    public static cn3 Z(String[] strArr, float[] fArr, cn3 cn3Var, boolean z) {
        if (strArr == null || fArr == null || strArr.length != fArr.length) {
            return null;
        }
        an3[] O = O();
        if (O.length == 0) {
            return null;
        }
        an3[] an3VarArr = new an3[fArr.length];
        float[] fArr2 = new float[O.length];
        byte b2 = 0;
        for (int i2 = 0; i2 < fArr.length; i2++) {
            if (fArr[i2] >= 0.1f) {
                an3 M = M(strArr[i2], cn3Var, z, false);
                an3VarArr[i2] = M;
                if (M != null) {
                    for (int i3 = 0; i3 < O.length; i3++) {
                        if (O[i3] == an3VarArr[i2]) {
                            fArr2[i3] = fArr2[i3] + fArr[i2];
                        }
                    }
                }
            }
        }
        int i4 = 0;
        for (int i5 = 1; i5 < O.length; i5++) {
            if (fArr2[i5] > fArr2[i4]) {
                i4 = i5;
            }
        }
        if (fArr2[i4] == 0.0f) {
            return null;
        }
        an3 an3Var = O[i4];
        StringBuilder sb = new StringBuilder();
        int length = fArr.length;
        Integer[] numArr = new Integer[length];
        for (int i6 = 0; i6 < length; i6++) {
            numArr[i6] = Integer.valueOf(i6);
        }
        Arrays.sort(numArr, new qm3(fArr, b2));
        for (int i7 = 0; i7 < length; i7++) {
            int intValue = numArr[i7].intValue();
            if (fArr[intValue] >= 0.1f && an3VarArr[intValue] == an3Var) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(strArr[intValue]);
            }
        }
        String t = cn3Var.t();
        if (an3Var.c(t)) {
            if (!("," + ((Object) sb) + ",").contains("," + t + ",")) {
                sb.append(',');
                sb.append(t);
            }
        }
        return new cn3(an3Var, sb.toString(), (ArrayList) cn3Var.d, b2);
    }

    public static cn3 a0(String str, cn3 cn3Var, boolean z) {
        an3 M = M(str, cn3Var, z, true);
        if (M == null) {
            return null;
        }
        return new cn3((Object) M, (Object) str, cn3Var.d, (byte) 0);
    }

    public static boolean b0(String[] strArr, String[] strArr2) {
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

    public static void c0(String str) {
        ef7.e1().edit().putBoolean("asr_auto", false).putString("asr_langs", str).apply();
    }

    public static void d0(boolean z) {
        ef7.e1().edit().putBoolean("asr_auto", z).apply();
    }

    public static void e0(String str, String str2) {
        ef7.e1().edit().putString("asr_variant_" + str, str2).apply();
    }

    public static String f0() {
        if (y()) {
            return null;
        }
        String str = null;
        for (String str2 : I()) {
            if (A(str2)) {
                if (str != null) {
                    return null;
                }
                str = str2;
            }
        }
        return str;
    }

    public static void g0(float[] fArr, cn3 cn3Var, zm3 zm3Var, boolean[] zArr) {
        long nativeFileNew;
        String nativeFileNext;
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
        an3 an3Var = (an3) cn3Var.b;
        long h2 = h(an3Var);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (h2 == 0) {
            nativeFileNew = 0;
        } else {
            nativeFileNew = nativeFileNew(h2, fArr, an3Var.a((String) cn3Var.c), qia.o() == 0 ? 2 : 4);
        }
        if (nativeFileNew == 0) {
            if (h2 != 0) {
                V(an3Var);
            }
            Log.d("Dictation", "tinyasr: can't transcribe");
            hl.d3(new ie3(zArr, zm3Var, (byte) 15));
            return;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        while (!zArr[0] && (nativeFileNext = nativeFileNext(nativeFileNew)) != null) {
            try {
                try {
                    m(sb, new JSONArray(nativeFileNext), arrayList);
                } catch (Exception e2) {
                    Log.e("Dictation", "tinyasr: words " + nativeFileNext, e2);
                }
                S(zm3Var, zArr, sb.toString(), arrayList, false);
            } catch (Throwable th) {
                nativeFileFree(nativeFileNew);
                V(an3Var);
                throw th;
            }
        }
        Log.d("Dictation", "tinyasr: file " + cn3Var + " in " + nativeFileLang(nativeFileNew) + ", " + sb.length() + " chars in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        nativeFileFree(nativeFileNew);
        V(an3Var);
        S(zm3Var, zArr, sb.toString(), arrayList, true);
    }

    public static long h(an3 an3Var) {
        long j;
        synchronized (an3Var) {
            if (an3Var.f != 0) {
                an3Var.g++;
            }
            j = an3Var.f;
        }
        return j;
    }

    public static an3 h0(String str) {
        for (an3 an3Var : O()) {
            if (an3Var.c(str) && z(an3Var)) {
                ArrayList a2 = do3.a();
                if (do3.i(do3.f(a2, an3Var.c), new File(s(), an3Var.b())) || do3.i(do3.f(a2, "silero-vad"), new File(s(), "silero_vad.onnx"))) {
                    return an3Var;
                }
            }
        }
        return null;
    }

    public static void i(Runnable runnable) {
        g.add(runnable);
    }

    public static String i0(ArrayList arrayList) {
        if (arrayList.size() < 2 || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        int i2 = 0;
        String script = ULocale.addLikelySubtags(a3.a(n((String) arrayList.get(0)))).getScript();
        if (TextUtils.isEmpty(script)) {
            return null;
        }
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str = (String) obj;
            String[] split = str.split("-");
            if (split.length == 2 && split[1].equalsIgnoreCase(script)) {
                return str;
            }
        }
        return null;
    }

    public static void j(ArrayList arrayList, an3[] an3VarArr, String[] strArr, String[] strArr2, long j) {
        String P = P(strArr);
        List asList = Arrays.asList(strArr2);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = asList.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(n((String) it.next()));
        }
        String[] strArr3 = (String[]) linkedHashSet.toArray(new String[0]);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((an3) obj).a.equals(P)) {
                return;
            }
        }
        for (an3 an3Var : an3VarArr) {
            if (an3Var.a.equals(P)) {
                if (j > 0) {
                    an3Var.e = j;
                }
                an3Var.c = strArr2;
                arrayList.add(an3Var);
                return;
            }
        }
        arrayList.add(new an3(P, strArr3, strArr2, j));
    }

    public static String j0(an3 an3Var, String str) {
        String[] d2 = an3Var.d(str);
        if (d2.length == 0) {
            return str;
        }
        String string = ef7.e1().getString("asr_variant_" + str, null);
        int length = d2.length;
        for (int i2 = 0; i2 < length; i2++) {
            String str2 = d2[i2];
            if (str2.equalsIgnoreCase(string)) {
                return str2;
            }
        }
        return d2[0];
    }

    public static boolean k(String str, an3 an3Var, ArrayList arrayList) {
        if (arrayList == null || "en".equals(str) || arrayList.contains(str)) {
            return true;
        }
        if (!y() && A(str)) {
            return true;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str2 = (String) obj;
            if (!"en".equals(str2) && an3Var.c(str2)) {
                return false;
            }
        }
        return true;
    }

    public static int k0() {
        int i2 = i;
        if (i2 != 0) {
            return i2;
        }
        try {
            int nativeVersion = nativeVersion();
            i = nativeVersion;
            return nativeVersion;
        } catch (Throwable unused) {
            i = 1;
            return 1;
        }
    }

    public static boolean l() {
        for (an3 an3Var : O()) {
            if (z(an3Var)) {
                return true;
            }
        }
        return false;
    }

    public static void l0(an3 an3Var, boolean z, bn3 bn3Var) {
        if (an3Var.f != 0) {
            bn3Var.a(true);
            return;
        }
        byte b2 = 0;
        if (!z(an3Var) && !z && !do3.b()) {
            bn3Var.a(false);
            return;
        }
        an3Var.l.add(bn3Var);
        if (!z(an3Var)) {
            u(an3Var, false);
        } else {
            if (an3Var.i) {
                return;
            }
            an3Var.i = true;
            d.execute(new xm3(an3Var, b2));
        }
    }

    public static void m(StringBuilder sb, JSONArray jSONArray, ArrayList arrayList) {
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                String optString = optJSONObject != null ? optJSONObject.optString("text") : "";
                if (!optString.isEmpty()) {
                    if (sb.length() > 0 && !optJSONObject.optBoolean("join")) {
                        sb.append(' ');
                    }
                    if (arrayList != null) {
                        arrayList.add(Integer.valueOf(sb.length()));
                        arrayList.add(Integer.valueOf(optString.length() + sb.length()));
                        arrayList.add(Integer.valueOf(Math.round(((float) optJSONObject.optDouble("start")) * 1000.0f)));
                        arrayList.add(Integer.valueOf(Math.round(((float) optJSONObject.optDouble("end")) * 1000.0f)));
                    }
                    sb.append(optString);
                }
            }
        }
    }

    public static String n(String str) {
        int indexOf = str.indexOf(45);
        if (indexOf >= 0) {
            str = str.substring(0, indexOf);
        }
        return str.toLowerCase(Locale.ROOT);
    }

    private static native float[] nativeDecode(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeFileFree(long j);

    private static native String nativeFileLang(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeFileNew(long j, float[] fArr, String str, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native String nativeFileNext(long j);

    private static native void nativeFree(long j);

    private static native String[] nativeLangs(long j);

    private static native long nativeLoad(String str, String str2);

    private static native void nativePinFast();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String nativeSessionFinish(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeSessionFree(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeSessionNew(long j, String str, String str2, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native String nativeSessionPush(long j, byte[] bArr, int i2, int i3);

    private static native int nativeVersion();

    public static void o() {
        hl.d3(new wm3((byte) 0));
    }

    public static String p(String str, String str2, boolean z) {
        return str.isEmpty() ? str2 : str2.isEmpty() ? str : z ? str.concat(str2) : uv6.o(str, " ", str2);
    }

    public static void q() {
        for (an3 an3Var : O()) {
            synchronized (an3Var) {
                if (an3Var.f != 0) {
                    if (an3Var.g > 0) {
                        an3Var.h.add(Long.valueOf(an3Var.f));
                    } else {
                        nativeFree(an3Var.f);
                    }
                    an3Var.f = 0L;
                }
                an3Var.i = false;
            }
        }
        File[] listFiles = s().listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                file.delete();
            }
        }
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        File file2 = new File(context.getApplicationContext().getFilesDir(), "tinylid.bin");
        file2.delete();
        do3.g(file2);
        ef7.e1().edit().remove("tinylid_etag").remove("tinylid_checked").remove("tinylid_lang").apply();
        DictationLid.e = false;
        DictationLid.a.execute(new wm3((byte) 2));
        SharedPreferences.Editor edit = ef7.e1().edit();
        for (String str : ef7.e1().getAll().keySet()) {
            if (str.startsWith("tinyasr_etag_") || str.startsWith("tinyasr_checked_") || str.startsWith("tinyasr_manual_")) {
                edit.remove(str);
            }
        }
        edit.apply();
        SharedPreferences.Editor edit2 = ef7.e1().edit();
        for (String str2 : ef7.e1().getAll().keySet()) {
            if (str2.startsWith("speech_doc_")) {
                edit2.remove(str2);
            }
        }
        edit2.apply();
        U();
        Log.d("Dictation", "tinyasr: models, VAD and tinylid deleted");
        o();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static cn3 r(float[] fArr, cn3 cn3Var) {
        float[] fArr2;
        zn3 l;
        int min = Math.min(fArr.length, 1440000);
        byte[] bArr = new byte[min << 1];
        for (int i2 = 0; i2 < min; i2++) {
            int max = Math.max(-32768, Math.min(32767, Math.round(fArr[i2] * 32768.0f)));
            int i3 = i2 << 1;
            bArr[i3] = (byte) max;
            bArr[i3 + 1] = (byte) (max >> 8);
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
        cn3 cn3Var2 = null;
        if (DictationLid.c != 0) {
            try {
                fArr2 = (float[]) DictationLid.a.submit(new u73(bArr, iArr)).get();
            } catch (Exception unused2) {
            }
            l = DictationLid.l(0.6f, fArr2);
            if (l != null) {
                boolean z = l.c;
                String str = l.a;
                if (z) {
                    cn3Var2 = a0(str, cn3Var, true);
                } else if (!"other".equals(str) || l.b < 0.6f) {
                    cn3Var2 = Z(DictationLid.d, fArr2, cn3Var, true);
                }
            }
            if (cn3Var2 == null || (l != null && !"nospeech".equals(l.a))) {
                cn3Var = cn3Var2;
            }
            StringBuilder sb = new StringBuilder("tinylid: file, ");
            sb.append(iArr[0]);
            sb.append(" ms speech in ");
            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            sb.append(" ms: ");
            sb.append(l);
            sb.append(" → ");
            sb.append(cn3Var == null ? cn3Var : "unknown language");
            Log.d("Dictation", sb.toString());
            return cn3Var;
        }
        fArr2 = null;
        l = DictationLid.l(0.6f, fArr2);
        if (l != null) {
        }
        if (cn3Var2 == null) {
        }
        cn3Var = cn3Var2;
        StringBuilder sb2 = new StringBuilder("tinylid: file, ");
        sb2.append(iArr[0]);
        sb2.append(" ms speech in ");
        sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
        sb2.append(" ms: ");
        sb2.append(l);
        sb2.append(" → ");
        sb2.append(cn3Var == null ? cn3Var : "unknown language");
        Log.d("Dictation", sb2.toString());
        return cn3Var;
    }

    public static File s() {
        return new File(a.b.getFilesDir(), "tinyasr");
    }

    public static void t(an3 an3Var) {
        if (an3Var == null || z(an3Var)) {
            return;
        }
        ef7.e1().edit().putBoolean("tinyasr_manual_" + an3Var.a, true).apply();
        u(an3Var, false);
    }

    public static void u(an3 an3Var, boolean z) {
        long j;
        if (an3Var.j) {
            return;
        }
        byte b2 = 1;
        an3Var.j = true;
        an3Var.k = 0.0f;
        if (!new File(s(), "silero_vad.onnx").exists()) {
            TLRPC.TL_transcriptionModel f2 = do3.f(do3.a(), "silero-vad");
            if ((f2 != null ? f2.document.size : 0L) > 0) {
                TLRPC.TL_transcriptionModel f3 = do3.f(do3.a(), "silero-vad");
                j = f3 != null ? f3.document.size : 0L;
            } else {
                j = 2300000;
            }
            h.putIfAbsent("silero_vad.onnx", new long[]{0, j});
            o();
        }
        if (!new File(s(), an3Var.b()).exists()) {
            h.putIfAbsent(an3Var.b(), new long[]{0, an3Var.e});
            o();
        }
        o();
        e.execute(new tm3(z, an3Var, b2));
    }

    public static int v(String str, TLRPC.TL_transcriptionModel tL_transcriptionModel, an3 an3Var, boolean z) {
        File file = new File(s(), str);
        if (tL_transcriptionModel == null && !file.exists()) {
            Log.d("Dictation", "tinyasr: " + str + " isn't on the server");
        }
        try {
            return do3.c(tL_transcriptionModel, file, z, new pu2((Object) str, (Object) an3Var, (Object) new long[]{0}, (byte) 7));
        } finally {
            K(str);
        }
    }

    public static boolean w(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            jSONArray = jSONArray2;
        }
        JSONObject optJSONObject = jSONArray != null ? jSONArray.optJSONObject(0) : null;
        return optJSONObject != null && optJSONObject.optBoolean("join");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean x(int i2) {
        boolean z;
        if (wec.q(i2)) {
            ef7 s1 = ef7.s1(i2);
            String str = s1.l4.m0.f;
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

    public static boolean y() {
        return ef7.e1().getBoolean("asr_auto", true);
    }

    public static boolean z(an3 an3Var) {
        return an3Var != null && new File(s(), an3Var.b()).exists() && new File(s(), "silero_vad.onnx").exists();
    }
}
