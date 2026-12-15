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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class DictationAsr {
    public static boolean c;
    public static int j;
    public static volatile hp3[] a = new hp3[0];
    public static volatile String[] b = new String[0];
    public static final String[][] d = {new String[]{"uz-Latn", "uz-Latin-Russian", "uz-Cyrl"}};
    public static final ExecutorService e = Executors.newSingleThreadExecutor();
    public static final ExecutorService f = Executors.newSingleThreadExecutor();
    public static final ExecutorService g = Executors.newSingleThreadExecutor();
    public static final ArrayList h = new ArrayList();
    public static final ConcurrentHashMap i = new ConcurrentHashMap();

    public static boolean A() {
        return ij7.e1().getBoolean("asr_auto", true);
    }

    public static boolean B(hp3 hp3Var) {
        return hp3Var != null && new File(t(), hp3Var.b()).exists() && new File(t(), "silero_vad.onnx").exists();
    }

    public static boolean C(hp3 hp3Var) {
        return hp3Var != null && hp3Var.m;
    }

    public static boolean D() {
        return doa.o() == 2;
    }

    public static boolean E(String str) {
        String string = ij7.e1().getString("asr_langs", null);
        if (string != null) {
            return go4.x(",", string, ",").contains("," + str + ",");
        }
        if (str != null) {
            hp3[] X = X();
            int length = X.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                hp3 hp3Var = X[i2];
                if (!hp3Var.c(str) || !B(hp3Var)) {
                    i2++;
                } else if (ij7.e1().getBoolean("tinyasr_user_lang_".concat(str), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean F() {
        if (A()) {
            return true;
        }
        int i2 = 0;
        for (String str : Q()) {
            if (E(str) && (i2 = i2 + 1) > 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean G(hp3 hp3Var) {
        return (hp3Var == null || hp3Var.f == 0) ? false : true;
    }

    public static boolean H(int i2) {
        if (wkc.h(i2).p()) {
            return ij7.e1().getBoolean("asr_local_premium", false);
        }
        return true;
    }

    public static boolean I(int i2) {
        return z(i2) && lq3.h();
    }

    public static boolean J(hp3 hp3Var) {
        if (hp3Var != null) {
            if (ij7.e1().getBoolean("tinyasr_manual_" + hp3Var.a, false)) {
                return true;
            }
        }
        return false;
    }

    public static boolean K(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                byte[] bArr = new byte[4];
                int read = fileInputStream.read(bArr);
                if (read == 4 && bArr[0] == 79 && bArr[1] == 103 && bArr[2] == 103 && bArr[3] == 83) {
                    fileInputStream.close();
                    return true;
                }
                zf4.b("Dictation: tinyasr: isOgg=false read=" + read + " magic=" + String.format(Locale.US, "%02x%02x%02x%02x", Integer.valueOf(bArr[0] & 255), Integer.valueOf(bArr[1] & 255), Integer.valueOf(bArr[2] & 255), Integer.valueOf(bArr[3] & 255)));
                fileInputStream.close();
                return false;
            } finally {
            }
        } catch (IOException e2) {
            zf4.b("Dictation: tinyasr: isOgg io error: " + e2);
            return false;
        }
    }

    public static boolean L() {
        return ij7.e1().getBoolean("asr_paragraphs", true);
    }

    public static boolean M() {
        boolean z = o21.a;
        return ij7.e1().getBoolean("asr_show_detected", false);
    }

    public static boolean N() {
        return z(wkc.t0) && lq3.h();
    }

    public static boolean O() {
        if (N()) {
            return m() || lq3.b();
        }
        return false;
    }

    public static void P(String str, boolean[] zArr, rcc rccVar, jp3 jp3Var) {
        float[] fArr;
        byte b2 = 0;
        try {
            File file = new File(str);
            if (K(str)) {
                int[] iArr = new int[3];
                fArr = nativeDecode(str, iArr);
                if (fArr == null) {
                    zf4.b("Dictation: tinyasr: nativeDecode failed err=" + iArr[0] + " errno=" + iArr[1] + " read=" + iArr[2] + " len=" + file.length());
                }
            } else {
                fArr = lhb.b(new oq4(file.getAbsolutePath(), file, (byte) 27), 0L, 0L, new long[1], null);
                if (fArr == null) {
                    zf4.b("Dictation: tinyasr: decodeAudio returned null (not ogg, exists=" + file.exists() + " canRead=" + file.canRead() + " len=" + file.length() + ")");
                }
            }
        } catch (Throwable th) {
            zf4.e("Dictation: tinyasr: decode failed", th);
            fArr = null;
        }
        if (fArr != null) {
            bm.f3(new xo3(zArr, !zArr[0] ? s(fArr, jp3Var) : jp3Var, rccVar, fArr));
            return;
        }
        zf4.b("Dictation: tinyasr: can't decode " + str);
        bm.f3(new wo3(zArr, rccVar, b2));
    }

    public static String[] Q() {
        if (!c) {
            d0();
        }
        return b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void R(hp3 hp3Var) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        File file = new File(t(), hp3Var.b());
        File file2 = new File(t(), "silero_vad.onnx");
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        try {
            long nativeLoad = nativeLoad(file.getAbsolutePath(), file2.getAbsolutePath(), null);
            if (nativeLoad == 0) {
                zf4.d("Dictation: tinyasr: " + hp3Var.a + " rejected (" + file.length() + " + " + file2.length() + " bytes)");
                file.delete();
                lq3.g(file);
                SharedPreferences.Editor edit = ij7.e1().edit();
                StringBuilder sb = new StringBuilder("tinyasr_checked_");
                sb.append(hp3Var.a);
                edit.remove(sb.toString()).apply();
                hp3Var.l = false;
                if (hp3Var.f == 0) {
                    bm.f3(new zo3(z, hp3Var, objArr4 == true ? 1 : 0));
                }
                p();
                return;
            }
            String[] nativeLangs = nativeLangs(nativeLoad);
            if (nativeLangs != null && nativeLangs.length > 0) {
                hp3Var.d = nativeLangs;
            }
            synchronized (hp3Var) {
                long j2 = hp3Var.f;
                hp3Var.f = nativeLoad;
                if (j2 != 0) {
                    if (hp3Var.j > 0) {
                        hp3Var.k.add(Long.valueOf(j2));
                    } else {
                        nativeFree(j2);
                    }
                }
                g0(hp3Var);
            }
            zf4.b("Dictation: tinyasr: " + hp3Var.a + " loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            bm.f3(new zo3(true, hp3Var, objArr3 == true ? 1 : 0));
        } catch (Throwable th) {
            zf4.e("Dictation: tinyasr: load failed", th);
            hp3Var.l = false;
            bm.f3(new zo3(objArr2 == true ? 1 : 0, hp3Var, objArr == true ? 1 : 0));
        }
    }

    public static void S(String str) {
        if (str == null) {
            return;
        }
        ij7.e1().edit().putBoolean("tinyasr_user_lang_".concat(str), true).apply();
    }

    public static void T(String str) {
        if (i.remove(str) != null) {
            p();
        }
    }

    public static boolean U(long[] jArr) {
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

    public static hp3 V(String str, jp3 jp3Var, boolean z, boolean z2) {
        ArrayList arrayList;
        if (z || A() || E(str)) {
            ArrayList arrayList2 = z ? null : (ArrayList) jp3Var.d;
            hp3 hp3Var = (hp3) jp3Var.b;
            if (hp3Var.c(str) && l(str, hp3Var, arrayList2)) {
                return hp3Var;
            }
            boolean z3 = z || z2 || (arrayList2 != null && arrayList2.contains(str)) || (!A() && E(str));
            for (hp3 hp3Var2 : X()) {
                if (hp3Var2.c(str) && B(hp3Var2) && ((z3 || J(hp3Var2)) && l(str, hp3Var2, arrayList2))) {
                    return hp3Var2;
                }
            }
            hp3 W = W(str);
            if (W != null && (((arrayList = (ArrayList) jp3Var.d) != null && arrayList.contains(str)) || (z2 && l(str, W, arrayList2)))) {
                return W;
            }
        }
        return null;
    }

    public static hp3 W(String str) {
        hp3 hp3Var = null;
        for (hp3 hp3Var2 : X()) {
            if (hp3Var2.c(str) && (hp3Var == null || c0(hp3Var2, str) > c0(hp3Var, str))) {
                hp3Var = hp3Var2;
            }
        }
        return hp3Var;
    }

    public static hp3[] X() {
        if (!c) {
            d0();
        }
        return a;
    }

    public static String Y(String[] strArr) {
        for (String str : strArr) {
            if (str.indexOf(45) >= 0) {
                return TextUtils.join("+", strArr);
            }
        }
        return TextUtils.join("-", strArr);
    }

    public static boolean Z(hp3 hp3Var) {
        return (hp3Var == null || hp3Var.f != 0 || B(hp3Var) || lq3.b()) ? false : true;
    }

    public static void a0() {
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
    }

    public static void b0(gp3 gp3Var, boolean[] zArr, String str, ArrayList arrayList, boolean z) {
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        bm.f3(new fh7((Object) zArr, (Object) gp3Var, (Object) str, (Object) iArr, z, (byte) 9));
    }

    public static int c0(hp3 hp3Var, String str) {
        String[] d2 = hp3Var.d(str);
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

    public static synchronized void d0() {
        hp3 hp3Var;
        int i2;
        String[] strArr;
        synchronized (DictationAsr.class) {
            c = true;
            hp3[] hp3VarArr = a;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            File[] listFiles = t().listFiles();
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
            ArrayList a2 = lq3.a();
            if (a2 != null) {
                int size = a2.size();
                int i5 = 0;
                while (i5 < size) {
                    int i6 = i5 + 1;
                    TLRPC.TL_transcriptionModel tL_transcriptionModel = (TLRPC.TL_transcriptionModel) a2.get(i5);
                    if (lq3.j(tL_transcriptionModel)) {
                        String[] strArr2 = (String[]) tL_transcriptionModel.languages.toArray(new String[0]);
                        int size2 = arrayList2.size();
                        String[] strArr3 = strArr2;
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList2.get(i7);
                            i7++;
                            String[] strArr4 = (String[]) obj;
                            if (n0(strArr4, strArr2)) {
                                strArr3 = strArr4;
                            }
                        }
                        k(arrayList, hp3VarArr, strArr3, strArr2, tL_transcriptionModel.document.size);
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
                    z |= n0(((hp3) obj2).c, strArr5);
                }
                if (!z) {
                    k(arrayList, hp3VarArr, strArr5, strArr5, new File(t(), Y(strArr5) + ".tzf").length());
                }
                i8 = i9;
            }
            loop6: while (true) {
                int size5 = arrayList.size();
                int i11 = i3;
                while (i11 < size5) {
                    Object obj3 = arrayList.get(i11);
                    i11++;
                    hp3Var = (hp3) obj3;
                    String[] strArr6 = hp3Var.b;
                    int length2 = strArr6.length;
                    int i12 = i3;
                    int i13 = i12;
                    while (i12 < length2) {
                        String str = strArr6[i12];
                        int c0 = c0(hp3Var, str);
                        int size6 = arrayList.size();
                        int i14 = i3;
                        int i15 = i14;
                        while (i15 < size6) {
                            Object obj4 = arrayList.get(i15);
                            i15++;
                            hp3 hp3Var2 = (hp3) obj4;
                            if (hp3Var2 != hp3Var) {
                                i14 = Math.max(i14, c0(hp3Var2, str));
                            }
                        }
                        if (i14 < c0 || i14 == 0) {
                            i2 = i3;
                            break;
                        } else {
                            i13 |= i14 > c0 ? 1 : i3;
                            i12++;
                        }
                    }
                    i2 = 1;
                    int size7 = arrayList.size();
                    int i16 = i3;
                    while (i16 < size7) {
                        Object obj5 = arrayList.get(i16);
                        i16++;
                        hp3 hp3Var3 = (hp3) obj5;
                        if (i13 == 0 && hp3Var3 != hp3Var) {
                            int length3 = hp3Var3.b.length;
                            String[] strArr7 = hp3Var.b;
                            if (length3 > strArr7.length) {
                                int length4 = strArr7.length;
                                boolean z2 = true;
                                for (int i17 = i3; i17 < length4; i17++) {
                                    String str2 = strArr7[i17];
                                    z2 &= c0(hp3Var3, str2) >= c0(hp3Var, str2);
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
                arrayList.remove(hp3Var);
                i3 = 0;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size8 = arrayList.size();
            int i18 = 0;
            while (i18 < size8) {
                Object obj6 = arrayList.get(i18);
                i18++;
                Collections.addAll(linkedHashSet, ((hp3) obj6).b);
            }
            a = (hp3[]) arrayList.toArray(new hp3[0]);
            b = (String[]) linkedHashSet.toArray(new String[0]);
        }
    }

    public static void e0(hp3 hp3Var) {
        synchronized (hp3Var) {
            int i2 = hp3Var.j - 1;
            hp3Var.j = i2;
            if (i2 > 0) {
                return;
            }
            ArrayList arrayList = hp3Var.k;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                nativeFree(((Long) obj).longValue());
            }
            hp3Var.k.clear();
        }
    }

    public static void f0(Runnable runnable) {
        h.remove(runnable);
    }

    public static void g0(hp3 hp3Var) {
        long j2 = hp3Var.g;
        if (j2 != 0) {
            if (hp3Var.j > 0) {
                hp3Var.k.add(Long.valueOf(j2));
            } else {
                nativeFree(j2);
            }
            hp3Var.g = 0L;
        }
        hp3Var.h = false;
    }

    public static long h(hp3 hp3Var) {
        long j2;
        synchronized (hp3Var) {
            if (hp3Var.f != 0) {
                hp3Var.j++;
            }
            j2 = hp3Var.f;
        }
        return j2;
    }

    public static jp3 h0(String str, ArrayList arrayList, ArrayList arrayList2) {
        hp3 W = W(str);
        byte b2 = 0;
        if (W != null) {
            int i2 = -1;
            for (hp3 hp3Var : X()) {
                if (hp3Var.c(str)) {
                    int c0 = (B(hp3Var) ? 1 : 0) + (c0(hp3Var, str) * 1000);
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        String str2 = (String) obj;
                        if (!str.equals(str2) && hp3Var.c(str2)) {
                            c0 += 10;
                        }
                    }
                    if (c0 > i2) {
                        W = hp3Var;
                        i2 = c0;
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
            if (!str3.equals(str) && W.c(str3)) {
                sb.append(',');
                sb.append(str3);
            }
        }
        return new jp3(W, sb.toString(), arrayList2, b2);
    }

    public static long i(hp3 hp3Var) {
        boolean z;
        long j2;
        if (!L() || !new File(t(), "tinypar.tpar").exists()) {
            return h(hp3Var);
        }
        synchronized (hp3Var.i) {
            synchronized (hp3Var) {
                try {
                    z = (hp3Var.g != 0 || hp3Var.h || hp3Var.f == 0) ? false : true;
                } finally {
                }
            }
            if (z) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    j2 = nativeLoad(new File(t(), hp3Var.b()).getAbsolutePath(), new File(t(), "silero_vad.onnx").getAbsolutePath(), new File(t(), "tinypar.tpar").getAbsolutePath());
                } catch (Throwable th) {
                    zf4.e("Dictation: tinyasr: load with tinypar failed", th);
                    j2 = 0;
                }
                synchronized (hp3Var) {
                    try {
                        if (j2 == 0) {
                            hp3Var.h = true;
                            zf4.d("Dictation: tinyasr: " + hp3Var.a + " with tinypar rejected: no paragraphs");
                        } else if (hp3Var.g == 0 && hp3Var.f != 0 && L()) {
                            hp3Var.g = j2;
                            zf4.b("Dictation: tinyasr: " + hp3Var.a + " with tinypar loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                        } else {
                            nativeFree(j2);
                        }
                    } finally {
                    }
                }
            }
            synchronized (hp3Var) {
                long j3 = hp3Var.g;
                if (j3 == 0) {
                    return h(hp3Var);
                }
                hp3Var.j++;
                return j3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static jp3 i0(ArrayList arrayList) {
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
        if (!A()) {
            ArrayList arrayList3 = new ArrayList();
            for (String str : Q()) {
                if (E(str)) {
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
                return h0(str2, arrayList3, arrayList2);
            }
        }
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            String str4 = (String) obj3;
            if (W(str4) != null) {
                return h0(str4, arrayList2, arrayList2);
            }
        }
        hp3[] X = X();
        hp3 hp3Var = null;
        if (X.length == 0) {
            lq3.k();
            return null;
        }
        int length = X.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                break;
            }
            hp3 hp3Var2 = X[i5];
            if (B(hp3Var2) && J(hp3Var2)) {
                hp3Var = hp3Var2;
                break;
            }
            i5++;
        }
        for (hp3 hp3Var3 : X) {
            if (hp3Var == null && B(hp3Var3)) {
                hp3Var = hp3Var3;
            }
        }
        if (hp3Var == null) {
            hp3Var = X[0];
        }
        return new jp3((Object) hp3Var, (Object) TextUtils.join(",", hp3Var.b), (Object) arrayList2, (byte) (objArr == true ? 1 : 0));
    }

    public static void j(Runnable runnable) {
        h.add(runnable);
    }

    public static jp3 j0(String[] strArr, float[] fArr, jp3 jp3Var) {
        byte b2 = 0;
        jp3 k0 = k0(strArr, fArr, jp3Var, false);
        return (k0 == null || A() || ((String) k0.c).indexOf(44) < 0) ? k0 : new jp3((hp3) k0.b, k0.s(), (ArrayList) k0.d, b2);
    }

    public static void k(ArrayList arrayList, hp3[] hp3VarArr, String[] strArr, String[] strArr2, long j2) {
        String Y = Y(strArr);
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
            if (((hp3) obj).a.equals(Y)) {
                return;
            }
        }
        for (hp3 hp3Var : hp3VarArr) {
            if (hp3Var.a.equals(Y)) {
                if (j2 > 0) {
                    hp3Var.e = j2;
                }
                hp3Var.c = strArr2;
                arrayList.add(hp3Var);
                return;
            }
        }
        arrayList.add(new hp3(Y, strArr3, strArr2, j2));
    }

    public static jp3 k0(String[] strArr, float[] fArr, jp3 jp3Var, boolean z) {
        if (strArr == null || fArr == null || strArr.length != fArr.length) {
            return null;
        }
        hp3[] X = X();
        if (X.length == 0) {
            return null;
        }
        hp3[] hp3VarArr = new hp3[fArr.length];
        float[] fArr2 = new float[X.length];
        byte b2 = 0;
        for (int i2 = 0; i2 < fArr.length; i2++) {
            if (fArr[i2] >= 0.1f) {
                hp3 V = V(strArr[i2], jp3Var, z, false);
                hp3VarArr[i2] = V;
                if (V != null) {
                    for (int i3 = 0; i3 < X.length; i3++) {
                        if (X[i3] == hp3VarArr[i2]) {
                            fArr2[i3] = fArr2[i3] + fArr[i2];
                        }
                    }
                }
            }
        }
        int i4 = 0;
        for (int i5 = 1; i5 < X.length; i5++) {
            if (fArr2[i5] > fArr2[i4]) {
                i4 = i5;
            }
        }
        if (fArr2[i4] == 0.0f) {
            return null;
        }
        hp3 hp3Var = X[i4];
        StringBuilder sb = new StringBuilder();
        int length = fArr.length;
        Integer[] numArr = new Integer[length];
        for (int i6 = 0; i6 < length; i6++) {
            numArr[i6] = Integer.valueOf(i6);
        }
        Arrays.sort(numArr, new yo3(fArr, b2));
        for (int i7 = 0; i7 < length; i7++) {
            int intValue = numArr[i7].intValue();
            if (fArr[intValue] >= 0.1f && hp3VarArr[intValue] == hp3Var) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(strArr[intValue]);
            }
        }
        String s = jp3Var.s();
        if (hp3Var.c(s)) {
            if (!("," + ((Object) sb) + ",").contains("," + s + ",")) {
                sb.append(',');
                sb.append(s);
            }
        }
        return new jp3(hp3Var, sb.toString(), (ArrayList) jp3Var.d, b2);
    }

    public static boolean l(String str, hp3 hp3Var, ArrayList arrayList) {
        if (arrayList == null || "en".equals(str) || arrayList.contains(str)) {
            return true;
        }
        if (!A() && E(str)) {
            return true;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str2 = (String) obj;
            if (!"en".equals(str2) && hp3Var.c(str2)) {
                return false;
            }
        }
        return true;
    }

    public static jp3 l0(String str, jp3 jp3Var) {
        byte b2 = 0;
        hp3 V = V(str, jp3Var, false, false);
        if (V == null) {
            return null;
        }
        return new jp3(V, str, (ArrayList) jp3Var.d, b2);
    }

    public static boolean m() {
        for (hp3 hp3Var : X()) {
            if (B(hp3Var)) {
                return true;
            }
        }
        return false;
    }

    public static jp3 m0(String str, jp3 jp3Var, boolean z) {
        hp3 V = V(str, jp3Var, z, true);
        if (V == null) {
            return null;
        }
        return new jp3((Object) V, (Object) str, jp3Var.d, (byte) 0);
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

    public static boolean n0(String[] strArr, String[] strArr2) {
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
        int indexOf = str.indexOf(45);
        if (indexOf >= 0) {
            str = str.substring(0, indexOf);
        }
        return str.toLowerCase(Locale.ROOT);
    }

    public static void o0(String str) {
        ij7.e1().edit().putBoolean("asr_auto", false).putString("asr_langs", str).apply();
    }

    public static void p() {
        bm.f3(new cp3((byte) 0));
    }

    public static void p0(boolean z) {
        ij7.e1().edit().putBoolean("asr_auto", z).apply();
    }

    public static String q(String str, String str2, boolean z) {
        return str.isEmpty() ? str2 : str2.isEmpty() ? str : z ? str.concat(str2) : go4.x(str, " ", str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void q0(String str, boolean z) {
        int i2;
        StringBuilder sb = new StringBuilder();
        String[] Q = Q();
        int length = Q.length;
        while (i2 < length) {
            String str2 = Q[i2];
            if (str2.equals(str)) {
                i2 = z ? 0 : i2 + 1;
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(str2);
            } else {
                if (!E(str2)) {
                }
                if (sb.length() > 0) {
                }
                sb.append(str2);
            }
        }
        SharedPreferences.Editor putString = ij7.e1().edit().putString("asr_langs", sb.toString());
        if (sb.length() == 0) {
            putString.putBoolean("asr_auto", true);
        }
        putString.apply();
    }

    public static void r() {
        for (hp3 hp3Var : X()) {
            synchronized (hp3Var) {
                if (hp3Var.f != 0) {
                    if (hp3Var.j > 0) {
                        hp3Var.k.add(Long.valueOf(hp3Var.f));
                    } else {
                        nativeFree(hp3Var.f);
                    }
                    hp3Var.f = 0L;
                }
                g0(hp3Var);
                hp3Var.l = false;
            }
            synchronized (hp3Var.p) {
                hp3Var.p.clear();
            }
        }
        File[] listFiles = t().listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                file.delete();
            }
        }
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        File file2 = new File(context.getApplicationContext().getFilesDir(), "tinylid.bin");
        file2.delete();
        lq3.g(file2);
        ij7.e1().edit().remove("tinylid_etag").remove("tinylid_checked").remove("tinylid_lang").apply();
        DictationLid.e = false;
        DictationLid.a.execute(new cp3((byte) 1));
        SharedPreferences.Editor edit = ij7.e1().edit();
        for (String str : ij7.e1().getAll().keySet()) {
            if (str.startsWith("tinyasr_etag_") || str.startsWith("tinyasr_checked_") || str.startsWith("tinyasr_manual_") || str.startsWith("tinyasr_user_lang_")) {
                edit.remove(str);
            }
        }
        edit.apply();
        SharedPreferences.Editor edit2 = ij7.e1().edit();
        for (String str2 : ij7.e1().getAll().keySet()) {
            if (str2.startsWith("speech_doc_")) {
                edit2.remove(str2);
            }
        }
        edit2.apply();
        d0();
        zf4.b("Dictation: tinyasr: models, VAD, tinypar and tinylid deleted");
        p();
    }

    public static void r0(String str, String str2) {
        ij7.e1().edit().putString("asr_variant_" + str, str2).apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static jp3 s(float[] fArr, jp3 jp3Var) {
        float[] fArr2;
        hq3 l;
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
        jp3 jp3Var2 = null;
        if (DictationLid.c != 0) {
            try {
                fArr2 = (float[]) DictationLid.a.submit(new da3(bArr, iArr)).get();
            } catch (Exception unused2) {
            }
            l = DictationLid.l(0.6f, fArr2);
            if (l != null) {
                boolean z = l.c;
                String str = l.a;
                if (z) {
                    jp3Var2 = m0(str, jp3Var, true);
                } else if (!"other".equals(str) || l.b < 0.6f) {
                    jp3Var2 = k0(DictationLid.d, fArr2, jp3Var, true);
                }
            }
            if (jp3Var2 == null || (l != null && !"nospeech".equals(l.a))) {
                jp3Var = jp3Var2;
            }
            StringBuilder sb = new StringBuilder("Dictation: tinylid: file, ");
            sb.append(iArr[0]);
            sb.append(" ms speech in ");
            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            sb.append(" ms: ");
            sb.append(l);
            sb.append(" → ");
            sb.append(jp3Var == null ? jp3Var : "unknown language");
            zf4.b(sb.toString());
            return jp3Var;
        }
        fArr2 = null;
        l = DictationLid.l(0.6f, fArr2);
        if (l != null) {
        }
        if (jp3Var2 == null) {
        }
        jp3Var = jp3Var2;
        StringBuilder sb2 = new StringBuilder("Dictation: tinylid: file, ");
        sb2.append(iArr[0]);
        sb2.append(" ms speech in ");
        sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
        sb2.append(" ms: ");
        sb2.append(l);
        sb2.append(" → ");
        sb2.append(jp3Var == null ? jp3Var : "unknown language");
        zf4.b(sb2.toString());
        return jp3Var;
    }

    public static String s0() {
        if (A()) {
            return null;
        }
        String str = null;
        for (String str2 : Q()) {
            if (E(str2)) {
                if (str != null) {
                    return null;
                }
                str = str2;
            }
        }
        return str;
    }

    public static File t() {
        return new File(a.b.getFilesDir(), "tinyasr");
    }

    public static void t0(float[] fArr, jp3 jp3Var, gp3 gp3Var, boolean[] zArr, boolean z) {
        long nativeFileNew;
        String nativeFileNext;
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
        hp3 hp3Var = (hp3) jp3Var.b;
        long i2 = z ? i(hp3Var) : h(hp3Var);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (i2 == 0) {
            nativeFileNew = 0;
        } else {
            nativeFileNew = nativeFileNew(i2, fArr, hp3Var.a((String) jp3Var.c), D() ? 4 : 2);
        }
        if (nativeFileNew == 0) {
            if (i2 != 0) {
                e0(hp3Var);
            }
            zf4.b("Dictation: tinyasr: can't transcribe");
            bm.f3(new uj3(zArr, gp3Var, (byte) 13));
            return;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        while (!zArr[0] && (nativeFileNext = nativeFileNext(nativeFileNew)) != null) {
            try {
                try {
                    n(sb, new JSONArray(nativeFileNext), arrayList, 0);
                } catch (Exception e2) {
                    zf4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e2.getClass().getSimpleName());
                }
                b0(gp3Var, zArr, sb.toString(), arrayList, false);
            } catch (Throwable th) {
                nativeFileFree(nativeFileNew);
                e0(hp3Var);
                throw th;
            }
        }
        zf4.b("Dictation: tinyasr: file " + jp3Var + " in " + nativeFileLang(nativeFileNew) + ", " + sb.length() + " chars in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        nativeFileFree(nativeFileNew);
        e0(hp3Var);
        b0(gp3Var, zArr, sb.toString(), arrayList, true);
    }

    public static void u(hp3 hp3Var, String str) {
        if (hp3Var != null) {
            if (B(hp3Var)) {
                if (str != null) {
                    S(str);
                    p();
                    return;
                }
                return;
            }
            ij7.e1().edit().putBoolean("tinyasr_manual_" + hp3Var.a, true).apply();
            if (str != null) {
                synchronized (hp3Var.p) {
                    hp3Var.p.add(str);
                }
                if (hp3Var.m) {
                    p();
                    return;
                }
            }
            v(hp3Var, false);
            Context context = a.b;
            if (context == null) {
                ExecutorService executorService = DictationLid.a;
            } else {
                DictationLid.a(context, true, true);
            }
        }
    }

    public static hp3 u0(String str) {
        for (hp3 hp3Var : X()) {
            if (hp3Var.c(str) && B(hp3Var)) {
                ArrayList a2 = lq3.a();
                if (lq3.i(lq3.f(a2, hp3Var.c), new File(t(), hp3Var.b())) || lq3.i(lq3.f(a2, "silero-vad"), new File(t(), "silero_vad.onnx")) || (L() && lq3.i(lq3.f(a2, "tinypar"), new File(t(), "tinypar.tpar")))) {
                    return hp3Var;
                }
            }
        }
        return null;
    }

    public static void v(hp3 hp3Var, boolean z) {
        long j2;
        if (hp3Var.m) {
            return;
        }
        byte b2 = 1;
        hp3Var.m = true;
        hp3Var.n = 0.0f;
        if (!new File(t(), "silero_vad.onnx").exists()) {
            TLRPC.TL_transcriptionModel f2 = lq3.f(lq3.a(), "silero-vad");
            if ((f2 != null ? f2.document.size : 0L) > 0) {
                TLRPC.TL_transcriptionModel f3 = lq3.f(lq3.a(), "silero-vad");
                j2 = f3 != null ? f3.document.size : 0L;
            } else {
                j2 = 2300000;
            }
            i.putIfAbsent("silero_vad.onnx", new long[]{0, j2});
            p();
        }
        if (!new File(t(), hp3Var.b()).exists()) {
            i.putIfAbsent(hp3Var.b(), new long[]{0, hp3Var.e});
            p();
        }
        p();
        x(z);
        f.execute(new zo3(z, hp3Var, b2));
    }

    public static float v0(String str) {
        float f2 = 0.0f;
        if (str == null) {
            return 0.0f;
        }
        for (hp3 hp3Var : X()) {
            if (hp3Var.c(str) && C(hp3Var)) {
                synchronized (hp3Var.p) {
                    if (hp3Var.p.contains(str)) {
                        f2 = Math.max(f2, hp3Var.n);
                    }
                }
            }
        }
        return f2;
    }

    public static int w(String str, TLRPC.TL_transcriptionModel tL_transcriptionModel, hp3 hp3Var, boolean z) {
        File file = new File(t(), str);
        if (tL_transcriptionModel == null && !file.exists()) {
            zf4.b("Dictation: tinyasr: " + str + " isn't on the server");
        }
        try {
            return lq3.c(tL_transcriptionModel, file, z, new ww2((Object) str, (Object) hp3Var, (Object) new long[]{0}, (byte) 7));
        } finally {
            T(str);
        }
    }

    public static String w0(ArrayList arrayList) {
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

    public static void x(boolean z) {
        if (L()) {
            g.execute(new ep3((byte) 0, z));
        }
    }

    public static String x0(hp3 hp3Var, String str) {
        String[] d2 = hp3Var.d(str);
        if (d2.length == 0) {
            return str;
        }
        String string = ij7.e1().getString("asr_variant_" + str, null);
        int length = d2.length;
        for (int i2 = 0; i2 < length; i2++) {
            String str2 = d2[i2];
            if (str2.equalsIgnoreCase(string)) {
                return str2;
            }
        }
        return d2[0];
    }

    public static boolean y(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            jSONArray = jSONArray2;
        }
        JSONObject optJSONObject = jSONArray != null ? jSONArray.optJSONObject(0) : null;
        return optJSONObject != null && optJSONObject.optBoolean("join");
    }

    public static int y0() {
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

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean z(int i2) {
        boolean z;
        if (wkc.q(i2)) {
            ij7 s1 = ij7.s1(i2);
            String str = s1.n4.o0.f;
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

    public static void z0(hp3 hp3Var, boolean z, ip3 ip3Var) {
        if (hp3Var.f != 0) {
            ip3Var.a(true);
            return;
        }
        byte b2 = 0;
        if (!B(hp3Var) && !z && !lq3.b()) {
            ip3Var.a(false);
            return;
        }
        hp3Var.o.add(ip3Var);
        if (!B(hp3Var)) {
            v(hp3Var, false);
        } else {
            if (hp3Var.l) {
                return;
            }
            hp3Var.l = true;
            e.execute(new dp3(hp3Var, b2));
        }
    }
}
