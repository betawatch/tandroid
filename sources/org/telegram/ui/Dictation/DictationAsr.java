package org.telegram.ui.Dictation;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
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
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class DictationAsr {
    public static boolean c;
    public static int k;
    public static volatile ym3[] a = new ym3[0];
    public static volatile String[] b = new String[0];
    public static final String[][] d = {new String[]{"uz-Latn", "uz-Latin-Russian", "uz-Cyrl"}};
    public static final ExecutorService e = Executors.newSingleThreadExecutor();
    public static final ExecutorService f = Executors.newSingleThreadExecutor();
    public static final ExecutorService g = Executors.newSingleThreadExecutor();
    public static final ArrayList h = new ArrayList();
    public static final ConcurrentHashMap i = new ConcurrentHashMap();
    public static final Pattern j = Pattern.compile("(?is)```.*?```|`[^`]+`|\\b(?:https?://|www\\.|t\\.me/)\\S+|\\S+@\\S+\\.\\S+");

    public static void A() {
        byte b2 = 0;
        for (ym3 ym3Var : k0()) {
            synchronized (ym3Var) {
                if (ym3Var.f != 0) {
                    if (ym3Var.j > 0) {
                        ym3Var.k.add(Long.valueOf(ym3Var.f));
                    } else {
                        nativeFree(ym3Var.f);
                    }
                    ym3Var.f = 0L;
                }
                u0(ym3Var);
                ym3Var.l = false;
            }
            synchronized (ym3Var.p) {
                ym3Var.p.clear();
            }
        }
        File[] listFiles = D().listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                file.delete();
            }
        }
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        File file2 = new File(context.getApplicationContext().getFilesDir(), "tinylid.bin");
        file2.delete();
        eo3.h(file2);
        rd7.g1().edit().remove("tinylid_etag").remove("tinylid_checked").remove("tinylid_lang").apply();
        DictationLid.e = false;
        DictationLid.a.execute(new yn3(b2));
        SharedPreferences.Editor edit = rd7.g1().edit();
        for (String str : rd7.g1().getAll().keySet()) {
            if (str.startsWith("tinyasr_etag_") || str.startsWith("tinyasr_checked_") || str.startsWith("tinyasr_manual_") || str.startsWith("tinyasr_user_lang_")) {
                edit.remove(str);
            }
        }
        edit.apply();
        SharedPreferences.Editor edit2 = rd7.g1().edit();
        for (String str2 : rd7.g1().getAll().keySet()) {
            if (str2.startsWith("speech_doc_")) {
                edit2.remove(str2);
            }
        }
        edit2.apply();
        r0();
        xc4.b("Dictation: tinyasr: models, VAD, tinypar and tinylid deleted");
        v();
    }

    public static boolean A0(String[] strArr, String[] strArr2) {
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

    /* JADX WARN: Removed duplicated region for block: B:27:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static qg2 B(float[] fArr, qg2 qg2Var, String[] strArr) {
        byte b2;
        float[] fArr2;
        ao3 n;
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
        ArrayList arrayList = (ArrayList) qg2Var.d;
        String c0 = c0(DictationLid.d, new qg2(qg2Var.b, qg2Var.c, (Object) ((arrayList == null || arrayList.isEmpty()) ? un3.h(a.b) : (ArrayList) qg2Var.d), (byte) 11));
        qg2 qg2Var2 = null;
        if (DictationLid.c != 0) {
            try {
                fArr2 = (float[]) DictationLid.a.submit(new qe3(bArr, iArr, c0, b2)).get();
            } catch (Exception unused2) {
            }
            n = DictationLid.n(0.6f, fArr2);
            if (n != null) {
                boolean z = n.c;
                String str = n.a;
                if (z) {
                    strArr[0] = str;
                    qg2Var2 = z0(str, qg2Var, true);
                } else if (!"other".equals(str) || n.b < 0.6f) {
                    qg2Var2 = x0(DictationLid.d, fArr2, qg2Var, true, 0.1f);
                }
            }
            if (qg2Var2 == null || (n != null && !"nospeech".equals(n.a))) {
                qg2Var = qg2Var2;
            }
            StringBuilder sb = new StringBuilder("Dictation: tinylid: file, ");
            sb.append(iArr[0]);
            sb.append(" ms speech in ");
            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            sb.append(" ms");
            sb.append((iArr[0] < 5000 || fArr2 == null || TextUtils.isEmpty(c0)) ? "" : b50.i(" among ", c0));
            sb.append(": ");
            sb.append(n);
            sb.append(" → ");
            sb.append(qg2Var == null ? qg2Var : "unknown language");
            xc4.b(sb.toString());
            return qg2Var;
        }
        fArr2 = null;
        n = DictationLid.n(0.6f, fArr2);
        if (n != null) {
        }
        if (qg2Var2 == null) {
        }
        qg2Var = qg2Var2;
        StringBuilder sb2 = new StringBuilder("Dictation: tinylid: file, ");
        sb2.append(iArr[0]);
        sb2.append(" ms speech in ");
        sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
        sb2.append(" ms");
        sb2.append((iArr[0] < 5000 || fArr2 == null || TextUtils.isEmpty(c0)) ? "" : b50.i(" among ", c0));
        sb2.append(": ");
        sb2.append(n);
        sb2.append(" → ");
        sb2.append(qg2Var == null ? qg2Var : "unknown language");
        xc4.b(sb2.toString());
        return qg2Var;
    }

    public static void B0(String str) {
        rd7.g1().edit().putBoolean("asr_auto", false).putString("asr_langs", str).apply();
    }

    public static qg2 C(float[] fArr, String[] strArr, boolean[] zArr) {
        boolean z;
        String[] strArr2;
        qg2 B;
        String str;
        if (strArr != null) {
            strArr[0] = null;
        }
        zArr[0] = false;
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        ym3[] k0 = k0();
        int length = k0.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                z = false;
                break;
            }
            ym3 ym3Var = k0[i2];
            if (M(ym3Var) && U(ym3Var)) {
                z = true;
                break;
            }
            i2++;
        }
        DictationLid.a(context, z, true);
        qg2 w0 = w0(null);
        if (w0 == null || fArr == null || fArr.length == 0 || (B = B(fArr, w0, (strArr2 = new String[1]))) == w0) {
            return null;
        }
        if (strArr2[0] != null && strArr != null) {
            if (B != null) {
                str = (String) B.c;
            } else {
                str = "-" + strArr2[0];
            }
            strArr[0] = str;
        }
        zArr[0] = (strArr2[0] == null || B == null) ? false : true;
        return B;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void C0(String str, boolean z) {
        int i2;
        StringBuilder sb = new StringBuilder();
        String[] b0 = b0();
        int length = b0.length;
        while (i2 < length) {
            String str2 = b0[i2];
            if (str2.equals(str)) {
                i2 = z ? 0 : i2 + 1;
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(str2);
            } else {
                if (!P(str2)) {
                }
                if (sb.length() > 0) {
                }
                sb.append(str2);
            }
        }
        SharedPreferences.Editor putString = rd7.g1().edit().putString("asr_langs", sb.toString());
        if (sb.length() == 0) {
            putString.putBoolean("asr_auto", true);
        }
        putString.apply();
    }

    public static File D() {
        return new File(a.b.getFilesDir(), "tinyasr");
    }

    public static void D0(String str, String str2) {
        rd7.g1().edit().putString("asr_variant_" + str, str2).apply();
    }

    public static void E(ym3 ym3Var, String str) {
        if (ym3Var != null) {
            if (M(ym3Var)) {
                if (str != null) {
                    e0(str);
                    v();
                    return;
                }
                return;
            }
            rd7.g1().edit().putBoolean("tinyasr_manual_" + ym3Var.a, true).apply();
            if (str != null) {
                synchronized (ym3Var.p) {
                    ym3Var.p.add(str);
                }
                if (ym3Var.m) {
                    v();
                    return;
                }
            }
            F(ym3Var, false);
            Context context = a.b;
            if (context == null) {
                ExecutorService executorService = DictationLid.a;
            } else {
                DictationLid.a(context, true, true);
            }
        }
    }

    public static String E0() {
        if (L()) {
            return null;
        }
        String str = null;
        for (String str2 : b0()) {
            if (P(str2)) {
                if (str != null) {
                    return null;
                }
                str = str2;
            }
        }
        return str;
    }

    public static void F(ym3 ym3Var, boolean z) {
        long j2;
        if (ym3Var.m) {
            return;
        }
        byte b2 = 1;
        ym3Var.m = true;
        ym3Var.n = 0.0f;
        if (!new File(D(), "silero_vad.onnx").exists()) {
            c2d f2 = eo3.f(eo3.a(), "silero-vad");
            if ((f2 != null ? f2.document.size : 0L) > 0) {
                c2d f3 = eo3.f(eo3.a(), "silero-vad");
                j2 = f3 != null ? f3.document.size : 0L;
            } else {
                j2 = 2300000;
            }
            i.putIfAbsent("silero_vad.onnx", new long[]{0, j2});
            v();
        }
        if (!new File(D(), ym3Var.a()).exists()) {
            i.putIfAbsent(ym3Var.a(), new long[]{0, ym3Var.e});
            v();
        }
        v();
        H(z);
        f.execute(new om3(z, ym3Var, b2));
    }

    public static String F0(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String trim = j.matcher(str).replaceAll(" ").trim();
        if (trim.isEmpty()) {
            return null;
        }
        return trim;
    }

    public static int G(String str, c2d c2dVar, ym3 ym3Var, boolean z) {
        File file = new File(D(), str);
        if (c2dVar == null && !file.exists()) {
            xc4.b("Dictation: tinyasr: " + str + " isn't on the server");
        }
        try {
            return eo3.c(c2dVar, file, z, new st2((Object) str, (Object) ym3Var, (Object) new long[]{0}, (byte) 7));
        } finally {
            f0(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void G0(ArrayList arrayList, vm3 vm3Var, qg2 qg2Var, wm3 wm3Var, xm3 xm3Var, boolean[] zArr, boolean z) {
        long j2;
        long nativeFileNew;
        int i2;
        StringBuilder sb;
        ArrayList arrayList2;
        long j3;
        int i3;
        xm3 xm3Var2;
        boolean[] zArr2;
        Throwable th;
        ArrayList arrayList3 = arrayList;
        xm3 xm3Var3 = xm3Var;
        boolean[] zArr3 = zArr;
        if (z) {
            p72.e(true);
        }
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
        ym3 ym3Var = (ym3) qg2Var.b;
        long o = z ? o(ym3Var) : n(ym3Var);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (o == 0) {
            j2 = 0;
            nativeFileNew = 0;
        } else {
            String str = (String) qg2Var.c;
            ym3Var.getClass();
            j2 = 0;
            nativeFileNew = nativeFileNew(o, K0(ym3Var, str), O() ? 4 : 2);
        }
        if (nativeFileNew != j2 && wm3Var != null && !wm3Var.a()) {
            nativeFileSetContext(nativeFileNew, wm3Var.a, wm3Var.b, wm3Var.c, 0.0f);
        }
        long j4 = nativeFileNew;
        int i4 = 0;
        if (nativeFileNew == j2) {
            if (z) {
                p72.e(false);
            }
            if (vm3Var != null) {
                vm3Var.close();
            }
            if (o != 0) {
                s0(ym3Var);
            }
            xc4.b("Dictation: tinyasr: can't transcribe");
            pm.h3(new fe3(zArr3, xm3Var3, (byte) 16));
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList4 = new ArrayList();
        boolean[] zArr4 = {true};
        if (arrayList3 != null) {
            int i5 = 0;
            while (true) {
                try {
                    if (!zArr3[i4]) {
                        i2 = i4;
                        if (i5 >= arrayList3.size()) {
                            break;
                        }
                        float[] fArr = (float[]) arrayList3.set(i5, null);
                        if (fArr != null && fArr.length != 0) {
                            int i6 = i2;
                            while (!zArr3[i2] && i6 < fArr.length) {
                                int i7 = i5;
                                nativeFilePush(j4, fArr, i6, Math.min(48000, fArr.length - i6));
                                long j5 = j4;
                                StringBuilder sb3 = sb2;
                                ArrayList arrayList5 = arrayList4;
                                j3 = j5;
                                try {
                                    I(j3, elapsedRealtime, zArr4, sb3, arrayList5, xm3Var3, zArr3);
                                    i6 += 48000;
                                    xm3Var3 = xm3Var;
                                    zArr3 = zArr;
                                    i5 = i7;
                                    sb2 = sb3;
                                    arrayList4 = arrayList5;
                                    j4 = j3;
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (z) {
                                    }
                                    if (vm3Var != null) {
                                    }
                                    nativeFileFree(j3);
                                    s0(ym3Var);
                                    throw th;
                                }
                            }
                        }
                        i5++;
                        arrayList3 = arrayList;
                        i4 = i2;
                        xm3Var3 = xm3Var;
                        zArr3 = zArr;
                        sb2 = sb2;
                        arrayList4 = arrayList4;
                        j4 = j4;
                    } else {
                        i2 = i4;
                        break;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    j3 = j4;
                    if (z) {
                        p72.e(false);
                    }
                    if (vm3Var != null) {
                        vm3Var.close();
                    }
                    nativeFileFree(j3);
                    s0(ym3Var);
                    throw th;
                }
            }
            long j6 = j4;
            sb = sb2;
            arrayList2 = arrayList4;
            j3 = j6;
            arrayList.clear();
        } else {
            i2 = 0;
            sb = sb2;
            arrayList2 = arrayList4;
            j3 = j4;
        }
        if (vm3Var != null && !zArr[i2]) {
            float[] fArr2 = new float[48000];
            while (!zArr[i2]) {
                i3 = i2;
                try {
                    int c2 = vm3Var.c(i3, 48000, fArr2);
                    if (c2 <= 0) {
                        break;
                    }
                    nativeFilePush(j3, fArr2, i3, c2);
                    I(j3, elapsedRealtime, zArr4, sb, arrayList2, xm3Var, zArr);
                    i2 = 0;
                } catch (Throwable th4) {
                    xc4.e("Dictation: tinyasr: stream read failed", th4);
                }
            }
        }
        i3 = 0;
        if (zArr[i3]) {
            xm3Var2 = xm3Var;
            zArr2 = zArr;
        } else {
            nativeFileFinish(j3);
            xm3Var2 = xm3Var;
            zArr2 = zArr;
            I(j3, elapsedRealtime, zArr4, sb, arrayList2, xm3Var2, zArr2);
        }
        xc4.b("Dictation: tinyasr: file " + qg2Var + " in " + nativeFileLang(j3) + ", " + sb.length() + " chars in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        if (z) {
            p72.e(false);
        }
        if (vm3Var != null) {
            vm3Var.close();
        }
        nativeFileFree(j3);
        s0(ym3Var);
        o0(xm3Var2, zArr2, sb.toString(), arrayList2, true);
    }

    public static void H(boolean z) {
        if (W()) {
            g.execute(new km3((byte) 0, z));
        }
    }

    public static ym3 H0(String str) {
        for (ym3 ym3Var : k0()) {
            if (ym3Var.b(str) && M(ym3Var)) {
                ArrayList a2 = eo3.a();
                if (eo3.j(eo3.f(a2, ym3Var.c), new File(D(), ym3Var.a())) || eo3.j(eo3.f(a2, "silero-vad"), new File(D(), "silero_vad.onnx")) || (W() && eo3.j(eo3.f(a2, "tinypar"), new File(D(), "tinypar.tpar")))) {
                    return ym3Var;
                }
            }
        }
        return null;
    }

    public static void I(long j2, long j3, boolean[] zArr, StringBuilder sb, ArrayList arrayList, xm3 xm3Var, boolean[] zArr2) {
        String nativeFileNext;
        while (!zArr2[0] && (nativeFileNext = nativeFileNext(j2)) != null) {
            if (zArr[0]) {
                zArr[0] = false;
                xc4.b("Dictation: tinyasr: file, first words in " + (SystemClock.elapsedRealtime() - j3) + " ms");
            }
            try {
                t(sb, new JSONArray(nativeFileNext), arrayList, 0);
            } catch (Exception e2) {
                xc4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e2.getClass().getSimpleName());
            }
            o0(xm3Var, zArr2, sb.toString(), arrayList, false);
        }
    }

    public static float I0(String str) {
        float f2 = 0.0f;
        if (str == null) {
            return 0.0f;
        }
        for (ym3 ym3Var : k0()) {
            if (ym3Var.b(str) && N(ym3Var)) {
                synchronized (ym3Var.p) {
                    if (ym3Var.p.contains(str)) {
                        f2 = Math.max(f2, ym3Var.n);
                    }
                }
            }
        }
        return f2;
    }

    public static boolean J(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            jSONArray = jSONArray2;
        }
        JSONObject optJSONObject = jSONArray != null ? jSONArray.optJSONObject(0) : null;
        return optJSONObject != null && optJSONObject.optBoolean("join");
    }

    public static String J0(ArrayList arrayList) {
        if (arrayList.size() < 2) {
            return null;
        }
        int i2 = 0;
        String u = u((String) arrayList.get(0));
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            String str = (String) obj;
            if (str.equalsIgnoreCase(u)) {
                return str;
            }
        }
        if (Build.VERSION.SDK_INT < 24) {
            return null;
        }
        String script = ULocale.addLikelySubtags(b3.a(u)).getScript();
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

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean K(int i2) {
        boolean z;
        if (yhf.q(i2)) {
            rd7 w1 = rd7.w1(i2);
            String str = (String) w1.r4.t0.g;
            if (str != null) {
                int hashCode = str.hashCode();
                if (hashCode != -1609594047) {
                    if (hashCode != -318452137) {
                        if (hashCode == 270940796) {
                            str.equals("disabled");
                        }
                    } else if (str.equals("premium")) {
                        z = w1.getUserConfig().p();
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

    public static String K0(ym3 ym3Var, String str) {
        String u = u(str);
        if (u != null && !u.equals(str)) {
            for (String str2 : ym3Var.c(u)) {
                if (str2.equalsIgnoreCase(str)) {
                    return str2;
                }
            }
            str = u;
        }
        String[] c2 = ym3Var.c(str);
        if (c2.length == 0) {
            return str;
        }
        String str3 = null;
        String string = rd7.g1().getString("asr_variant_" + str, null);
        int length = c2.length;
        for (int i2 = 0; i2 < length; i2++) {
            String str4 = c2[i2];
            if (str4.equalsIgnoreCase(string)) {
                return str4;
            }
        }
        if (c2.length >= 2) {
            int length2 = c2.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    Configuration configuration = Resources.getSystem().getConfiguration();
                    int size = Build.VERSION.SDK_INT >= 24 ? configuration.getLocales().size() : 1;
                    int i4 = 0;
                    loop3: while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        Locale locale = Build.VERSION.SDK_INT >= 24 ? configuration.getLocales().get(i4) : configuration.locale;
                        if (locale != null && str.equals(locale.getLanguage()) && !TextUtils.isEmpty(locale.getCountry())) {
                            for (String str5 : c2) {
                                StringBuilder l = b50.l(str, "-");
                                l.append(locale.getCountry());
                                if (str5.equalsIgnoreCase(l.toString())) {
                                    str3 = str5;
                                    break loop3;
                                }
                            }
                        }
                        i4++;
                    }
                } else {
                    if (c2[i3].equalsIgnoreCase(str)) {
                        break;
                    }
                    i3++;
                }
            }
        }
        return str3 != null ? str3 : c2[0];
    }

    public static boolean L() {
        return rd7.g1().getBoolean("asr_auto", true);
    }

    public static int L0() {
        int i2 = k;
        if (i2 != 0) {
            return i2;
        }
        try {
            int nativeVersion = nativeVersion();
            k = nativeVersion;
            return nativeVersion;
        } catch (Throwable unused) {
            k = 1;
            return 1;
        }
    }

    public static boolean M(ym3 ym3Var) {
        return ym3Var != null && new File(D(), ym3Var.a()).exists() && new File(D(), "silero_vad.onnx").exists();
    }

    public static void M0(ym3 ym3Var, boolean z, zm3 zm3Var) {
        byte b2 = 1;
        if (ym3Var.f != 0) {
            zm3Var.a(true);
            return;
        }
        if (!M(ym3Var) && !z && !eo3.b()) {
            zm3Var.a(false);
            return;
        }
        ym3Var.o.add(zm3Var);
        if (!M(ym3Var)) {
            F(ym3Var, false);
        } else {
            if (ym3Var.l) {
                return;
            }
            ym3Var.l = true;
            e.execute(new tm3(ym3Var, b2));
        }
    }

    public static boolean N(ym3 ym3Var) {
        return ym3Var != null && ym3Var.m;
    }

    public static boolean O() {
        return yda.o() == 2;
    }

    public static boolean P(String str) {
        String string = rd7.g1().getString("asr_langs", null);
        if (string != null) {
            return tm6.p(",", string, ",").contains("," + str + ",");
        }
        if (str != null) {
            ym3[] k0 = k0();
            int length = k0.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                ym3 ym3Var = k0[i2];
                if (!ym3Var.b(str) || !M(ym3Var)) {
                    i2++;
                } else if (rd7.g1().getBoolean("tinyasr_user_lang_".concat(str), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean Q() {
        if (L()) {
            return true;
        }
        int i2 = 0;
        for (String str : b0()) {
            if (P(str) && (i2 = i2 + 1) > 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean R(ym3 ym3Var) {
        return (ym3Var == null || ym3Var.f == 0) ? false : true;
    }

    public static boolean S(int i2) {
        if (yhf.h(i2).p()) {
            return rd7.g1().getBoolean("asr_local_premium", false);
        }
        return true;
    }

    public static boolean T(int i2) {
        return K(i2) && eo3.i();
    }

    public static boolean U(ym3 ym3Var) {
        if (ym3Var != null) {
            if (rd7.g1().getBoolean("tinyasr_manual_" + ym3Var.a, false)) {
                return true;
            }
        }
        return false;
    }

    public static boolean V(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                byte[] bArr = new byte[4];
                int read = fileInputStream.read(bArr);
                if (read == 4 && bArr[0] == 79 && bArr[1] == 103 && bArr[2] == 103 && bArr[3] == 83) {
                    fileInputStream.close();
                    return true;
                }
                xc4.b("Dictation: tinyasr: isOgg=false read=" + read + " magic=" + String.format(Locale.US, "%02x%02x%02x%02x", Integer.valueOf(bArr[0] & 255), Integer.valueOf(bArr[1] & 255), Integer.valueOf(bArr[2] & 255), Integer.valueOf(bArr[3] & 255)));
                fileInputStream.close();
                return false;
            } finally {
            }
        } catch (IOException e2) {
            xc4.b("Dictation: tinyasr: isOgg io error: " + e2);
            return false;
        }
    }

    public static boolean W() {
        return rd7.g1().getBoolean("asr_paragraphs", true);
    }

    public static boolean X() {
        boolean z = i21.a;
        return rd7.g1().getBoolean("asr_show_detected", false);
    }

    public static boolean Y() {
        return K(yhf.w0) && eo3.i();
    }

    public static boolean Z() {
        if (Y()) {
            return s() || eo3.b();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a0(String str, boolean[] zArr, j9f j9fVar, qg2 qg2Var, wm3 wm3Var) {
        boolean z;
        byte b2;
        byte b3;
        y4b y4bVar;
        y4b y4bVar2;
        File file;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            file = new File(str);
            z = V(str);
            try {
            } catch (Throwable th) {
                th = th;
                xc4.e("Dictation: tinyasr: openAudioStream failed", th);
                b3 = z;
                y4bVar = null;
                if (y4bVar != null) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            z = true;
            b2 = 0;
        }
        if (z) {
            int[] iArr = new int[3];
            b3 = 1;
            b3 = 1;
            b2 = 0;
            long nativeDecodeOpen = nativeDecodeOpen(str, iArr);
            if (nativeDecodeOpen == 0) {
                xc4.b("Dictation: tinyasr: nativeDecodeOpen failed err=" + iArr[0] + " errno=" + iArr[1] + " len=" + file.length());
                y4bVar = null;
            } else {
                um3 um3Var = new um3();
                um3Var.a = nativeDecodeOpen;
                y4bVar = um3Var;
            }
        } else {
            b3 = 1;
            b3 = 1;
            b2 = 0;
            long[] jArr = j5b.S;
            y4bVar = new y4b(new lq8(file.getAbsolutePath(), file, (byte) 13), 0L, 0L, null, null);
            if (!(y4bVar.b != null)) {
                y4bVar.close();
                y4bVar = null;
            }
            if (y4bVar == null) {
                xc4.b("Dictation: tinyasr: openAudio returned null (not ogg, exists=" + file.exists() + " canRead=" + file.canRead() + " len=" + file.length() + ")");
            }
        }
        if (y4bVar != null) {
            xc4.b("Dictation: tinyasr: can't decode " + str);
            pm.h3(new mm3(zArr, j9fVar, b2));
            return;
        }
        int i2 = b2;
        ArrayList arrayList = new ArrayList();
        int[] iArr2 = {i2};
        try {
            boolean q0 = q0(y4bVar, arrayList, iArr2, 96000, zArr);
            if (zArr[i2]) {
                y4bVar.close();
                return;
            }
            if (iArr2[i2] == 0) {
                y4bVar.close();
                xc4.b("Dictation: tinyasr: empty audio " + str);
                pm.h3(new mm3(zArr, j9fVar, b3));
                return;
            }
            xc4.b("Dictation: tinyasr: first " + (iArr2[0] / 16) + " ms decoded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            String[] strArr = new String[1];
            qg2 B = B(x(iArr2[0], arrayList), qg2Var, strArr);
            if (!zArr[0] && !q0 && strArr[0] == null && iArr2[0] < 480000) {
                q0 = q0(y4bVar, arrayList, iArr2, 480000, zArr);
                if (!zArr[0]) {
                    B = B(x(iArr2[0], arrayList), qg2Var, strArr);
                }
            }
            if (!zArr[0] && !q0 && strArr[0] == null && iArr2[0] < 1440000) {
                q0 = q0(y4bVar, arrayList, iArr2, 1440000, zArr);
                if (!zArr[0]) {
                    B = B(x(iArr2[0], arrayList), qg2Var, strArr);
                }
            }
            String E0 = (B == null && strArr[0] == null) ? E0() : null;
            if (E0 != null) {
                B = z0(E0, qg2Var, true);
                xc4.b("Dictation: tinylid: file, unknown language: the only one picked → " + B);
            }
            qg2 qg2Var2 = B;
            if (zArr[0]) {
                y4bVar.close();
                return;
            }
            if (q0) {
                y4bVar.close();
                y4bVar2 = null;
            } else {
                y4bVar2 = y4bVar;
            }
            pm.h3(new nm3(zArr, y4bVar2, qg2Var2, j9fVar, arrayList, wm3Var));
        } catch (Throwable th3) {
            xc4.e("Dictation: tinyasr: prefix decode failed", th3);
            y4bVar.close();
            pm.h3(new mm3(zArr, j9fVar, (byte) 2));
        }
    }

    public static String[] b0() {
        if (!c) {
            r0();
        }
        return b;
    }

    public static String c0(String[] strArr, qg2 qg2Var) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (((ArrayList) qg2Var.d) != null && L()) {
            linkedHashSet.addAll((ArrayList) qg2Var.d);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && h0(str, qg2Var, false, false) != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void d0(ym3 ym3Var) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        File file = new File(D(), ym3Var.a());
        File file2 = new File(D(), "silero_vad.onnx");
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        try {
            long nativeLoad = nativeLoad(file.getAbsolutePath(), file2.getAbsolutePath(), null);
            if (nativeLoad == 0) {
                xc4.d("Dictation: tinyasr: " + ym3Var.a + " rejected (" + file.length() + " + " + file2.length() + " bytes)");
                file.delete();
                eo3.h(file);
                SharedPreferences.Editor edit = rd7.g1().edit();
                StringBuilder sb = new StringBuilder("tinyasr_checked_");
                sb.append(ym3Var.a);
                edit.remove(sb.toString()).apply();
                ym3Var.l = false;
                if (ym3Var.f == 0) {
                    pm.h3(new om3(z, ym3Var, objArr4 == true ? 1 : 0));
                }
                v();
                return;
            }
            String[] nativeLangs = nativeLangs(nativeLoad);
            if (nativeLangs != null && nativeLangs.length > 0) {
                ym3Var.d = nativeLangs;
            }
            synchronized (ym3Var) {
                long j2 = ym3Var.f;
                ym3Var.f = nativeLoad;
                if (j2 != 0) {
                    if (ym3Var.j > 0) {
                        ym3Var.k.add(Long.valueOf(j2));
                    } else {
                        nativeFree(j2);
                    }
                }
                u0(ym3Var);
            }
            xc4.b("Dictation: tinyasr: " + ym3Var.a + " loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            pm.h3(new om3(true, ym3Var, objArr3 == true ? 1 : 0));
        } catch (Throwable th) {
            xc4.e("Dictation: tinyasr: load failed", th);
            ym3Var.l = false;
            pm.h3(new om3(objArr2 == true ? 1 : 0, ym3Var, objArr == true ? 1 : 0));
        }
    }

    public static void e0(String str) {
        if (str == null) {
            return;
        }
        rd7.g1().edit().putBoolean("tinyasr_user_lang_".concat(str), true).apply();
    }

    public static void f0(String str) {
        if (i.remove(str) != null) {
            v();
        }
    }

    public static boolean g0(long[] jArr) {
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

    public static ym3 h0(String str, qg2 qg2Var, boolean z, boolean z2) {
        ArrayList arrayList;
        String u = u(str);
        if (z || L() || P(u)) {
            ArrayList arrayList2 = z ? null : (ArrayList) qg2Var.d;
            ym3 ym3Var = (ym3) qg2Var.b;
            if (!ym3Var.b(u) || !r(u, ym3Var, arrayList2)) {
                ym3Var = null;
            }
            if (!z && ym3Var != null && u.equals(u((String) qg2Var.c))) {
                return ym3Var;
            }
            boolean z3 = z || z2 || (arrayList2 != null && arrayList2.contains(u)) || (!L() && P(u));
            for (ym3 ym3Var2 : k0()) {
                if (ym3Var2.b(u) && M(ym3Var2) && ((z3 || U(ym3Var2)) && r(u, ym3Var2, arrayList2) && (ym3Var == null || !M(ym3Var) || p0(ym3Var2, u) > p0(ym3Var, u)))) {
                    ym3Var = ym3Var2;
                }
            }
            if (ym3Var != null) {
                return ym3Var;
            }
            ym3 j0 = j0(u);
            if (j0 != null && (((arrayList = (ArrayList) qg2Var.d) != null && arrayList.contains(u)) || (z2 && r(u, j0, arrayList2)))) {
                return j0;
            }
        }
        return null;
    }

    public static ym3 i0(String str) {
        ym3 j0 = j0(str);
        if (j0 != null && !M(j0)) {
            ym3 ym3Var = null;
            for (ym3 ym3Var2 : k0()) {
                if (ym3Var2.b(str) && M(ym3Var2) && (ym3Var == null || p0(ym3Var2, str) > p0(ym3Var, str))) {
                    ym3Var = ym3Var2;
                }
            }
            if (ym3Var != null) {
                return ym3Var;
            }
        }
        return j0;
    }

    public static ym3 j0(String str) {
        ym3 ym3Var = null;
        for (ym3 ym3Var2 : k0()) {
            if (ym3Var2.b(str) && (ym3Var == null || p0(ym3Var2, str) > p0(ym3Var, str))) {
                ym3Var = ym3Var2;
            }
        }
        return ym3Var;
    }

    public static ym3[] k0() {
        if (!c) {
            r0();
        }
        return a;
    }

    public static String l0(String[] strArr) {
        for (String str : strArr) {
            if (str.indexOf(45) >= 0) {
                return TextUtils.join("+", strArr);
            }
        }
        return TextUtils.join("-", strArr);
    }

    public static boolean m0(ym3 ym3Var) {
        return (ym3Var == null || ym3Var.f != 0 || M(ym3Var) || eo3.b()) ? false : true;
    }

    public static long n(ym3 ym3Var) {
        long j2;
        synchronized (ym3Var) {
            if (ym3Var.f != 0) {
                ym3Var.j++;
            }
            j2 = ym3Var.f;
        }
        return j2;
    }

    public static void n0() {
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeDecodeClose(long j2);

    private static native long nativeDecodeOpen(String str, int[] iArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native int nativeDecodeRead(long j2, float[] fArr, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeFileFinish(long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeFileFree(long j2);

    private static native String nativeFileLang(long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeFileNew(long j2, String str, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native String nativeFileNext(long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeFilePush(long j2, float[] fArr, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeFileSetContext(long j2, String str, String str2, String str3, float f2);

    private static native void nativeFree(long j2);

    private static native String[] nativeLangs(long j2);

    private static native long nativeLoad(String str, String str2, String str3);

    private static native void nativePinFast();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String nativeSessionFinish(long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeSessionFree(long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeSessionNew(long j2, String str, int i2, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native String nativeSessionPush(long j2, byte[] bArr, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeSessionSetContext(long j2, String str, String str2, String str3, float f2);

    private static native int nativeVersion();

    public static long o(ym3 ym3Var) {
        boolean z;
        long j2;
        if (!W() || !new File(D(), "tinypar.tpar").exists()) {
            return n(ym3Var);
        }
        synchronized (ym3Var.i) {
            synchronized (ym3Var) {
                try {
                    z = (ym3Var.g != 0 || ym3Var.h || ym3Var.f == 0) ? false : true;
                } finally {
                }
            }
            if (z) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    j2 = nativeLoad(new File(D(), ym3Var.a()).getAbsolutePath(), new File(D(), "silero_vad.onnx").getAbsolutePath(), new File(D(), "tinypar.tpar").getAbsolutePath());
                } catch (Throwable th) {
                    xc4.e("Dictation: tinyasr: load with tinypar failed", th);
                    j2 = 0;
                }
                synchronized (ym3Var) {
                    try {
                        if (j2 == 0) {
                            ym3Var.h = true;
                            xc4.d("Dictation: tinyasr: " + ym3Var.a + " with tinypar rejected: no paragraphs");
                        } else if (ym3Var.g == 0 && ym3Var.f != 0 && W()) {
                            ym3Var.g = j2;
                            xc4.b("Dictation: tinyasr: " + ym3Var.a + " with tinypar loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                        } else {
                            nativeFree(j2);
                        }
                    } finally {
                    }
                }
            }
            synchronized (ym3Var) {
                long j3 = ym3Var.g;
                if (j3 == 0) {
                    return n(ym3Var);
                }
                ym3Var.j++;
                return j3;
            }
        }
    }

    public static void o0(xm3 xm3Var, boolean[] zArr, String str, ArrayList arrayList, boolean z) {
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        pm.h3(new fb7((Object) zArr, (Object) xm3Var, (Object) str, (Object) iArr, z, (byte) 9));
    }

    public static void p(Runnable runnable) {
        h.add(runnable);
    }

    public static int p0(ym3 ym3Var, String str) {
        String[] c2 = ym3Var.c(str);
        int length = c2.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = 1;
            if (i2 >= length) {
                return (c2.length << 1) + i3;
            }
            if (c2[i2].indexOf(45) < 0) {
                i4 = 0;
            }
            i3 |= i4;
            i2++;
        }
    }

    public static void q(ArrayList arrayList, ym3[] ym3VarArr, String[] strArr, String[] strArr2, long j2) {
        String l0 = l0(strArr);
        List asList = Arrays.asList(strArr2);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = asList.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(u((String) it.next()));
        }
        String[] strArr3 = (String[]) linkedHashSet.toArray(new String[0]);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((ym3) obj).a.equals(l0)) {
                return;
            }
        }
        for (ym3 ym3Var : ym3VarArr) {
            if (ym3Var.a.equals(l0)) {
                if (j2 > 0) {
                    ym3Var.e = j2;
                }
                ym3Var.c = strArr2;
                arrayList.add(ym3Var);
                return;
            }
        }
        arrayList.add(new ym3(l0, strArr3, strArr2, j2));
    }

    public static boolean q0(vm3 vm3Var, ArrayList arrayList, int[] iArr, int i2, boolean[] zArr) {
        int i3;
        while (!zArr[0] && (i3 = iArr[0]) < i2) {
            int min = Math.min(48000, i2 - i3);
            float[] fArr = new float[min];
            int i4 = 0;
            while (!zArr[0] && i4 < min) {
                int c2 = vm3Var.c(i4, min - i4, fArr);
                if (c2 <= 0) {
                    if (i4 <= 0) {
                        return true;
                    }
                    arrayList.add(Arrays.copyOf(fArr, i4));
                    iArr[0] = iArr[0] + i4;
                    return true;
                }
                i4 += c2;
            }
            if (i4 > 0) {
                if (i4 != min) {
                    fArr = Arrays.copyOf(fArr, i4);
                }
                arrayList.add(fArr);
                iArr[0] = iArr[0] + i4;
            }
        }
        return false;
    }

    public static boolean r(String str, ym3 ym3Var, ArrayList arrayList) {
        if (arrayList == null || "en".equals(str) || arrayList.contains(str)) {
            return true;
        }
        if (!L() && P(str)) {
            return true;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str2 = (String) obj;
            if (!"en".equals(str2) && ym3Var.b(str2)) {
                return false;
            }
        }
        return true;
    }

    public static synchronized void r0() {
        ym3 ym3Var;
        int i2;
        String[] strArr;
        synchronized (DictationAsr.class) {
            c = true;
            ym3[] ym3VarArr = a;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            File[] listFiles = D().listFiles();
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
            ArrayList a2 = eo3.a();
            if (a2 != null) {
                int size = a2.size();
                int i5 = 0;
                while (i5 < size) {
                    int i6 = i5 + 1;
                    c2d c2dVar = (c2d) a2.get(i5);
                    if (eo3.k(c2dVar)) {
                        String[] strArr2 = (String[]) c2dVar.languages.toArray(new String[0]);
                        int size2 = arrayList2.size();
                        String[] strArr3 = strArr2;
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList2.get(i7);
                            i7++;
                            String[] strArr4 = (String[]) obj;
                            if (A0(strArr4, strArr2)) {
                                strArr3 = strArr4;
                            }
                        }
                        q(arrayList, ym3VarArr, strArr3, strArr2, c2dVar.document.size);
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
                    z |= A0(((ym3) obj2).c, strArr5);
                }
                if (!z) {
                    q(arrayList, ym3VarArr, strArr5, strArr5, new File(D(), l0(strArr5) + ".tzf").length());
                }
                i8 = i9;
            }
            loop6: while (true) {
                int size5 = arrayList.size();
                int i11 = i3;
                while (i11 < size5) {
                    Object obj3 = arrayList.get(i11);
                    i11++;
                    ym3Var = (ym3) obj3;
                    String[] strArr6 = ym3Var.b;
                    int length2 = strArr6.length;
                    int i12 = i3;
                    int i13 = i12;
                    while (i12 < length2) {
                        String str = strArr6[i12];
                        int p0 = p0(ym3Var, str);
                        int size6 = arrayList.size();
                        int i14 = i3;
                        int i15 = i14;
                        while (i15 < size6) {
                            Object obj4 = arrayList.get(i15);
                            i15++;
                            ym3 ym3Var2 = (ym3) obj4;
                            if (ym3Var2 != ym3Var) {
                                i14 = Math.max(i14, p0(ym3Var2, str));
                            }
                        }
                        if (i14 < p0 || i14 == 0) {
                            i2 = i3;
                            break;
                        } else {
                            i13 |= i14 > p0 ? 1 : i3;
                            i12++;
                        }
                    }
                    i2 = 1;
                    int size7 = arrayList.size();
                    int i16 = i3;
                    while (i16 < size7) {
                        Object obj5 = arrayList.get(i16);
                        i16++;
                        ym3 ym3Var3 = (ym3) obj5;
                        if (i13 == 0 && ym3Var3 != ym3Var) {
                            int length3 = ym3Var3.b.length;
                            String[] strArr7 = ym3Var.b;
                            if (length3 > strArr7.length) {
                                int length4 = strArr7.length;
                                boolean z2 = true;
                                for (int i17 = i3; i17 < length4; i17++) {
                                    String str2 = strArr7[i17];
                                    z2 &= p0(ym3Var3, str2) >= p0(ym3Var, str2);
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
                arrayList.remove(ym3Var);
                i3 = 0;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size8 = arrayList.size();
            int i18 = 0;
            while (i18 < size8) {
                Object obj6 = arrayList.get(i18);
                i18++;
                Collections.addAll(linkedHashSet, ((ym3) obj6).b);
            }
            a = (ym3[]) arrayList.toArray(new ym3[0]);
            b = (String[]) linkedHashSet.toArray(new String[0]);
        }
    }

    public static boolean s() {
        for (ym3 ym3Var : k0()) {
            if (M(ym3Var)) {
                return true;
            }
        }
        return false;
    }

    public static void s0(ym3 ym3Var) {
        synchronized (ym3Var) {
            int i2 = ym3Var.j - 1;
            ym3Var.j = i2;
            if (i2 > 0) {
                return;
            }
            ArrayList arrayList = ym3Var.k;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                nativeFree(((Long) obj).longValue());
            }
            ym3Var.k.clear();
        }
    }

    public static void t(StringBuilder sb, JSONArray jSONArray, ArrayList arrayList, int i2) {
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

    public static void t0(Runnable runnable) {
        h.remove(runnable);
    }

    public static String u(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(45);
        if (indexOf >= 0) {
            str = str.substring(0, indexOf);
        }
        return str.toLowerCase(Locale.ROOT);
    }

    public static void u0(ym3 ym3Var) {
        long j2 = ym3Var.g;
        if (j2 != 0) {
            if (ym3Var.j > 0) {
                ym3Var.k.add(Long.valueOf(j2));
            } else {
                nativeFree(j2);
            }
            ym3Var.g = 0L;
        }
        ym3Var.h = false;
    }

    public static void v() {
        pm.h3(new ud((byte) 29));
    }

    public static qg2 v0(String str, ArrayList arrayList, ArrayList arrayList2) {
        ym3 j0 = j0(str);
        if (j0 != null) {
            boolean M = M(i0(str));
            int i2 = -1;
            for (ym3 ym3Var : k0()) {
                if (ym3Var.b(str) && (!M || M(ym3Var))) {
                    int p0 = p0(ym3Var, str) * 1000;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        String str2 = (String) obj;
                        if (!str.equals(str2) && ym3Var.b(str2)) {
                            p0 += 10;
                        }
                    }
                    if (p0 > i2) {
                        j0 = ym3Var;
                        i2 = p0;
                    }
                }
            }
        }
        return new qg2((Object) j0, (Object) str, (Object) arrayList2, (byte) 11);
    }

    public static String w(String str, String str2, boolean z) {
        return str.isEmpty() ? str2 : str2.isEmpty() ? str : z ? str.concat(str2) : tm6.p(str, " ", str2);
    }

    public static qg2 w0(ArrayList arrayList) {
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
        if (!L()) {
            ArrayList arrayList3 = new ArrayList();
            for (String str : b0()) {
                if (P(str)) {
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
                return v0(str2, arrayList3, arrayList2);
            }
        }
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            String str4 = (String) obj3;
            if (j0(str4) != null) {
                return v0(str4, arrayList2, arrayList2);
            }
        }
        ym3[] k0 = k0();
        ym3 ym3Var = null;
        if (k0.length == 0) {
            eo3.l();
            return null;
        }
        int length = k0.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                break;
            }
            ym3 ym3Var2 = k0[i5];
            if (M(ym3Var2) && U(ym3Var2)) {
                ym3Var = ym3Var2;
                break;
            }
            i5++;
        }
        for (ym3 ym3Var3 : k0) {
            if (ym3Var == null && M(ym3Var3)) {
                ym3Var = ym3Var3;
            }
        }
        if (ym3Var == null) {
            ym3Var = k0[0];
        }
        return new qg2((Object) ym3Var, (Object) ym3Var.b[0], (Object) arrayList2, (byte) 11);
    }

    public static float[] x(int i2, ArrayList arrayList) {
        int min = Math.min(i2, 1440000);
        float[] fArr = new float[min];
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size() && i3 < min; i4++) {
            float[] fArr2 = (float[]) arrayList.get(i4);
            int min2 = Math.min(fArr2.length, min - i3);
            System.arraycopy(fArr2, 0, fArr, i3, min2);
            i3 += min2;
        }
        return fArr;
    }

    public static qg2 x0(String[] strArr, float[] fArr, qg2 qg2Var, boolean z, float f2) {
        ym3 h0;
        if (strArr != null && fArr != null && strArr.length == fArr.length) {
            int i2 = -1;
            ym3 ym3Var = null;
            for (int i3 = 0; i3 < fArr.length; i3++) {
                float f3 = fArr[i3];
                if (f3 >= f2 && ((i2 < 0 || f3 > fArr[i2]) && (h0 = h0(strArr[i3], qg2Var, z, false)) != null)) {
                    i2 = i3;
                    ym3Var = h0;
                }
            }
            if (ym3Var != null) {
                return new qg2((Object) ym3Var, (Object) strArr[i2], qg2Var.d, (byte) 11);
            }
        }
        return null;
    }

    public static wm3 y(int i2, long j2, n57 n57Var) {
        String str;
        int max;
        int max2;
        if (n57Var != null) {
            a9c a9cVar = n57Var.k;
            if (a9cVar != null) {
                str = a9cVar.message;
                ArrayList<wcc> arrayList = a9cVar.entities;
                if (!TextUtils.isEmpty(str) && arrayList != null && !arrayList.isEmpty()) {
                    int length = str.length();
                    boolean[] zArr = new boolean[length];
                    boolean z = false;
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        wcc wccVar = arrayList.get(i3);
                        if (((wccVar instanceof rdc) || (wccVar instanceof edc) || (wccVar instanceof ydc) || (wccVar instanceof jdc) || (wccVar instanceof qdc) || (wccVar instanceof cdc) || (wccVar instanceof ycc)) && (max2 = Math.max((max = Math.max(0, Math.min(length, wccVar.offset))), Math.min(length, wccVar.offset + wccVar.length))) > max) {
                            z = true;
                            Arrays.fill(zArr, max, max2, true);
                        }
                    }
                    if (z) {
                        StringBuilder sb = new StringBuilder(length);
                        for (int i4 = 0; i4 < length; i4++) {
                            sb.append(zArr[i4] ? ' ' : str.charAt(i4));
                        }
                        str = sb.toString();
                    }
                }
            } else {
                CharSequence charSequence = n57Var.z;
                if (charSequence != null) {
                    str = charSequence.toString();
                }
            }
            return z(i2, j2, str);
        }
        str = null;
        return z(i2, j2, str);
    }

    public static qg2 y0(String str, qg2 qg2Var) {
        ym3 h0 = h0(str, qg2Var, false, false);
        if (h0 == null) {
            return null;
        }
        return new qg2((Object) h0, (Object) str, qg2Var.d, (byte) 11);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0090 -> B:28:0x0094). Please report as a decompilation issue!!! */
    public static wm3 z(int i2, long j2, CharSequence charSequence) {
        String str;
        String str2;
        rd7 w1;
        if (j2 != 0) {
            try {
                w1 = rd7.w1(i2);
                str = null;
            } catch (Throwable unused) {
                str = null;
            }
            if (j2 > 0) {
                w8d b2 = w1.b2(Long.valueOf(j2));
                if (b2 != null) {
                    str = wu2.m(0, b2.first_name, b2.last_name);
                    String p = hif.p(b2);
                    if (!TextUtils.isEmpty(p)) {
                        if (TextUtils.isEmpty(str)) {
                            str = p;
                        } else {
                            str = str + " " + p;
                        }
                    }
                } else {
                    str = null;
                }
                x8d c2 = w1.c2(j2);
                if (c2 != null) {
                    str2 = c2.about;
                }
                str2 = null;
            } else {
                long j3 = -j2;
                jlb O0 = w1.O0(Long.valueOf(j3));
                if (O0 != null) {
                    str = lc2.K(false, O0);
                    boolean isEmpty = TextUtils.isEmpty(str);
                    String str3 = O0.title;
                    if (isEmpty) {
                        str = str3;
                    } else if (!TextUtils.isEmpty(str3)) {
                        str = O0.title + " " + str;
                    }
                } else {
                    str = null;
                }
                nlb P0 = w1.P0(j3);
                if (P0 != null) {
                    str2 = P0.about;
                }
                str2 = null;
            }
        } else {
            str2 = null;
            str = null;
        }
        wm3 wm3Var = new wm3(F0(str), F0(str2), F0(charSequence != null ? charSequence.toString() : null));
        if (wm3Var.a()) {
            return null;
        }
        return wm3Var;
    }

    public static qg2 z0(String str, qg2 qg2Var, boolean z) {
        ym3 h0 = h0(str, qg2Var, z, true);
        if (h0 == null) {
            return null;
        }
        return new qg2((Object) h0, (Object) str, qg2Var.d, (byte) 11);
    }
}
