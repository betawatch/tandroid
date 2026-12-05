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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class DictationAsr {
    public static boolean c;
    public static int j;
    public static volatile mo3[] a = new mo3[0];
    public static volatile String[] b = new String[0];
    public static final String[][] d = {new String[]{"uz-Latn", "uz-Latin-Russian", "uz-Cyrl"}};
    public static final ExecutorService e = Executors.newSingleThreadExecutor();
    public static final ExecutorService f = Executors.newSingleThreadExecutor();
    public static final ExecutorService g = Executors.newSingleThreadExecutor();
    public static final ArrayList h = new ArrayList();
    public static final ConcurrentHashMap i = new ConcurrentHashMap();

    public static boolean A() {
        return kh7.e1().getBoolean("asr_auto", true);
    }

    public static boolean B(mo3 mo3Var) {
        return mo3Var != null && new File(t(), mo3Var.b()).exists() && new File(t(), "silero_vad.onnx").exists();
    }

    public static boolean C(mo3 mo3Var) {
        return mo3Var != null && mo3Var.m;
    }

    public static boolean D() {
        return tla.o() == 2;
    }

    public static boolean E(String str) {
        String string = kh7.e1().getString("asr_langs", null);
        if (string != null) {
            return wx6.o(",", string, ",").contains("," + str + ",");
        }
        if (str != null) {
            mo3[] W = W();
            int length = W.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                mo3 mo3Var = W[i2];
                if (!mo3Var.c(str) || !B(mo3Var)) {
                    i2++;
                } else if (kh7.e1().getBoolean("tinyasr_user_lang_".concat(str), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean F(mo3 mo3Var) {
        return (mo3Var == null || mo3Var.f == 0) ? false : true;
    }

    public static boolean G(int i2) {
        if (nic.h(i2).p()) {
            return kh7.e1().getBoolean("asr_local_premium", false);
        }
        return true;
    }

    public static boolean H(int i2) {
        return z(i2) && rp3.h();
    }

    public static boolean I(mo3 mo3Var) {
        if (mo3Var != null) {
            if (kh7.e1().getBoolean("tinyasr_manual_" + mo3Var.a, false)) {
                return true;
            }
        }
        return false;
    }

    public static boolean J(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                byte[] bArr = new byte[4];
                int read = fileInputStream.read(bArr);
                if (read == 4 && bArr[0] == 79 && bArr[1] == 103 && bArr[2] == 103 && bArr[3] == 83) {
                    fileInputStream.close();
                    return true;
                }
                ef4.b("Dictation: tinyasr: isOgg=false read=" + read + " magic=" + String.format(Locale.US, "%02x%02x%02x%02x", Integer.valueOf(bArr[0] & 255), Integer.valueOf(bArr[1] & 255), Integer.valueOf(bArr[2] & 255), Integer.valueOf(bArr[3] & 255)));
                fileInputStream.close();
                return false;
            } finally {
            }
        } catch (IOException e2) {
            ef4.b("Dictation: tinyasr: isOgg io error: " + e2);
            return false;
        }
    }

    public static boolean K() {
        return kh7.e1().getBoolean("asr_paragraphs", true);
    }

    public static boolean L() {
        boolean z = e21.a;
        return kh7.e1().getBoolean("asr_show_detected", false);
    }

    public static boolean M() {
        return z(nic.t0) && rp3.h();
    }

    public static boolean N() {
        if (M()) {
            return m() || rp3.b();
        }
        return false;
    }

    public static void O(String str, boolean[] zArr, eac eacVar, oo3 oo3Var) {
        float[] fArr;
        byte b2 = 0;
        try {
            File file = new File(str);
            if (J(str)) {
                int[] iArr = new int[3];
                fArr = nativeDecode(str, iArr);
                if (fArr == null) {
                    ef4.b("Dictation: tinyasr: nativeDecode failed err=" + iArr[0] + " errno=" + iArr[1] + " read=" + iArr[2] + " len=" + file.length());
                }
            } else {
                fArr = afb.b(new cq4((Object) file.getAbsolutePath(), (Object) file, (byte) 29), 0L, 0L, new long[1], null);
                if (fArr == null) {
                    ef4.b("Dictation: tinyasr: decodeAudio returned null (not ogg, exists=" + file.exists() + " canRead=" + file.canRead() + " len=" + file.length() + ")");
                }
            }
        } catch (Throwable th) {
            ef4.e("Dictation: tinyasr: decode failed", th);
            fArr = null;
        }
        if (fArr != null) {
            pl.e3(new co3(zArr, !zArr[0] ? s(fArr, oo3Var) : oo3Var, eacVar, fArr));
            return;
        }
        ef4.b("Dictation: tinyasr: can't decode " + str);
        pl.e3(new bo3(zArr, eacVar, b2));
    }

    public static String[] P() {
        if (!c) {
            c0();
        }
        return b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Q(mo3 mo3Var) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        File file = new File(t(), mo3Var.b());
        File file2 = new File(t(), "silero_vad.onnx");
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        try {
            long nativeLoad = nativeLoad(file.getAbsolutePath(), file2.getAbsolutePath(), null);
            if (nativeLoad == 0) {
                ef4.d("Dictation: tinyasr: " + mo3Var.a + " rejected (" + file.length() + " + " + file2.length() + " bytes)");
                file.delete();
                rp3.g(file);
                SharedPreferences.Editor edit = kh7.e1().edit();
                StringBuilder sb = new StringBuilder("tinyasr_checked_");
                sb.append(mo3Var.a);
                edit.remove(sb.toString()).apply();
                mo3Var.l = false;
                if (mo3Var.f == 0) {
                    pl.e3(new eo3(z, mo3Var, objArr4 == true ? 1 : 0));
                }
                p();
                return;
            }
            String[] nativeLangs = nativeLangs(nativeLoad);
            if (nativeLangs != null && nativeLangs.length > 0) {
                mo3Var.d = nativeLangs;
            }
            synchronized (mo3Var) {
                long j2 = mo3Var.f;
                mo3Var.f = nativeLoad;
                if (j2 != 0) {
                    if (mo3Var.j > 0) {
                        mo3Var.k.add(Long.valueOf(j2));
                    } else {
                        nativeFree(j2);
                    }
                }
                f0(mo3Var);
            }
            ef4.b("Dictation: tinyasr: " + mo3Var.a + " loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            pl.e3(new eo3(true, mo3Var, objArr3 == true ? 1 : 0));
        } catch (Throwable th) {
            ef4.e("Dictation: tinyasr: load failed", th);
            mo3Var.l = false;
            pl.e3(new eo3(objArr2 == true ? 1 : 0, mo3Var, objArr == true ? 1 : 0));
        }
    }

    public static void R(String str) {
        if (str == null) {
            return;
        }
        kh7.e1().edit().putBoolean("tinyasr_user_lang_".concat(str), true).apply();
    }

    public static void S(String str) {
        if (i.remove(str) != null) {
            p();
        }
    }

    public static boolean T(long[] jArr) {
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

    public static mo3 U(String str, oo3 oo3Var, boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2 = z ? null : (ArrayList) oo3Var.d;
        mo3 mo3Var = (mo3) oo3Var.b;
        if (mo3Var.c(str) && l(str, mo3Var, arrayList2)) {
            return mo3Var;
        }
        boolean z3 = z || z2 || (arrayList2 != null && arrayList2.contains(str)) || (!A() && E(str));
        for (mo3 mo3Var2 : W()) {
            if (mo3Var2.c(str) && B(mo3Var2) && ((z3 || I(mo3Var2)) && l(str, mo3Var2, arrayList2))) {
                return mo3Var2;
            }
        }
        mo3 V = V(str);
        if (V == null || (((arrayList = (ArrayList) oo3Var.d) == null || !arrayList.contains(str)) && !(z2 && l(str, V, arrayList2)))) {
            return null;
        }
        return V;
    }

    public static mo3 V(String str) {
        mo3 mo3Var = null;
        for (mo3 mo3Var2 : W()) {
            if (mo3Var2.c(str) && (mo3Var == null || b0(mo3Var2, str) > b0(mo3Var, str))) {
                mo3Var = mo3Var2;
            }
        }
        return mo3Var;
    }

    public static mo3[] W() {
        if (!c) {
            c0();
        }
        return a;
    }

    public static String X(String[] strArr) {
        for (String str : strArr) {
            if (str.indexOf(45) >= 0) {
                return TextUtils.join("+", strArr);
            }
        }
        return TextUtils.join("-", strArr);
    }

    public static boolean Y(mo3 mo3Var) {
        return (mo3Var == null || mo3Var.f != 0 || B(mo3Var) || rp3.b()) ? false : true;
    }

    public static void Z() {
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
    }

    public static void a0(lo3 lo3Var, boolean[] zArr, String str, ArrayList arrayList, boolean z) {
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        pl.e3(new kf7((Object) zArr, (Object) lo3Var, (Object) str, (Object) iArr, z, (byte) 9));
    }

    public static int b0(mo3 mo3Var, String str) {
        String[] d2 = mo3Var.d(str);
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

    public static synchronized void c0() {
        mo3 mo3Var;
        int i2;
        String[] strArr;
        synchronized (DictationAsr.class) {
            c = true;
            mo3[] mo3VarArr = a;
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
            ArrayList a2 = rp3.a();
            if (a2 != null) {
                int size = a2.size();
                int i5 = 0;
                while (i5 < size) {
                    int i6 = i5 + 1;
                    TLRPC.TL_transcriptionModel tL_transcriptionModel = (TLRPC.TL_transcriptionModel) a2.get(i5);
                    if (rp3.j(tL_transcriptionModel)) {
                        String[] strArr2 = (String[]) tL_transcriptionModel.languages.toArray(new String[0]);
                        int size2 = arrayList2.size();
                        String[] strArr3 = strArr2;
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList2.get(i7);
                            i7++;
                            String[] strArr4 = (String[]) obj;
                            if (l0(strArr4, strArr2)) {
                                strArr3 = strArr4;
                            }
                        }
                        k(arrayList, mo3VarArr, strArr3, strArr2, tL_transcriptionModel.document.size);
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
                    z |= l0(((mo3) obj2).c, strArr5);
                }
                if (!z) {
                    k(arrayList, mo3VarArr, strArr5, strArr5, new File(t(), X(strArr5) + ".tzf").length());
                }
                i8 = i9;
            }
            loop6: while (true) {
                int size5 = arrayList.size();
                int i11 = i3;
                while (i11 < size5) {
                    Object obj3 = arrayList.get(i11);
                    i11++;
                    mo3Var = (mo3) obj3;
                    String[] strArr6 = mo3Var.b;
                    int length2 = strArr6.length;
                    int i12 = i3;
                    int i13 = i12;
                    while (i12 < length2) {
                        String str = strArr6[i12];
                        int b0 = b0(mo3Var, str);
                        int size6 = arrayList.size();
                        int i14 = i3;
                        int i15 = i14;
                        while (i15 < size6) {
                            Object obj4 = arrayList.get(i15);
                            i15++;
                            mo3 mo3Var2 = (mo3) obj4;
                            if (mo3Var2 != mo3Var) {
                                i14 = Math.max(i14, b0(mo3Var2, str));
                            }
                        }
                        if (i14 < b0 || i14 == 0) {
                            i2 = i3;
                            break;
                        } else {
                            i13 |= i14 > b0 ? 1 : i3;
                            i12++;
                        }
                    }
                    i2 = 1;
                    int size7 = arrayList.size();
                    int i16 = i3;
                    while (i16 < size7) {
                        Object obj5 = arrayList.get(i16);
                        i16++;
                        mo3 mo3Var3 = (mo3) obj5;
                        if (i13 == 0 && mo3Var3 != mo3Var) {
                            int length3 = mo3Var3.b.length;
                            String[] strArr7 = mo3Var.b;
                            if (length3 > strArr7.length) {
                                int length4 = strArr7.length;
                                boolean z2 = true;
                                for (int i17 = i3; i17 < length4; i17++) {
                                    String str2 = strArr7[i17];
                                    z2 &= b0(mo3Var3, str2) >= b0(mo3Var, str2);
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
                arrayList.remove(mo3Var);
                i3 = 0;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size8 = arrayList.size();
            int i18 = 0;
            while (i18 < size8) {
                Object obj6 = arrayList.get(i18);
                i18++;
                Collections.addAll(linkedHashSet, ((mo3) obj6).b);
            }
            a = (mo3[]) arrayList.toArray(new mo3[0]);
            b = (String[]) linkedHashSet.toArray(new String[0]);
        }
    }

    public static void d0(mo3 mo3Var) {
        synchronized (mo3Var) {
            int i2 = mo3Var.j - 1;
            mo3Var.j = i2;
            if (i2 > 0) {
                return;
            }
            ArrayList arrayList = mo3Var.k;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                nativeFree(((Long) obj).longValue());
            }
            mo3Var.k.clear();
        }
    }

    public static void e0(Runnable runnable) {
        h.remove(runnable);
    }

    public static void f0(mo3 mo3Var) {
        long j2 = mo3Var.g;
        if (j2 != 0) {
            if (mo3Var.j > 0) {
                mo3Var.k.add(Long.valueOf(j2));
            } else {
                nativeFree(j2);
            }
            mo3Var.g = 0L;
        }
        mo3Var.h = false;
    }

    public static oo3 g0(String str, ArrayList arrayList, ArrayList arrayList2) {
        mo3 V = V(str);
        byte b2 = 0;
        if (V != null) {
            int i2 = -1;
            for (mo3 mo3Var : W()) {
                if (mo3Var.c(str)) {
                    int b0 = (B(mo3Var) ? 1 : 0) + (b0(mo3Var, str) * 1000);
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        String str2 = (String) obj;
                        if (!str.equals(str2) && mo3Var.c(str2)) {
                            b0 += 10;
                        }
                    }
                    if (b0 > i2) {
                        V = mo3Var;
                        i2 = b0;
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
            if (!str3.equals(str) && V.c(str3)) {
                sb.append(',');
                sb.append(str3);
            }
        }
        return new oo3(V, sb.toString(), arrayList2, b2);
    }

    public static long h(mo3 mo3Var) {
        long j2;
        synchronized (mo3Var) {
            if (mo3Var.f != 0) {
                mo3Var.j++;
            }
            j2 = mo3Var.f;
        }
        return j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static oo3 h0(ArrayList arrayList) {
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
            for (String str : P()) {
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
                return g0(str2, arrayList3, arrayList2);
            }
        }
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            String str4 = (String) obj3;
            if (V(str4) != null) {
                return g0(str4, arrayList2, arrayList2);
            }
        }
        mo3[] W = W();
        mo3 mo3Var = null;
        if (W.length == 0) {
            rp3.k();
            return null;
        }
        int length = W.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                break;
            }
            mo3 mo3Var2 = W[i5];
            if (B(mo3Var2) && I(mo3Var2)) {
                mo3Var = mo3Var2;
                break;
            }
            i5++;
        }
        for (mo3 mo3Var3 : W) {
            if (mo3Var == null && B(mo3Var3)) {
                mo3Var = mo3Var3;
            }
        }
        if (mo3Var == null) {
            mo3Var = W[0];
        }
        return new oo3((Object) mo3Var, (Object) TextUtils.join(",", mo3Var.b), (Object) arrayList2, (byte) (objArr == true ? 1 : 0));
    }

    public static long i(mo3 mo3Var) {
        boolean z;
        long j2;
        if (!K() || !new File(t(), "tinypar.tpar").exists()) {
            return h(mo3Var);
        }
        synchronized (mo3Var.i) {
            synchronized (mo3Var) {
                try {
                    z = (mo3Var.g != 0 || mo3Var.h || mo3Var.f == 0) ? false : true;
                } finally {
                }
            }
            if (z) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    j2 = nativeLoad(new File(t(), mo3Var.b()).getAbsolutePath(), new File(t(), "silero_vad.onnx").getAbsolutePath(), new File(t(), "tinypar.tpar").getAbsolutePath());
                } catch (Throwable th) {
                    ef4.e("Dictation: tinyasr: load with tinypar failed", th);
                    j2 = 0;
                }
                synchronized (mo3Var) {
                    try {
                        if (j2 == 0) {
                            mo3Var.h = true;
                            ef4.d("Dictation: tinyasr: " + mo3Var.a + " with tinypar rejected: no paragraphs");
                        } else if (mo3Var.g == 0 && mo3Var.f != 0 && K()) {
                            mo3Var.g = j2;
                            ef4.b("Dictation: tinyasr: " + mo3Var.a + " with tinypar loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                        } else {
                            nativeFree(j2);
                        }
                    } finally {
                    }
                }
            }
            synchronized (mo3Var) {
                long j3 = mo3Var.g;
                if (j3 == 0) {
                    return h(mo3Var);
                }
                mo3Var.j++;
                return j3;
            }
        }
    }

    public static oo3 i0(String[] strArr, float[] fArr, oo3 oo3Var, boolean z) {
        if (strArr == null || fArr == null || strArr.length != fArr.length) {
            return null;
        }
        mo3[] W = W();
        if (W.length == 0) {
            return null;
        }
        mo3[] mo3VarArr = new mo3[fArr.length];
        float[] fArr2 = new float[W.length];
        byte b2 = 0;
        for (int i2 = 0; i2 < fArr.length; i2++) {
            if (fArr[i2] >= 0.1f) {
                mo3 U = U(strArr[i2], oo3Var, z, false);
                mo3VarArr[i2] = U;
                if (U != null) {
                    for (int i3 = 0; i3 < W.length; i3++) {
                        if (W[i3] == mo3VarArr[i2]) {
                            fArr2[i3] = fArr2[i3] + fArr[i2];
                        }
                    }
                }
            }
        }
        int i4 = 0;
        for (int i5 = 1; i5 < W.length; i5++) {
            if (fArr2[i5] > fArr2[i4]) {
                i4 = i5;
            }
        }
        if (fArr2[i4] == 0.0f) {
            return null;
        }
        mo3 mo3Var = W[i4];
        StringBuilder sb = new StringBuilder();
        int length = fArr.length;
        Integer[] numArr = new Integer[length];
        for (int i6 = 0; i6 < length; i6++) {
            numArr[i6] = Integer.valueOf(i6);
        }
        Arrays.sort(numArr, new do3(fArr, b2));
        for (int i7 = 0; i7 < length; i7++) {
            int intValue = numArr[i7].intValue();
            if (fArr[intValue] >= 0.1f && mo3VarArr[intValue] == mo3Var) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(strArr[intValue]);
            }
        }
        String t = oo3Var.t();
        if (mo3Var.c(t)) {
            if (!("," + ((Object) sb) + ",").contains("," + t + ",")) {
                sb.append(',');
                sb.append(t);
            }
        }
        return new oo3(mo3Var, sb.toString(), (ArrayList) oo3Var.d, b2);
    }

    public static void j(Runnable runnable) {
        h.add(runnable);
    }

    public static oo3 j0(String str, oo3 oo3Var) {
        byte b2 = 0;
        mo3 U = U(str, oo3Var, false, false);
        if (U == null) {
            return null;
        }
        return new oo3(U, str, (ArrayList) oo3Var.d, b2);
    }

    public static void k(ArrayList arrayList, mo3[] mo3VarArr, String[] strArr, String[] strArr2, long j2) {
        String X = X(strArr);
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
            if (((mo3) obj).a.equals(X)) {
                return;
            }
        }
        for (mo3 mo3Var : mo3VarArr) {
            if (mo3Var.a.equals(X)) {
                if (j2 > 0) {
                    mo3Var.e = j2;
                }
                mo3Var.c = strArr2;
                arrayList.add(mo3Var);
                return;
            }
        }
        arrayList.add(new mo3(X, strArr3, strArr2, j2));
    }

    public static oo3 k0(String str, oo3 oo3Var, boolean z) {
        mo3 U = U(str, oo3Var, z, true);
        if (U == null) {
            return null;
        }
        return new oo3((Object) U, (Object) str, oo3Var.d, (byte) 0);
    }

    public static boolean l(String str, mo3 mo3Var, ArrayList arrayList) {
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
            if (!"en".equals(str2) && mo3Var.c(str2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean l0(String[] strArr, String[] strArr2) {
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

    public static boolean m() {
        for (mo3 mo3Var : W()) {
            if (B(mo3Var)) {
                return true;
            }
        }
        return false;
    }

    public static void m0(String str) {
        kh7.e1().edit().putBoolean("asr_auto", false).putString("asr_langs", str).apply();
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

    public static void n0(boolean z) {
        kh7.e1().edit().putBoolean("asr_auto", z).apply();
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

    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void o0(String str, boolean z) {
        int i2;
        StringBuilder sb = new StringBuilder();
        String[] P = P();
        int length = P.length;
        while (i2 < length) {
            String str2 = P[i2];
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
        SharedPreferences.Editor putString = kh7.e1().edit().putString("asr_langs", sb.toString());
        if (sb.length() == 0) {
            putString.putBoolean("asr_auto", true);
        }
        putString.apply();
    }

    public static void p() {
        pl.e3(new ho3((byte) 0));
    }

    public static void p0(String str, String str2) {
        kh7.e1().edit().putString("asr_variant_" + str, str2).apply();
    }

    public static String q(String str, String str2, boolean z) {
        return str.isEmpty() ? str2 : str2.isEmpty() ? str : z ? str.concat(str2) : wx6.o(str, " ", str2);
    }

    public static String q0() {
        if (A()) {
            return null;
        }
        String str = null;
        for (String str2 : P()) {
            if (E(str2)) {
                if (str != null) {
                    return null;
                }
                str = str2;
            }
        }
        return str;
    }

    public static void r() {
        for (mo3 mo3Var : W()) {
            synchronized (mo3Var) {
                if (mo3Var.f != 0) {
                    if (mo3Var.j > 0) {
                        mo3Var.k.add(Long.valueOf(mo3Var.f));
                    } else {
                        nativeFree(mo3Var.f);
                    }
                    mo3Var.f = 0L;
                }
                f0(mo3Var);
                mo3Var.l = false;
            }
            synchronized (mo3Var.p) {
                mo3Var.p.clear();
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
        rp3.g(file2);
        kh7.e1().edit().remove("tinylid_etag").remove("tinylid_checked").remove("tinylid_lang").apply();
        DictationLid.e = false;
        DictationLid.a.execute(new ho3((byte) 2));
        SharedPreferences.Editor edit = kh7.e1().edit();
        for (String str : kh7.e1().getAll().keySet()) {
            if (str.startsWith("tinyasr_etag_") || str.startsWith("tinyasr_checked_") || str.startsWith("tinyasr_manual_") || str.startsWith("tinyasr_user_lang_")) {
                edit.remove(str);
            }
        }
        edit.apply();
        SharedPreferences.Editor edit2 = kh7.e1().edit();
        for (String str2 : kh7.e1().getAll().keySet()) {
            if (str2.startsWith("speech_doc_")) {
                edit2.remove(str2);
            }
        }
        edit2.apply();
        c0();
        ef4.b("Dictation: tinyasr: models, VAD, tinypar and tinylid deleted");
        p();
    }

    public static void r0(float[] fArr, oo3 oo3Var, lo3 lo3Var, boolean[] zArr, boolean z) {
        long nativeFileNew;
        String nativeFileNext;
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
        mo3 mo3Var = (mo3) oo3Var.b;
        long i2 = z ? i(mo3Var) : h(mo3Var);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (i2 == 0) {
            nativeFileNew = 0;
        } else {
            nativeFileNew = nativeFileNew(i2, fArr, mo3Var.a((String) oo3Var.c), D() ? 4 : 2);
        }
        if (nativeFileNew == 0) {
            if (i2 != 0) {
                d0(mo3Var);
            }
            ef4.b("Dictation: tinyasr: can't transcribe");
            pl.e3(new ui3(zArr, lo3Var, (byte) 14));
            return;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        while (!zArr[0] && (nativeFileNext = nativeFileNext(nativeFileNew)) != null) {
            try {
                try {
                    n(sb, new JSONArray(nativeFileNext), arrayList, 0);
                } catch (Exception e2) {
                    ef4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e2.getClass().getSimpleName());
                }
                a0(lo3Var, zArr, sb.toString(), arrayList, false);
            } catch (Throwable th) {
                nativeFileFree(nativeFileNew);
                d0(mo3Var);
                throw th;
            }
        }
        ef4.b("Dictation: tinyasr: file " + oo3Var + " in " + nativeFileLang(nativeFileNew) + ", " + sb.length() + " chars in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        nativeFileFree(nativeFileNew);
        d0(mo3Var);
        a0(lo3Var, zArr, sb.toString(), arrayList, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static oo3 s(float[] fArr, oo3 oo3Var) {
        float[] fArr2;
        np3 l;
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
        oo3 oo3Var2 = null;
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
                    oo3Var2 = k0(str, oo3Var, true);
                } else if (!"other".equals(str) || l.b < 0.6f) {
                    oo3Var2 = i0(DictationLid.d, fArr2, oo3Var, true);
                }
            }
            if (oo3Var2 == null || (l != null && !"nospeech".equals(l.a))) {
                oo3Var = oo3Var2;
            }
            StringBuilder sb = new StringBuilder("Dictation: tinylid: file, ");
            sb.append(iArr[0]);
            sb.append(" ms speech in ");
            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            sb.append(" ms: ");
            sb.append(l);
            sb.append(" → ");
            sb.append(oo3Var == null ? oo3Var : "unknown language");
            ef4.b(sb.toString());
            return oo3Var;
        }
        fArr2 = null;
        l = DictationLid.l(0.6f, fArr2);
        if (l != null) {
        }
        if (oo3Var2 == null) {
        }
        oo3Var = oo3Var2;
        StringBuilder sb2 = new StringBuilder("Dictation: tinylid: file, ");
        sb2.append(iArr[0]);
        sb2.append(" ms speech in ");
        sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
        sb2.append(" ms: ");
        sb2.append(l);
        sb2.append(" → ");
        sb2.append(oo3Var == null ? oo3Var : "unknown language");
        ef4.b(sb2.toString());
        return oo3Var;
    }

    public static mo3 s0(String str) {
        for (mo3 mo3Var : W()) {
            if (mo3Var.c(str) && B(mo3Var)) {
                ArrayList a2 = rp3.a();
                if (rp3.i(rp3.f(a2, mo3Var.c), new File(t(), mo3Var.b())) || rp3.i(rp3.f(a2, "silero-vad"), new File(t(), "silero_vad.onnx")) || (K() && rp3.i(rp3.f(a2, "tinypar"), new File(t(), "tinypar.tpar")))) {
                    return mo3Var;
                }
            }
        }
        return null;
    }

    public static File t() {
        return new File(a.b.getFilesDir(), "tinyasr");
    }

    public static float t0(String str) {
        float f2 = 0.0f;
        if (str == null) {
            return 0.0f;
        }
        for (mo3 mo3Var : W()) {
            if (mo3Var.c(str) && C(mo3Var)) {
                synchronized (mo3Var.p) {
                    if (mo3Var.p.contains(str)) {
                        f2 = Math.max(f2, mo3Var.n);
                    }
                }
            }
        }
        return f2;
    }

    public static void u(mo3 mo3Var, String str) {
        if (mo3Var != null) {
            if (B(mo3Var)) {
                if (str != null) {
                    R(str);
                    p();
                    return;
                }
                return;
            }
            kh7.e1().edit().putBoolean("tinyasr_manual_" + mo3Var.a, true).apply();
            if (str != null) {
                synchronized (mo3Var.p) {
                    mo3Var.p.add(str);
                }
                if (mo3Var.m) {
                    p();
                    return;
                }
            }
            v(mo3Var, false);
            Context context = a.b;
            if (context == null) {
                ExecutorService executorService = DictationLid.a;
            } else {
                DictationLid.a(context, true, true);
            }
        }
    }

    public static String u0(ArrayList arrayList) {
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

    public static void v(mo3 mo3Var, boolean z) {
        long j2;
        if (mo3Var.m) {
            return;
        }
        byte b2 = 1;
        mo3Var.m = true;
        mo3Var.n = 0.0f;
        if (!new File(t(), "silero_vad.onnx").exists()) {
            TLRPC.TL_transcriptionModel f2 = rp3.f(rp3.a(), "silero-vad");
            if ((f2 != null ? f2.document.size : 0L) > 0) {
                TLRPC.TL_transcriptionModel f3 = rp3.f(rp3.a(), "silero-vad");
                j2 = f3 != null ? f3.document.size : 0L;
            } else {
                j2 = 2300000;
            }
            i.putIfAbsent("silero_vad.onnx", new long[]{0, j2});
            p();
        }
        if (!new File(t(), mo3Var.b()).exists()) {
            i.putIfAbsent(mo3Var.b(), new long[]{0, mo3Var.e});
            p();
        }
        p();
        x(z);
        f.execute(new eo3(z, mo3Var, b2));
    }

    public static String v0(mo3 mo3Var, String str) {
        String[] d2 = mo3Var.d(str);
        if (d2.length == 0) {
            return str;
        }
        String string = kh7.e1().getString("asr_variant_" + str, null);
        int length = d2.length;
        for (int i2 = 0; i2 < length; i2++) {
            String str2 = d2[i2];
            if (str2.equalsIgnoreCase(string)) {
                return str2;
            }
        }
        return d2[0];
    }

    public static int w(String str, TLRPC.TL_transcriptionModel tL_transcriptionModel, mo3 mo3Var, boolean z) {
        File file = new File(t(), str);
        if (tL_transcriptionModel == null && !file.exists()) {
            ef4.b("Dictation: tinyasr: " + str + " isn't on the server");
        }
        try {
            return rp3.c(tL_transcriptionModel, file, z, new bw2((Object) str, (Object) mo3Var, (Object) new long[]{0}, (byte) 7));
        } finally {
            S(str);
        }
    }

    public static int w0() {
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

    public static void x(boolean z) {
        if (K()) {
            g.execute(new jo3((byte) 0, z));
        }
    }

    public static void x0(mo3 mo3Var, boolean z, no3 no3Var) {
        if (mo3Var.f != 0) {
            no3Var.a(true);
            return;
        }
        byte b2 = 0;
        if (!B(mo3Var) && !z && !rp3.b()) {
            no3Var.a(false);
            return;
        }
        mo3Var.o.add(no3Var);
        if (!B(mo3Var)) {
            v(mo3Var, false);
        } else {
            if (mo3Var.l) {
                return;
            }
            mo3Var.l = true;
            e.execute(new io3(mo3Var, b2));
        }
    }

    public static boolean y(JSONArray jSONArray, JSONArray jSONArray2) {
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
    public static boolean z(int i2) {
        boolean z;
        if (nic.q(i2)) {
            kh7 s1 = kh7.s1(i2);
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
}
