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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class DictationAsr {
    public static boolean c;
    public static int j;
    public static volatile lo3[] a = new lo3[0];
    public static volatile String[] b = new String[0];
    public static final String[][] d = {new String[]{"uz-Latn", "uz-Latin-Russian", "uz-Cyrl"}};
    public static final ExecutorService e = Executors.newSingleThreadExecutor();
    public static final ExecutorService f = Executors.newSingleThreadExecutor();
    public static final ExecutorService g = Executors.newSingleThreadExecutor();
    public static final ArrayList h = new ArrayList();
    public static final ConcurrentHashMap i = new ConcurrentHashMap();

    public static boolean A(lo3 lo3Var) {
        return lo3Var != null && lo3Var.j;
    }

    public static boolean B() {
        return lka.o() == 2;
    }

    public static boolean C(String str) {
        String string = yg7.e1().getString("asr_langs", null);
        if (string != null) {
            return ig4.y(",", string, ",").contains("," + str + ",");
        }
        if (str != null) {
            lo3[] S = S();
            int length = S.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                lo3 lo3Var = S[i2];
                if (!lo3Var.c(str) || !z(lo3Var)) {
                    i2++;
                } else if (yg7.e1().getBoolean("tinyasr_user_lang_".concat(str), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean D(lo3 lo3Var) {
        return (lo3Var == null || lo3Var.f == 0) ? false : true;
    }

    public static boolean E(int i2) {
        if (xgc.h(i2).p()) {
            return yg7.e1().getBoolean("asr_local_premium", false);
        }
        return true;
    }

    public static boolean F(lo3 lo3Var) {
        if (lo3Var != null) {
            if (yg7.e1().getBoolean("tinyasr_manual_" + lo3Var.a, false)) {
                return true;
            }
        }
        return false;
    }

    public static boolean G(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                byte[] bArr = new byte[4];
                int read = fileInputStream.read(bArr);
                if (read == 4 && bArr[0] == 79 && bArr[1] == 103 && bArr[2] == 103 && bArr[3] == 83) {
                    fileInputStream.close();
                    return true;
                }
                ue4.b("Dictation: tinyasr: isOgg=false read=" + read + " magic=" + String.format(Locale.US, "%02x%02x%02x%02x", Integer.valueOf(bArr[0] & 255), Integer.valueOf(bArr[1] & 255), Integer.valueOf(bArr[2] & 255), Integer.valueOf(bArr[3] & 255)));
                fileInputStream.close();
                return false;
            } finally {
            }
        } catch (IOException e2) {
            ue4.b("Dictation: tinyasr: isOgg io error: " + e2);
            return false;
        }
    }

    public static boolean H() {
        boolean z = d21.a;
        return yg7.e1().getBoolean("asr_show_detected", false);
    }

    public static boolean I() {
        return x(xgc.t0) && qp3.h();
    }

    public static boolean J() {
        if (I()) {
            return l() || qp3.b();
        }
        return false;
    }

    public static void K(String str, boolean[] zArr, p8c p8cVar, no3 no3Var) {
        float[] fArr;
        byte b2 = 0;
        try {
            File file = new File(str);
            if (G(str)) {
                int[] iArr = new int[3];
                fArr = nativeDecode(str, iArr);
                if (fArr == null) {
                    ue4.b("Dictation: tinyasr: nativeDecode failed err=" + iArr[0] + " errno=" + iArr[1] + " read=" + iArr[2] + " len=" + file.length());
                }
            } else {
                fArr = kdb.b(new sp4((Object) file.getAbsolutePath(), (Object) file, (byte) 29), 0L, 0L, new long[1], null);
                if (fArr == null) {
                    ue4.b("Dictation: tinyasr: decodeAudio returned null (not ogg, exists=" + file.exists() + " canRead=" + file.canRead() + " len=" + file.length() + ")");
                }
            }
        } catch (Throwable th) {
            ue4.e("Dictation: tinyasr: decode failed", th);
            fArr = null;
        }
        if (fArr != null) {
            ol.d3(new co3(zArr, !zArr[0] ? r(fArr, no3Var) : no3Var, p8cVar, fArr));
            return;
        }
        ue4.b("Dictation: tinyasr: can't decode " + str);
        ol.d3(new bo3(zArr, p8cVar, b2));
    }

    public static String[] L() {
        if (!c) {
            Y();
        }
        return b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void M(lo3 lo3Var) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        File file = new File(s(), lo3Var.b());
        File file2 = new File(s(), "silero_vad.onnx");
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        try {
            long nativeLoad = nativeLoad(file.getAbsolutePath(), file2.getAbsolutePath());
            if (nativeLoad == 0) {
                ue4.d("Dictation: tinyasr: " + lo3Var.a + " rejected (" + file.length() + " + " + file2.length() + " bytes)");
                file.delete();
                qp3.g(file);
                SharedPreferences.Editor edit = yg7.e1().edit();
                StringBuilder sb = new StringBuilder("tinyasr_checked_");
                sb.append(lo3Var.a);
                edit.remove(sb.toString()).apply();
                lo3Var.i = false;
                if (lo3Var.f == 0) {
                    ol.d3(new do3(z, lo3Var, objArr4 == true ? 1 : 0));
                }
                o();
                return;
            }
            String[] nativeLangs = nativeLangs(nativeLoad);
            if (nativeLangs != null && nativeLangs.length > 0) {
                lo3Var.d = nativeLangs;
            }
            synchronized (lo3Var) {
                long j2 = lo3Var.f;
                lo3Var.f = nativeLoad;
                if (j2 != 0) {
                    if (lo3Var.g > 0) {
                        lo3Var.h.add(Long.valueOf(j2));
                    } else {
                        nativeFree(j2);
                    }
                }
            }
            ue4.b("Dictation: tinyasr: " + lo3Var.a + " loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            ol.d3(new do3(true, lo3Var, objArr3 == true ? 1 : 0));
        } catch (Throwable th) {
            ue4.e("Dictation: tinyasr: load failed", th);
            lo3Var.i = false;
            ol.d3(new do3(objArr2 == true ? 1 : 0, lo3Var, objArr == true ? 1 : 0));
        }
    }

    public static void N(String str) {
        if (str == null) {
            return;
        }
        yg7.e1().edit().putBoolean("tinyasr_user_lang_".concat(str), true).apply();
    }

    public static void O(String str) {
        if (i.remove(str) != null) {
            o();
        }
    }

    public static boolean P(long[] jArr) {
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

    public static lo3 Q(String str, no3 no3Var, boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2 = z ? null : (ArrayList) no3Var.d;
        lo3 lo3Var = (lo3) no3Var.b;
        if (lo3Var.c(str) && k(str, lo3Var, arrayList2)) {
            return lo3Var;
        }
        boolean z3 = z || z2 || (arrayList2 != null && arrayList2.contains(str)) || (!y() && C(str));
        for (lo3 lo3Var2 : S()) {
            if (lo3Var2.c(str) && z(lo3Var2) && ((z3 || F(lo3Var2)) && k(str, lo3Var2, arrayList2))) {
                return lo3Var2;
            }
        }
        lo3 R = R(str);
        if (R == null || (((arrayList = (ArrayList) no3Var.d) == null || !arrayList.contains(str)) && !(z2 && k(str, R, arrayList2)))) {
            return null;
        }
        return R;
    }

    public static lo3 R(String str) {
        lo3 lo3Var = null;
        for (lo3 lo3Var2 : S()) {
            if (lo3Var2.c(str) && (lo3Var == null || X(lo3Var2, str) > X(lo3Var, str))) {
                lo3Var = lo3Var2;
            }
        }
        return lo3Var;
    }

    public static lo3[] S() {
        if (!c) {
            Y();
        }
        return a;
    }

    public static String T(String[] strArr) {
        for (String str : strArr) {
            if (str.indexOf(45) >= 0) {
                return TextUtils.join("+", strArr);
            }
        }
        return TextUtils.join("-", strArr);
    }

    public static boolean U(lo3 lo3Var) {
        return (lo3Var == null || lo3Var.f != 0 || z(lo3Var) || qp3.b()) ? false : true;
    }

    public static void V() {
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
    }

    public static void W(ko3 ko3Var, boolean[] zArr, String str, ArrayList arrayList, boolean z) {
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        ol.d3(new ye7((Object) zArr, (Object) ko3Var, (Object) str, (Object) iArr, z, (byte) 9));
    }

    public static int X(lo3 lo3Var, String str) {
        String[] d2 = lo3Var.d(str);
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

    public static synchronized void Y() {
        lo3 lo3Var;
        int i2;
        String[] strArr;
        synchronized (DictationAsr.class) {
            c = true;
            lo3[] lo3VarArr = a;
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
            ArrayList a2 = qp3.a();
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
                            if (g0(strArr4, strArr2)) {
                                strArr3 = strArr4;
                            }
                        }
                        j(arrayList, lo3VarArr, strArr3, strArr2, tL_transcriptionModel.document.size);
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
                    z |= g0(((lo3) obj2).c, strArr5);
                }
                if (!z) {
                    j(arrayList, lo3VarArr, strArr5, strArr5, new File(s(), T(strArr5) + ".tzf").length());
                }
                i8 = i9;
            }
            loop6: while (true) {
                int size5 = arrayList.size();
                int i11 = i3;
                while (i11 < size5) {
                    Object obj3 = arrayList.get(i11);
                    i11++;
                    lo3Var = (lo3) obj3;
                    String[] strArr6 = lo3Var.b;
                    int length2 = strArr6.length;
                    int i12 = i3;
                    int i13 = i12;
                    while (i12 < length2) {
                        String str = strArr6[i12];
                        int X = X(lo3Var, str);
                        int size6 = arrayList.size();
                        int i14 = i3;
                        int i15 = i14;
                        while (i15 < size6) {
                            Object obj4 = arrayList.get(i15);
                            i15++;
                            lo3 lo3Var2 = (lo3) obj4;
                            if (lo3Var2 != lo3Var) {
                                i14 = Math.max(i14, X(lo3Var2, str));
                            }
                        }
                        if (i14 < X || i14 == 0) {
                            i2 = i3;
                            break;
                        } else {
                            i13 |= i14 > X ? 1 : i3;
                            i12++;
                        }
                    }
                    i2 = 1;
                    int size7 = arrayList.size();
                    int i16 = i3;
                    while (i16 < size7) {
                        Object obj5 = arrayList.get(i16);
                        i16++;
                        lo3 lo3Var3 = (lo3) obj5;
                        if (i13 == 0 && lo3Var3 != lo3Var) {
                            int length3 = lo3Var3.b.length;
                            String[] strArr7 = lo3Var.b;
                            if (length3 > strArr7.length) {
                                int length4 = strArr7.length;
                                boolean z2 = true;
                                for (int i17 = i3; i17 < length4; i17++) {
                                    String str2 = strArr7[i17];
                                    z2 &= X(lo3Var3, str2) >= X(lo3Var, str2);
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
                arrayList.remove(lo3Var);
                i3 = 0;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size8 = arrayList.size();
            int i18 = 0;
            while (i18 < size8) {
                Object obj6 = arrayList.get(i18);
                i18++;
                Collections.addAll(linkedHashSet, ((lo3) obj6).b);
            }
            a = (lo3[]) arrayList.toArray(new lo3[0]);
            b = (String[]) linkedHashSet.toArray(new String[0]);
        }
    }

    public static void Z(lo3 lo3Var) {
        synchronized (lo3Var) {
            int i2 = lo3Var.g - 1;
            lo3Var.g = i2;
            if (i2 > 0) {
                return;
            }
            ArrayList arrayList = lo3Var.h;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                nativeFree(((Long) obj).longValue());
            }
            lo3Var.h.clear();
        }
    }

    public static void a0(Runnable runnable) {
        h.remove(runnable);
    }

    public static no3 b0(String str, ArrayList arrayList, ArrayList arrayList2) {
        lo3 R = R(str);
        byte b2 = 0;
        if (R != null) {
            int i2 = -1;
            for (lo3 lo3Var : S()) {
                if (lo3Var.c(str)) {
                    int X = (z(lo3Var) ? 1 : 0) + (X(lo3Var, str) * 1000);
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        String str2 = (String) obj;
                        if (!str.equals(str2) && lo3Var.c(str2)) {
                            X += 10;
                        }
                    }
                    if (X > i2) {
                        R = lo3Var;
                        i2 = X;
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
            if (!str3.equals(str) && R.c(str3)) {
                sb.append(',');
                sb.append(str3);
            }
        }
        return new no3(R, sb.toString(), arrayList2, b2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static no3 c0(ArrayList arrayList) {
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
            for (String str : L()) {
                if (C(str)) {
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
                return b0(str2, arrayList3, arrayList2);
            }
        }
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            String str4 = (String) obj3;
            if (R(str4) != null) {
                return b0(str4, arrayList2, arrayList2);
            }
        }
        lo3[] S = S();
        lo3 lo3Var = null;
        if (S.length == 0) {
            qp3.j();
            return null;
        }
        int length = S.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                break;
            }
            lo3 lo3Var2 = S[i5];
            if (z(lo3Var2) && F(lo3Var2)) {
                lo3Var = lo3Var2;
                break;
            }
            i5++;
        }
        for (lo3 lo3Var3 : S) {
            if (lo3Var == null && z(lo3Var3)) {
                lo3Var = lo3Var3;
            }
        }
        if (lo3Var == null) {
            lo3Var = S[0];
        }
        return new no3((Object) lo3Var, (Object) TextUtils.join(",", lo3Var.b), (Object) arrayList2, (byte) (objArr == true ? 1 : 0));
    }

    public static no3 d0(String[] strArr, float[] fArr, no3 no3Var, boolean z) {
        if (strArr == null || fArr == null || strArr.length != fArr.length) {
            return null;
        }
        lo3[] S = S();
        if (S.length == 0) {
            return null;
        }
        lo3[] lo3VarArr = new lo3[fArr.length];
        float[] fArr2 = new float[S.length];
        byte b2 = 0;
        for (int i2 = 0; i2 < fArr.length; i2++) {
            if (fArr[i2] >= 0.1f) {
                lo3 Q = Q(strArr[i2], no3Var, z, false);
                lo3VarArr[i2] = Q;
                if (Q != null) {
                    for (int i3 = 0; i3 < S.length; i3++) {
                        if (S[i3] == lo3VarArr[i2]) {
                            fArr2[i3] = fArr2[i3] + fArr[i2];
                        }
                    }
                }
            }
        }
        int i4 = 0;
        for (int i5 = 1; i5 < S.length; i5++) {
            if (fArr2[i5] > fArr2[i4]) {
                i4 = i5;
            }
        }
        if (fArr2[i4] == 0.0f) {
            return null;
        }
        lo3 lo3Var = S[i4];
        StringBuilder sb = new StringBuilder();
        int length = fArr.length;
        Integer[] numArr = new Integer[length];
        for (int i6 = 0; i6 < length; i6++) {
            numArr[i6] = Integer.valueOf(i6);
        }
        Arrays.sort(numArr, new jo3(fArr, b2));
        for (int i7 = 0; i7 < length; i7++) {
            int intValue = numArr[i7].intValue();
            if (fArr[intValue] >= 0.1f && lo3VarArr[intValue] == lo3Var) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(strArr[intValue]);
            }
        }
        String t = no3Var.t();
        if (lo3Var.c(t)) {
            if (!("," + ((Object) sb) + ",").contains("," + t + ",")) {
                sb.append(',');
                sb.append(t);
            }
        }
        return new no3(lo3Var, sb.toString(), (ArrayList) no3Var.d, b2);
    }

    public static no3 e0(String str, no3 no3Var) {
        byte b2 = 0;
        lo3 Q = Q(str, no3Var, false, false);
        if (Q == null) {
            return null;
        }
        return new no3(Q, str, (ArrayList) no3Var.d, b2);
    }

    public static no3 f0(String str, no3 no3Var, boolean z) {
        lo3 Q = Q(str, no3Var, z, true);
        if (Q == null) {
            return null;
        }
        return new no3((Object) Q, (Object) str, no3Var.d, (byte) 0);
    }

    public static boolean g0(String[] strArr, String[] strArr2) {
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

    public static long h(lo3 lo3Var) {
        long j2;
        synchronized (lo3Var) {
            if (lo3Var.f != 0) {
                lo3Var.g++;
            }
            j2 = lo3Var.f;
        }
        return j2;
    }

    public static void h0(String str) {
        yg7.e1().edit().putBoolean("asr_auto", false).putString("asr_langs", str).apply();
    }

    public static void i(Runnable runnable) {
        h.add(runnable);
    }

    public static void i0(boolean z) {
        yg7.e1().edit().putBoolean("asr_auto", z).apply();
    }

    public static void j(ArrayList arrayList, lo3[] lo3VarArr, String[] strArr, String[] strArr2, long j2) {
        String T = T(strArr);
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
            if (((lo3) obj).a.equals(T)) {
                return;
            }
        }
        for (lo3 lo3Var : lo3VarArr) {
            if (lo3Var.a.equals(T)) {
                if (j2 > 0) {
                    lo3Var.e = j2;
                }
                lo3Var.c = strArr2;
                arrayList.add(lo3Var);
                return;
            }
        }
        arrayList.add(new lo3(T, strArr3, strArr2, j2));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void j0(String str, boolean z) {
        int i2;
        StringBuilder sb = new StringBuilder();
        String[] L = L();
        int length = L.length;
        while (i2 < length) {
            String str2 = L[i2];
            if (str2.equals(str)) {
                i2 = z ? 0 : i2 + 1;
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(str2);
            } else {
                if (!C(str2)) {
                }
                if (sb.length() > 0) {
                }
                sb.append(str2);
            }
        }
        SharedPreferences.Editor putString = yg7.e1().edit().putString("asr_langs", sb.toString());
        if (sb.length() == 0) {
            putString.putBoolean("asr_auto", true);
        }
        putString.apply();
    }

    public static boolean k(String str, lo3 lo3Var, ArrayList arrayList) {
        if (arrayList == null || "en".equals(str) || arrayList.contains(str)) {
            return true;
        }
        if (!y() && C(str)) {
            return true;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str2 = (String) obj;
            if (!"en".equals(str2) && lo3Var.c(str2)) {
                return false;
            }
        }
        return true;
    }

    public static void k0(String str, String str2) {
        yg7.e1().edit().putString("asr_variant_" + str, str2).apply();
    }

    public static boolean l() {
        for (lo3 lo3Var : S()) {
            if (z(lo3Var)) {
                return true;
            }
        }
        return false;
    }

    public static String l0() {
        if (y()) {
            return null;
        }
        String str = null;
        for (String str2 : L()) {
            if (C(str2)) {
                if (str != null) {
                    return null;
                }
                str = str2;
            }
        }
        return str;
    }

    public static void m(StringBuilder sb, JSONArray jSONArray, ArrayList arrayList, int i2) {
        if (jSONArray != null) {
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i3);
                String optString = optJSONObject != null ? optJSONObject.optString("text") : "";
                if (!optString.isEmpty()) {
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
                }
            }
        }
    }

    public static void m0(float[] fArr, no3 no3Var, ko3 ko3Var, boolean[] zArr) {
        long nativeFileNew;
        String nativeFileNext;
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
        lo3 lo3Var = (lo3) no3Var.b;
        long h2 = h(lo3Var);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (h2 == 0) {
            nativeFileNew = 0;
        } else {
            nativeFileNew = nativeFileNew(h2, fArr, lo3Var.a((String) no3Var.c), B() ? 4 : 2);
        }
        if (nativeFileNew == 0) {
            if (h2 != 0) {
                Z(lo3Var);
            }
            ue4.b("Dictation: tinyasr: can't transcribe");
            ol.d3(new ui3(zArr, ko3Var, (byte) 14));
            return;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        while (!zArr[0] && (nativeFileNext = nativeFileNext(nativeFileNew)) != null) {
            try {
                try {
                    m(sb, new JSONArray(nativeFileNext), arrayList, 0);
                } catch (Exception e2) {
                    ue4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e2.getClass().getSimpleName());
                }
                W(ko3Var, zArr, sb.toString(), arrayList, false);
            } catch (Throwable th) {
                nativeFileFree(nativeFileNew);
                Z(lo3Var);
                throw th;
            }
        }
        ue4.b("Dictation: tinyasr: file " + no3Var + " in " + nativeFileLang(nativeFileNew) + ", " + sb.length() + " chars in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        nativeFileFree(nativeFileNew);
        Z(lo3Var);
        W(ko3Var, zArr, sb.toString(), arrayList, true);
    }

    public static String n(String str) {
        int indexOf = str.indexOf(45);
        if (indexOf >= 0) {
            str = str.substring(0, indexOf);
        }
        return str.toLowerCase(Locale.ROOT);
    }

    public static lo3 n0(String str) {
        for (lo3 lo3Var : S()) {
            if (lo3Var.c(str) && z(lo3Var)) {
                ArrayList a2 = qp3.a();
                if (qp3.i(qp3.f(a2, lo3Var.c), new File(s(), lo3Var.b())) || qp3.i(qp3.f(a2, "silero-vad"), new File(s(), "silero_vad.onnx"))) {
                    return lo3Var;
                }
            }
        }
        return null;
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

    private static native long nativeLoad(String str, String str2);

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

    public static void o() {
        ol.d3(new go3((byte) 0));
    }

    public static float o0(String str) {
        float f2 = 0.0f;
        if (str == null) {
            return 0.0f;
        }
        for (lo3 lo3Var : S()) {
            if (lo3Var.c(str) && A(lo3Var)) {
                synchronized (lo3Var.m) {
                    if (lo3Var.m.contains(str)) {
                        f2 = Math.max(f2, lo3Var.k);
                    }
                }
            }
        }
        return f2;
    }

    public static String p(String str, String str2, boolean z) {
        return str.isEmpty() ? str2 : str2.isEmpty() ? str : z ? str.concat(str2) : ig4.y(str, " ", str2);
    }

    public static String p0(ArrayList arrayList) {
        if (arrayList.size() < 2) {
            return null;
        }
        int i2 = 0;
        String n = n((String) arrayList.get(0));
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            String str = (String) obj;
            if (str.equalsIgnoreCase(n)) {
                return str;
            }
        }
        if (Build.VERSION.SDK_INT < 24) {
            return null;
        }
        String script = ULocale.addLikelySubtags(a3.a(n)).getScript();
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

    public static void q() {
        for (lo3 lo3Var : S()) {
            synchronized (lo3Var) {
                if (lo3Var.f != 0) {
                    if (lo3Var.g > 0) {
                        lo3Var.h.add(Long.valueOf(lo3Var.f));
                    } else {
                        nativeFree(lo3Var.f);
                    }
                    lo3Var.f = 0L;
                }
                lo3Var.i = false;
            }
            synchronized (lo3Var.m) {
                lo3Var.m.clear();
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
        qp3.g(file2);
        yg7.e1().edit().remove("tinylid_etag").remove("tinylid_checked").remove("tinylid_lang").apply();
        DictationLid.e = false;
        DictationLid.a.execute(new go3((byte) 2));
        SharedPreferences.Editor edit = yg7.e1().edit();
        for (String str : yg7.e1().getAll().keySet()) {
            if (str.startsWith("tinyasr_etag_") || str.startsWith("tinyasr_checked_") || str.startsWith("tinyasr_manual_") || str.startsWith("tinyasr_user_lang_")) {
                edit.remove(str);
            }
        }
        edit.apply();
        SharedPreferences.Editor edit2 = yg7.e1().edit();
        for (String str2 : yg7.e1().getAll().keySet()) {
            if (str2.startsWith("speech_doc_")) {
                edit2.remove(str2);
            }
        }
        edit2.apply();
        Y();
        ue4.b("Dictation: tinyasr: models, VAD and tinylid deleted");
        o();
    }

    public static String q0(lo3 lo3Var, String str) {
        String[] d2 = lo3Var.d(str);
        if (d2.length == 0) {
            return str;
        }
        String string = yg7.e1().getString("asr_variant_" + str, null);
        int length = d2.length;
        for (int i2 = 0; i2 < length; i2++) {
            String str2 = d2[i2];
            if (str2.equalsIgnoreCase(string)) {
                return str2;
            }
        }
        return d2[0];
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static no3 r(float[] fArr, no3 no3Var) {
        float[] fArr2;
        mp3 l;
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
        no3 no3Var2 = null;
        if (DictationLid.c != 0) {
            try {
                fArr2 = (float[]) DictationLid.a.submit(new h93(bArr, iArr)).get();
            } catch (Exception unused2) {
            }
            l = DictationLid.l(0.6f, fArr2);
            if (l != null) {
                boolean z = l.c;
                String str = l.a;
                if (z) {
                    no3Var2 = f0(str, no3Var, true);
                } else if (!"other".equals(str) || l.b < 0.6f) {
                    no3Var2 = d0(DictationLid.d, fArr2, no3Var, true);
                }
            }
            if (no3Var2 == null || (l != null && !"nospeech".equals(l.a))) {
                no3Var = no3Var2;
            }
            StringBuilder sb = new StringBuilder("Dictation: tinylid: file, ");
            sb.append(iArr[0]);
            sb.append(" ms speech in ");
            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            sb.append(" ms: ");
            sb.append(l);
            sb.append(" → ");
            sb.append(no3Var == null ? no3Var : "unknown language");
            ue4.b(sb.toString());
            return no3Var;
        }
        fArr2 = null;
        l = DictationLid.l(0.6f, fArr2);
        if (l != null) {
        }
        if (no3Var2 == null) {
        }
        no3Var = no3Var2;
        StringBuilder sb2 = new StringBuilder("Dictation: tinylid: file, ");
        sb2.append(iArr[0]);
        sb2.append(" ms speech in ");
        sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
        sb2.append(" ms: ");
        sb2.append(l);
        sb2.append(" → ");
        sb2.append(no3Var == null ? no3Var : "unknown language");
        ue4.b(sb2.toString());
        return no3Var;
    }

    public static int r0() {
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

    public static File s() {
        return new File(a.b.getFilesDir(), "tinyasr");
    }

    public static void s0(lo3 lo3Var, boolean z, mo3 mo3Var) {
        if (lo3Var.f != 0) {
            mo3Var.a(true);
            return;
        }
        byte b2 = 0;
        if (!z(lo3Var) && !z && !qp3.b()) {
            mo3Var.a(false);
            return;
        }
        lo3Var.l.add(mo3Var);
        if (!z(lo3Var)) {
            u(lo3Var, false);
        } else {
            if (lo3Var.i) {
                return;
            }
            lo3Var.i = true;
            e.execute(new ho3(lo3Var, b2));
        }
    }

    public static void t(lo3 lo3Var, String str) {
        if (lo3Var != null) {
            if (z(lo3Var)) {
                if (str != null) {
                    N(str);
                    o();
                    return;
                }
                return;
            }
            yg7.e1().edit().putBoolean("tinyasr_manual_" + lo3Var.a, true).apply();
            if (str != null) {
                synchronized (lo3Var.m) {
                    lo3Var.m.add(str);
                }
                if (lo3Var.j) {
                    o();
                    return;
                }
            }
            u(lo3Var, false);
            Context context = a.b;
            if (context == null) {
                ExecutorService executorService = DictationLid.a;
            } else {
                DictationLid.a(context, true, true);
            }
        }
    }

    public static void u(lo3 lo3Var, boolean z) {
        long j2;
        if (lo3Var.j) {
            return;
        }
        byte b2 = 1;
        lo3Var.j = true;
        lo3Var.k = 0.0f;
        if (!new File(s(), "silero_vad.onnx").exists()) {
            TLRPC.TL_transcriptionModel f2 = qp3.f(qp3.a(), "silero-vad");
            if ((f2 != null ? f2.document.size : 0L) > 0) {
                TLRPC.TL_transcriptionModel f3 = qp3.f(qp3.a(), "silero-vad");
                j2 = f3 != null ? f3.document.size : 0L;
            } else {
                j2 = 2300000;
            }
            i.putIfAbsent("silero_vad.onnx", new long[]{0, j2});
            o();
        }
        if (!new File(s(), lo3Var.b()).exists()) {
            i.putIfAbsent(lo3Var.b(), new long[]{0, lo3Var.e});
            o();
        }
        o();
        f.execute(new do3(z, lo3Var, b2));
    }

    public static int v(String str, TLRPC.TL_transcriptionModel tL_transcriptionModel, lo3 lo3Var, boolean z) {
        File file = new File(s(), str);
        if (tL_transcriptionModel == null && !file.exists()) {
            ue4.b("Dictation: tinyasr: " + str + " isn't on the server");
        }
        try {
            return qp3.c(tL_transcriptionModel, file, z, new bw2((Object) str, (Object) lo3Var, (Object) new long[]{0}, (byte) 7));
        } finally {
            O(str);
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
        if (xgc.q(i2)) {
            yg7 s1 = yg7.s1(i2);
            String str = s1.l4.n0.f;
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
        return yg7.e1().getBoolean("asr_auto", true);
    }

    public static boolean z(lo3 lo3Var) {
        return lo3Var != null && new File(s(), lo3Var.b()).exists() && new File(s(), "silero_vad.onnx").exists();
    }
}
