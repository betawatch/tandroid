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
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class DictationAsr {
    public static boolean c;
    public static int k;
    public static volatile np3[] a = new np3[0];
    public static volatile String[] b = new String[0];
    public static final String[][] d = {new String[]{"uz-Latn", "uz-Latin-Russian", "uz-Cyrl"}};
    public static final ExecutorService e = Executors.newSingleThreadExecutor();
    public static final ExecutorService f = Executors.newSingleThreadExecutor();
    public static final ExecutorService g = Executors.newSingleThreadExecutor();
    public static final ArrayList h = new ArrayList();
    public static final ConcurrentHashMap i = new ConcurrentHashMap();
    public static final Pattern j = Pattern.compile("(?is)```.*?```|`[^`]+`|\\b(?:https?://|www\\.|t\\.me/)\\S+|\\S+@\\S+\\.\\S+");

    public static void A() {
        for (np3 np3Var : k0()) {
            synchronized (np3Var) {
                if (np3Var.f != 0) {
                    if (np3Var.j > 0) {
                        np3Var.k.add(Long.valueOf(np3Var.f));
                    } else {
                        nativeFree(np3Var.f);
                    }
                    np3Var.f = 0L;
                }
                u0(np3Var);
                np3Var.l = false;
            }
            synchronized (np3Var.p) {
                np3Var.p.clear();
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
        rq3.g(file2);
        pk7.e1().edit().remove("tinylid_etag").remove("tinylid_checked").remove("tinylid_lang").apply();
        DictationLid.e = false;
        DictationLid.a.execute(new fp3((byte) 1));
        SharedPreferences.Editor edit = pk7.e1().edit();
        for (String str : pk7.e1().getAll().keySet()) {
            if (str.startsWith("tinyasr_etag_") || str.startsWith("tinyasr_checked_") || str.startsWith("tinyasr_manual_") || str.startsWith("tinyasr_user_lang_")) {
                edit.remove(str);
            }
        }
        edit.apply();
        SharedPreferences.Editor edit2 = pk7.e1().edit();
        for (String str2 : pk7.e1().getAll().keySet()) {
            if (str2.startsWith("speech_doc_")) {
                edit2.remove(str2);
            }
        }
        edit2.apply();
        r0();
        zf4.b("Dictation: tinyasr: models, VAD, tinypar and tinylid deleted");
        v();
    }

    public static ue3 A0(String str, ue3 ue3Var, boolean z) {
        byte b2 = 1;
        np3 i0 = i0(str, ue3Var, z, true);
        if (i0 == null) {
            return null;
        }
        return new ue3(i0, str, (List) ue3Var.d, b2);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ue3 B(ue3 ue3Var, float[] fArr, String[] strArr) {
        byte b2;
        float[] fArr2;
        nq3 n;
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
        List list = (List) ue3Var.d;
        String d0 = d0(DictationLid.d, new ue3((np3) ue3Var.b, (String) ue3Var.c, (list == null || list.isEmpty()) ? iq3.h(a.b) : (List) ue3Var.d, b2));
        ue3 ue3Var2 = null;
        if (DictationLid.c != 0) {
            try {
                fArr2 = (float[]) DictationLid.a.submit(new sg3(bArr, iArr, d0, b2)).get();
            } catch (Exception unused2) {
            }
            n = DictationLid.n(0.6f, fArr2);
            if (n != null) {
                boolean z = n.c;
                String str = n.a;
                if (z) {
                    strArr[0] = str;
                    ue3Var2 = A0(str, ue3Var, true);
                } else if (!"other".equals(str) || n.b < 0.6f) {
                    ue3Var2 = y0(DictationLid.d, fArr2, ue3Var, true);
                }
            }
            if (ue3Var2 == null || (n != null && !"nospeech".equals(n.a))) {
                ue3Var = ue3Var2;
            }
            StringBuilder sb = new StringBuilder("Dictation: tinylid: file, ");
            sb.append(iArr[0]);
            sb.append(" ms speech in ");
            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            sb.append(" ms");
            sb.append((iArr[0] < 5000 || fArr2 == null || TextUtils.isEmpty(d0)) ? "" : o40.j(" among ", d0));
            sb.append(": ");
            sb.append(n);
            sb.append(" → ");
            sb.append(ue3Var == null ? ue3Var : "unknown language");
            zf4.b(sb.toString());
            return ue3Var;
        }
        fArr2 = null;
        n = DictationLid.n(0.6f, fArr2);
        if (n != null) {
        }
        if (ue3Var2 == null) {
        }
        ue3Var = ue3Var2;
        StringBuilder sb2 = new StringBuilder("Dictation: tinylid: file, ");
        sb2.append(iArr[0]);
        sb2.append(" ms speech in ");
        sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
        sb2.append(" ms");
        sb2.append((iArr[0] < 5000 || fArr2 == null || TextUtils.isEmpty(d0)) ? "" : o40.j(" among ", d0));
        sb2.append(": ");
        sb2.append(n);
        sb2.append(" → ");
        sb2.append(ue3Var == null ? ue3Var : "unknown language");
        zf4.b(sb2.toString());
        return ue3Var;
    }

    public static boolean B0(String[] strArr, String[] strArr2) {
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

    public static ue3 C(float[] fArr, String[] strArr, boolean[] zArr) {
        boolean z;
        String[] strArr2;
        ue3 B;
        String str;
        if (strArr != null) {
            strArr[0] = null;
        }
        zArr[0] = false;
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        np3[] k0 = k0();
        int length = k0.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                z = false;
                break;
            }
            np3 np3Var = k0[i2];
            if (N(np3Var) && V(np3Var)) {
                z = true;
                break;
            }
            i2++;
        }
        DictationLid.a(context, z, true);
        ue3 w0 = w0(null);
        if (w0 == null || fArr == null || fArr.length == 0 || (B = B(w0, fArr, (strArr2 = new String[1]))) == w0) {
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

    public static void C0(String str) {
        pk7.e1().edit().putBoolean("asr_auto", false).putString("asr_langs", str).apply();
    }

    public static File D() {
        return new File(a.b.getFilesDir(), "tinyasr");
    }

    public static void D0(boolean z) {
        pk7.e1().edit().putBoolean("asr_auto", z).apply();
    }

    public static void E(np3 np3Var, String str) {
        if (np3Var != null) {
            if (N(np3Var)) {
                if (str != null) {
                    f0(str);
                    v();
                    return;
                }
                return;
            }
            pk7.e1().edit().putBoolean("tinyasr_manual_" + np3Var.a, true).apply();
            if (str != null) {
                synchronized (np3Var.p) {
                    np3Var.p.add(str);
                }
                if (np3Var.m) {
                    v();
                    return;
                }
            }
            F(np3Var, false);
            Context context = a.b;
            if (context == null) {
                ExecutorService executorService = DictationLid.a;
            } else {
                DictationLid.a(context, true, true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void E0(String str, boolean z) {
        int i2;
        StringBuilder sb = new StringBuilder();
        String[] c0 = c0();
        int length = c0.length;
        while (i2 < length) {
            String str2 = c0[i2];
            if (str2.equals(str)) {
                i2 = z ? 0 : i2 + 1;
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(str2);
            } else {
                if (!Q(str2)) {
                }
                if (sb.length() > 0) {
                }
                sb.append(str2);
            }
        }
        SharedPreferences.Editor putString = pk7.e1().edit().putString("asr_langs", sb.toString());
        if (sb.length() == 0) {
            putString.putBoolean("asr_auto", true);
        }
        putString.apply();
    }

    public static void F(np3 np3Var, boolean z) {
        long j2;
        if (np3Var.m) {
            return;
        }
        byte b2 = 1;
        np3Var.m = true;
        np3Var.n = 0.0f;
        if (!new File(D(), "silero_vad.onnx").exists()) {
            TLRPC.TL_transcriptionModel f2 = rq3.f(rq3.a(), "silero-vad");
            if ((f2 != null ? f2.document.size : 0L) > 0) {
                TLRPC.TL_transcriptionModel f3 = rq3.f(rq3.a(), "silero-vad");
                j2 = f3 != null ? f3.document.size : 0L;
            } else {
                j2 = 2300000;
            }
            i.putIfAbsent("silero_vad.onnx", new long[]{0, j2});
            v();
        }
        if (!new File(D(), np3Var.b()).exists()) {
            i.putIfAbsent(np3Var.b(), new long[]{0, np3Var.e});
            v();
        }
        v();
        H(z);
        f.execute(new cp3(z, np3Var, b2));
    }

    public static void F0(String str, String str2) {
        pk7.e1().edit().putString("asr_variant_" + str, str2).apply();
    }

    public static int G(String str, TLRPC.TL_transcriptionModel tL_transcriptionModel, np3 np3Var, boolean z) {
        File file = new File(D(), str);
        if (tL_transcriptionModel == null && !file.exists()) {
            zf4.b("Dictation: tinyasr: " + str + " isn't on the server");
        }
        try {
            return rq3.c(tL_transcriptionModel, file, z, new tw2((Object) str, (Object) np3Var, (Object) new long[]{0}, (byte) 7));
        } finally {
            g0(str);
        }
    }

    public static String G0() {
        if (M()) {
            return null;
        }
        String str = null;
        for (String str2 : c0()) {
            if (Q(str2)) {
                if (str != null) {
                    return null;
                }
                str = str2;
            }
        }
        return str;
    }

    public static void H(boolean z) {
        if (X()) {
            g.execute(new gp3((byte) 0, z));
        }
    }

    public static String H0(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String trim = j.matcher(str).replaceAll(" ").trim();
        if (trim.isEmpty()) {
            return null;
        }
        return trim;
    }

    public static void I(long j2, long j3, boolean[] zArr, StringBuilder sb, ArrayList arrayList, mp3 mp3Var, boolean[] zArr2) {
        String nativeFileNext;
        while (!zArr2[0] && (nativeFileNext = nativeFileNext(j2)) != null) {
            if (zArr[0]) {
                zArr[0] = false;
                zf4.b("Dictation: tinyasr: file, first words in " + (SystemClock.elapsedRealtime() - j3) + " ms");
            }
            try {
                t(sb, new JSONArray(nativeFileNext), arrayList, 0);
            } catch (Exception e2) {
                zf4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e2.getClass().getSimpleName());
            }
            o0(mp3Var, zArr2, sb.toString(), arrayList, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void I0(ArrayList arrayList, kp3 kp3Var, ue3 ue3Var, lp3 lp3Var, mp3 mp3Var, boolean[] zArr, boolean z) {
        long j2;
        long nativeFileNew;
        int i2;
        StringBuilder sb;
        ArrayList arrayList2;
        long j3;
        int i3;
        mp3 mp3Var2;
        boolean[] zArr2;
        Throwable th;
        ArrayList arrayList3 = arrayList;
        mp3 mp3Var3 = mp3Var;
        boolean[] zArr3 = zArr;
        if (z) {
            q92.c(true);
        }
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
        np3 np3Var = (np3) ue3Var.b;
        long o = z ? o(np3Var) : n(np3Var);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (o == 0) {
            j2 = 0;
            nativeFileNew = 0;
        } else {
            j2 = 0;
            nativeFileNew = nativeFileNew(o, np3Var.a((String) ue3Var.c), P() ? 4 : 2);
        }
        if (nativeFileNew != j2 && lp3Var != null && !lp3Var.a()) {
            nativeFileSetContext(nativeFileNew, lp3Var.a, lp3Var.b, lp3Var.c, 0.0f);
        }
        long j4 = nativeFileNew;
        int i4 = 0;
        if (nativeFileNew == j2) {
            if (z) {
                q92.c(false);
            }
            if (kp3Var != null) {
                kp3Var.close();
            }
            if (o != 0) {
                s0(np3Var);
            }
            zf4.b("Dictation: tinyasr: can't transcribe");
            bm.g3(new uj3(zArr3, mp3Var3, (byte) 13));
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
                                    I(j3, elapsedRealtime, zArr4, sb3, arrayList5, mp3Var3, zArr3);
                                    i6 += 48000;
                                    mp3Var3 = mp3Var;
                                    zArr3 = zArr;
                                    i5 = i7;
                                    sb2 = sb3;
                                    arrayList4 = arrayList5;
                                    j4 = j3;
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (z) {
                                    }
                                    if (kp3Var != null) {
                                    }
                                    nativeFileFree(j3);
                                    s0(np3Var);
                                    throw th;
                                }
                            }
                        }
                        i5++;
                        arrayList3 = arrayList;
                        i4 = i2;
                        mp3Var3 = mp3Var;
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
                        q92.c(false);
                    }
                    if (kp3Var != null) {
                        kp3Var.close();
                    }
                    nativeFileFree(j3);
                    s0(np3Var);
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
        if (kp3Var != null && !zArr[i2]) {
            float[] fArr2 = new float[48000];
            while (!zArr[i2]) {
                i3 = i2;
                try {
                    int c2 = kp3Var.c(i3, 48000, fArr2);
                    if (c2 <= 0) {
                        break;
                    }
                    nativeFilePush(j3, fArr2, i3, c2);
                    I(j3, elapsedRealtime, zArr4, sb, arrayList2, mp3Var, zArr);
                    i2 = 0;
                } catch (Throwable th4) {
                    zf4.e("Dictation: tinyasr: stream read failed", th4);
                }
            }
        }
        i3 = 0;
        if (zArr[i3]) {
            mp3Var2 = mp3Var;
            zArr2 = zArr;
        } else {
            nativeFileFinish(j3);
            mp3Var2 = mp3Var;
            zArr2 = zArr;
            I(j3, elapsedRealtime, zArr4, sb, arrayList2, mp3Var2, zArr2);
        }
        zf4.b("Dictation: tinyasr: file " + ue3Var + " in " + nativeFileLang(j3) + ", " + sb.length() + " chars in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        if (z) {
            q92.c(false);
        }
        if (kp3Var != null) {
            kp3Var.close();
        }
        nativeFileFree(j3);
        s0(np3Var);
        o0(mp3Var2, zArr2, sb.toString(), arrayList2, true);
    }

    public static boolean J(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            jSONArray = jSONArray2;
        }
        JSONObject optJSONObject = jSONArray != null ? jSONArray.optJSONObject(0) : null;
        return optJSONObject != null && optJSONObject.optBoolean("join");
    }

    public static np3 J0(String str) {
        for (np3 np3Var : k0()) {
            if (np3Var.c(str) && N(np3Var)) {
                ArrayList a2 = rq3.a();
                if (rq3.i(rq3.f(a2, np3Var.c), new File(D(), np3Var.b())) || rq3.i(rq3.f(a2, "silero-vad"), new File(D(), "silero_vad.onnx")) || (X() && rq3.i(rq3.f(a2, "tinypar"), new File(D(), "tinypar.tpar")))) {
                    return np3Var;
                }
            }
        }
        return null;
    }

    public static boolean K(String str, String str2) {
        String u = u(str2);
        for (String str3 : str.split(",")) {
            if (u(str3).equals(u)) {
                return true;
            }
        }
        return false;
    }

    public static float K0(String str) {
        float f2 = 0.0f;
        if (str == null) {
            return 0.0f;
        }
        for (np3 np3Var : k0()) {
            if (np3Var.c(str) && O(np3Var)) {
                synchronized (np3Var.p) {
                    if (np3Var.p.contains(str)) {
                        f2 = Math.max(f2, np3Var.n);
                    }
                }
            }
        }
        return f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean L(int i2) {
        boolean z;
        if (znc.q(i2)) {
            pk7 u1 = pk7.u1(i2);
            String str = u1.n4.t0.f;
            if (str != null) {
                int hashCode = str.hashCode();
                if (hashCode != -1609594047) {
                    if (hashCode != -318452137) {
                        if (hashCode == 270940796) {
                            str.equals("disabled");
                        }
                    } else if (str.equals("premium")) {
                        z = u1.getUserConfig().p();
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

    public static String L0(ArrayList arrayList) {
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
        String script = ULocale.addLikelySubtags(a3.a(u)).getScript();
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

    public static boolean M() {
        return pk7.e1().getBoolean("asr_auto", true);
    }

    public static String M0(np3 np3Var, String str) {
        String u = u(str);
        if (u != null && !u.equals(str)) {
            for (String str2 : np3Var.d(u)) {
                if (str2.equalsIgnoreCase(str)) {
                    return str2;
                }
            }
            str = u;
        }
        String[] d2 = np3Var.d(str);
        if (d2.length == 0) {
            return str;
        }
        String string = pk7.e1().getString("asr_variant_" + str, null);
        int length = d2.length;
        for (int i2 = 0; i2 < length; i2++) {
            String str3 = d2[i2];
            if (str3.equalsIgnoreCase(string)) {
                return str3;
            }
        }
        return d2[0];
    }

    public static boolean N(np3 np3Var) {
        return np3Var != null && new File(D(), np3Var.b()).exists() && new File(D(), "silero_vad.onnx").exists();
    }

    public static int N0() {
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

    public static boolean O(np3 np3Var) {
        return np3Var != null && np3Var.m;
    }

    public static void O0(np3 np3Var, boolean z, op3 op3Var) {
        byte b2 = 1;
        if (np3Var.f != 0) {
            op3Var.a(true);
            return;
        }
        if (!N(np3Var) && !z && !rq3.b()) {
            op3Var.a(false);
            return;
        }
        np3Var.o.add(op3Var);
        if (!N(np3Var)) {
            F(np3Var, false);
        } else {
            if (np3Var.l) {
                return;
            }
            np3Var.l = true;
            e.execute(new xo3(np3Var, b2));
        }
    }

    public static boolean P() {
        return hqa.o() == 2;
    }

    public static boolean Q(String str) {
        String string = pk7.e1().getString("asr_langs", null);
        if (string != null) {
            return ho4.x(",", string, ",").contains("," + str + ",");
        }
        if (str != null) {
            np3[] k0 = k0();
            int length = k0.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                np3 np3Var = k0[i2];
                if (!np3Var.c(str) || !N(np3Var)) {
                    i2++;
                } else if (pk7.e1().getBoolean("tinyasr_user_lang_".concat(str), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean R() {
        if (M()) {
            return true;
        }
        int i2 = 0;
        for (String str : c0()) {
            if (Q(str) && (i2 = i2 + 1) > 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean S(np3 np3Var) {
        return (np3Var == null || np3Var.f == 0) ? false : true;
    }

    public static boolean T(int i2) {
        if (znc.h(i2).p()) {
            return pk7.e1().getBoolean("asr_local_premium", false);
        }
        return true;
    }

    public static boolean U(int i2) {
        return L(i2) && rq3.h();
    }

    public static boolean V(np3 np3Var) {
        if (np3Var != null) {
            if (pk7.e1().getBoolean("tinyasr_manual_" + np3Var.a, false)) {
                return true;
            }
        }
        return false;
    }

    public static boolean W(String str) {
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

    public static boolean X() {
        return pk7.e1().getBoolean("asr_paragraphs", true);
    }

    public static boolean Y() {
        boolean z = l21.a;
        return pk7.e1().getBoolean("asr_show_detected", false);
    }

    public static boolean Z() {
        return L(znc.t0) && rq3.h();
    }

    public static boolean a0() {
        if (Z()) {
            return s() || rq3.b();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b0(String str, boolean[] zArr, rfc rfcVar, ue3 ue3Var, lp3 lp3Var) {
        boolean z;
        byte b2;
        byte b3;
        mjb mjbVar;
        mjb mjbVar2;
        File file;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            file = new File(str);
            z = W(str);
            try {
            } catch (Throwable th) {
                th = th;
                zf4.e("Dictation: tinyasr: openAudioStream failed", th);
                b3 = z;
                mjbVar = null;
                if (mjbVar != null) {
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
                zf4.b("Dictation: tinyasr: nativeDecodeOpen failed err=" + iArr[0] + " errno=" + iArr[1] + " len=" + file.length());
                mjbVar = null;
            } else {
                jp3 jp3Var = new jp3();
                jp3Var.a = nativeDecodeOpen;
                mjbVar = jp3Var;
            }
        } else {
            b3 = 1;
            b3 = 1;
            b2 = 0;
            long[] jArr = wjb.L;
            mjbVar = new mjb(new xq4((Object) file.getAbsolutePath(), (Object) file, (byte) 29), 0L, 0L, null, null);
            if (!(mjbVar.b != null)) {
                mjbVar.close();
                mjbVar = null;
            }
            if (mjbVar == null) {
                zf4.b("Dictation: tinyasr: openAudio returned null (not ogg, exists=" + file.exists() + " canRead=" + file.canRead() + " len=" + file.length() + ")");
            }
        }
        if (mjbVar != null) {
            zf4.b("Dictation: tinyasr: can't decode " + str);
            bm.g3(new yo3(zArr, rfcVar, b2));
            return;
        }
        int i2 = b2;
        ArrayList arrayList = new ArrayList();
        int[] iArr2 = {i2};
        try {
            boolean q0 = q0(mjbVar, arrayList, iArr2, 96000, zArr);
            if (zArr[i2]) {
                mjbVar.close();
                return;
            }
            if (iArr2[i2] == 0) {
                mjbVar.close();
                zf4.b("Dictation: tinyasr: empty audio " + str);
                bm.g3(new yo3(zArr, rfcVar, b3));
                return;
            }
            zf4.b("Dictation: tinyasr: first " + (iArr2[0] / 16) + " ms decoded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            String[] strArr = new String[1];
            ue3 B = B(ue3Var, x(iArr2[0], arrayList), strArr);
            if (!zArr[0] && !q0 && strArr[0] == null && iArr2[0] < 480000) {
                q0 = q0(mjbVar, arrayList, iArr2, 480000, zArr);
                if (!zArr[0]) {
                    B = B(ue3Var, x(iArr2[0], arrayList), strArr);
                }
            }
            if (!zArr[0] && !q0 && strArr[0] == null && iArr2[0] < 1440000) {
                q0 = q0(mjbVar, arrayList, iArr2, 1440000, zArr);
                if (!zArr[0]) {
                    B = B(ue3Var, x(iArr2[0], arrayList), strArr);
                }
            }
            ue3 ue3Var2 = B;
            if (zArr[0]) {
                mjbVar.close();
                return;
            }
            if (q0) {
                mjbVar.close();
                mjbVar2 = null;
            } else {
                mjbVar2 = mjbVar;
            }
            bm.g3(new zo3(zArr, mjbVar2, ue3Var2, rfcVar, arrayList, lp3Var));
        } catch (Throwable th3) {
            zf4.e("Dictation: tinyasr: prefix decode failed", th3);
            mjbVar.close();
            bm.g3(new yo3(zArr, rfcVar, (byte) 2));
        }
    }

    public static String[] c0() {
        if (!c) {
            r0();
        }
        return b;
    }

    public static String d0(String[] strArr, ue3 ue3Var) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (((List) ue3Var.d) != null && M()) {
            linkedHashSet.addAll((List) ue3Var.d);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && i0(str, ue3Var, false, false) != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e0(np3 np3Var) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        File file = new File(D(), np3Var.b());
        File file2 = new File(D(), "silero_vad.onnx");
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        try {
            long nativeLoad = nativeLoad(file.getAbsolutePath(), file2.getAbsolutePath(), null);
            if (nativeLoad == 0) {
                zf4.d("Dictation: tinyasr: " + np3Var.a + " rejected (" + file.length() + " + " + file2.length() + " bytes)");
                file.delete();
                rq3.g(file);
                SharedPreferences.Editor edit = pk7.e1().edit();
                StringBuilder sb = new StringBuilder("tinyasr_checked_");
                sb.append(np3Var.a);
                edit.remove(sb.toString()).apply();
                np3Var.l = false;
                if (np3Var.f == 0) {
                    bm.g3(new cp3(z, np3Var, objArr4 == true ? 1 : 0));
                }
                v();
                return;
            }
            String[] nativeLangs = nativeLangs(nativeLoad);
            if (nativeLangs != null && nativeLangs.length > 0) {
                np3Var.d = nativeLangs;
            }
            synchronized (np3Var) {
                long j2 = np3Var.f;
                np3Var.f = nativeLoad;
                if (j2 != 0) {
                    if (np3Var.j > 0) {
                        np3Var.k.add(Long.valueOf(j2));
                    } else {
                        nativeFree(j2);
                    }
                }
                u0(np3Var);
            }
            zf4.b("Dictation: tinyasr: " + np3Var.a + " loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            bm.g3(new cp3(true, np3Var, objArr3 == true ? 1 : 0));
        } catch (Throwable th) {
            zf4.e("Dictation: tinyasr: load failed", th);
            np3Var.l = false;
            bm.g3(new cp3(objArr2 == true ? 1 : 0, np3Var, objArr == true ? 1 : 0));
        }
    }

    public static void f0(String str) {
        if (str == null) {
            return;
        }
        pk7.e1().edit().putBoolean("tinyasr_user_lang_".concat(str), true).apply();
    }

    public static void g0(String str) {
        if (i.remove(str) != null) {
            v();
        }
    }

    public static boolean h0(long[] jArr) {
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

    public static np3 i0(String str, ue3 ue3Var, boolean z, boolean z2) {
        List list;
        String u = u(str);
        if (z || M() || Q(u)) {
            List list2 = z ? null : (List) ue3Var.d;
            np3 np3Var = (np3) ue3Var.b;
            if (np3Var.c(u) && r(u, np3Var, list2)) {
                return np3Var;
            }
            boolean z3 = z || z2 || (list2 != null && list2.contains(u)) || (!M() && Q(u));
            for (np3 np3Var2 : k0()) {
                if (np3Var2.c(u) && N(np3Var2) && ((z3 || V(np3Var2)) && r(u, np3Var2, list2))) {
                    return np3Var2;
                }
            }
            np3 j0 = j0(u);
            if (j0 != null && (((list = (List) ue3Var.d) != null && list.contains(u)) || (z2 && r(u, j0, list2)))) {
                return j0;
            }
        }
        return null;
    }

    public static np3 j0(String str) {
        np3 np3Var = null;
        for (np3 np3Var2 : k0()) {
            if (np3Var2.c(str) && (np3Var == null || p0(np3Var2, str) > p0(np3Var, str))) {
                np3Var = np3Var2;
            }
        }
        return np3Var;
    }

    public static np3[] k0() {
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

    public static boolean m0(np3 np3Var) {
        return (np3Var == null || np3Var.f != 0 || N(np3Var) || rq3.b()) ? false : true;
    }

    public static long n(np3 np3Var) {
        long j2;
        synchronized (np3Var) {
            if (np3Var.f != 0) {
                np3Var.j++;
            }
            j2 = np3Var.f;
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
    public static native long nativeSessionNew(long j2, String str, String str2, int i2, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native String nativeSessionPush(long j2, byte[] bArr, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeSessionSetContext(long j2, String str, String str2, String str3, float f2);

    private static native int nativeVersion();

    public static long o(np3 np3Var) {
        boolean z;
        long j2;
        if (!X() || !new File(D(), "tinypar.tpar").exists()) {
            return n(np3Var);
        }
        synchronized (np3Var.i) {
            synchronized (np3Var) {
                try {
                    z = (np3Var.g != 0 || np3Var.h || np3Var.f == 0) ? false : true;
                } finally {
                }
            }
            if (z) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    j2 = nativeLoad(new File(D(), np3Var.b()).getAbsolutePath(), new File(D(), "silero_vad.onnx").getAbsolutePath(), new File(D(), "tinypar.tpar").getAbsolutePath());
                } catch (Throwable th) {
                    zf4.e("Dictation: tinyasr: load with tinypar failed", th);
                    j2 = 0;
                }
                synchronized (np3Var) {
                    try {
                        if (j2 == 0) {
                            np3Var.h = true;
                            zf4.d("Dictation: tinyasr: " + np3Var.a + " with tinypar rejected: no paragraphs");
                        } else if (np3Var.g == 0 && np3Var.f != 0 && X()) {
                            np3Var.g = j2;
                            zf4.b("Dictation: tinyasr: " + np3Var.a + " with tinypar loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                        } else {
                            nativeFree(j2);
                        }
                    } finally {
                    }
                }
            }
            synchronized (np3Var) {
                long j3 = np3Var.g;
                if (j3 == 0) {
                    return n(np3Var);
                }
                np3Var.j++;
                return j3;
            }
        }
    }

    public static void o0(mp3 mp3Var, boolean[] zArr, String str, ArrayList arrayList, boolean z) {
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        bm.g3(new oi7((Object) zArr, (Object) mp3Var, (Object) str, (Object) iArr, z, (byte) 9));
    }

    public static void p(Runnable runnable) {
        h.add(runnable);
    }

    public static int p0(np3 np3Var, String str) {
        String[] d2 = np3Var.d(str);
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

    public static void q(ArrayList arrayList, np3[] np3VarArr, String[] strArr, String[] strArr2, long j2) {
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
            if (((np3) obj).a.equals(l0)) {
                return;
            }
        }
        for (np3 np3Var : np3VarArr) {
            if (np3Var.a.equals(l0)) {
                if (j2 > 0) {
                    np3Var.e = j2;
                }
                np3Var.c = strArr2;
                arrayList.add(np3Var);
                return;
            }
        }
        arrayList.add(new np3(l0, strArr3, strArr2, j2));
    }

    public static boolean q0(kp3 kp3Var, ArrayList arrayList, int[] iArr, int i2, boolean[] zArr) {
        int i3;
        while (!zArr[0] && (i3 = iArr[0]) < i2) {
            int min = Math.min(48000, i2 - i3);
            float[] fArr = new float[min];
            int i4 = 0;
            while (!zArr[0] && i4 < min) {
                int c2 = kp3Var.c(i4, min - i4, fArr);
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

    public static boolean r(String str, np3 np3Var, List list) {
        if (list == null || "en".equals(str) || list.contains(str) || (!M() && Q(str))) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!"en".equals(str2) && np3Var.c(str2)) {
                return false;
            }
        }
        return true;
    }

    public static synchronized void r0() {
        np3 np3Var;
        int i2;
        String[] strArr;
        synchronized (DictationAsr.class) {
            c = true;
            np3[] np3VarArr = a;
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
            ArrayList a2 = rq3.a();
            if (a2 != null) {
                int size = a2.size();
                int i5 = 0;
                while (i5 < size) {
                    int i6 = i5 + 1;
                    TLRPC.TL_transcriptionModel tL_transcriptionModel = (TLRPC.TL_transcriptionModel) a2.get(i5);
                    if (rq3.j(tL_transcriptionModel)) {
                        String[] strArr2 = (String[]) tL_transcriptionModel.languages.toArray(new String[0]);
                        int size2 = arrayList2.size();
                        String[] strArr3 = strArr2;
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList2.get(i7);
                            i7++;
                            String[] strArr4 = (String[]) obj;
                            if (B0(strArr4, strArr2)) {
                                strArr3 = strArr4;
                            }
                        }
                        q(arrayList, np3VarArr, strArr3, strArr2, tL_transcriptionModel.document.size);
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
                    z |= B0(((np3) obj2).c, strArr5);
                }
                if (!z) {
                    q(arrayList, np3VarArr, strArr5, strArr5, new File(D(), l0(strArr5) + ".tzf").length());
                }
                i8 = i9;
            }
            loop6: while (true) {
                int size5 = arrayList.size();
                int i11 = i3;
                while (i11 < size5) {
                    Object obj3 = arrayList.get(i11);
                    i11++;
                    np3Var = (np3) obj3;
                    String[] strArr6 = np3Var.b;
                    int length2 = strArr6.length;
                    int i12 = i3;
                    int i13 = i12;
                    while (i12 < length2) {
                        String str = strArr6[i12];
                        int p0 = p0(np3Var, str);
                        int size6 = arrayList.size();
                        int i14 = i3;
                        int i15 = i14;
                        while (i15 < size6) {
                            Object obj4 = arrayList.get(i15);
                            i15++;
                            np3 np3Var2 = (np3) obj4;
                            if (np3Var2 != np3Var) {
                                i14 = Math.max(i14, p0(np3Var2, str));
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
                        np3 np3Var3 = (np3) obj5;
                        if (i13 == 0 && np3Var3 != np3Var) {
                            int length3 = np3Var3.b.length;
                            String[] strArr7 = np3Var.b;
                            if (length3 > strArr7.length) {
                                int length4 = strArr7.length;
                                boolean z2 = true;
                                for (int i17 = i3; i17 < length4; i17++) {
                                    String str2 = strArr7[i17];
                                    z2 &= p0(np3Var3, str2) >= p0(np3Var, str2);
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
                arrayList.remove(np3Var);
                i3 = 0;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size8 = arrayList.size();
            int i18 = 0;
            while (i18 < size8) {
                Object obj6 = arrayList.get(i18);
                i18++;
                Collections.addAll(linkedHashSet, ((np3) obj6).b);
            }
            a = (np3[]) arrayList.toArray(new np3[0]);
            b = (String[]) linkedHashSet.toArray(new String[0]);
        }
    }

    public static boolean s() {
        for (np3 np3Var : k0()) {
            if (N(np3Var)) {
                return true;
            }
        }
        return false;
    }

    public static void s0(np3 np3Var) {
        synchronized (np3Var) {
            int i2 = np3Var.j - 1;
            np3Var.j = i2;
            if (i2 > 0) {
                return;
            }
            ArrayList arrayList = np3Var.k;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                nativeFree(((Long) obj).longValue());
            }
            np3Var.k.clear();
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

    public static void u0(np3 np3Var) {
        long j2 = np3Var.g;
        if (j2 != 0) {
            if (np3Var.j > 0) {
                np3Var.k.add(Long.valueOf(j2));
            } else {
                nativeFree(j2);
            }
            np3Var.g = 0L;
        }
        np3Var.h = false;
    }

    public static void v() {
        bm.g3(new fp3((byte) 0));
    }

    public static ue3 v0(String str, ArrayList arrayList, ArrayList arrayList2) {
        np3 j0 = j0(str);
        int i2 = 0;
        if (j0 != null) {
            int i3 = -1;
            for (np3 np3Var : k0()) {
                if (np3Var.c(str)) {
                    int p0 = (N(np3Var) ? 1 : 0) + (p0(np3Var, str) * 1000);
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        String str2 = (String) obj;
                        if (!str.equals(str2) && np3Var.c(str2)) {
                            p0 += 10;
                        }
                    }
                    if (p0 > i3) {
                        j0 = np3Var;
                        i3 = p0;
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
            if (!str3.equals(str) && j0.c(str3)) {
                sb.append(',');
                sb.append(str3);
            }
        }
        return new ue3((Object) j0, (Object) sb.toString(), (Object) arrayList2, (byte) 1);
    }

    public static String w(String str, String str2, boolean z) {
        return str.isEmpty() ? str2 : str2.isEmpty() ? str : z ? str.concat(str2) : ho4.x(str, " ", str2);
    }

    public static ue3 w0(ArrayList arrayList) {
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
        if (!M()) {
            ArrayList arrayList3 = new ArrayList();
            for (String str : c0()) {
                if (Q(str)) {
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
        np3[] k0 = k0();
        np3 np3Var = null;
        if (k0.length == 0) {
            rq3.k();
            return null;
        }
        int length = k0.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                break;
            }
            np3 np3Var2 = k0[i5];
            if (N(np3Var2) && V(np3Var2)) {
                np3Var = np3Var2;
                break;
            }
            i5++;
        }
        for (np3 np3Var3 : k0) {
            if (np3Var == null && N(np3Var3)) {
                np3Var = np3Var3;
            }
        }
        if (np3Var == null) {
            np3Var = k0[0];
        }
        return new ue3((Object) np3Var, (Object) TextUtils.join(",", np3Var.b), (Object) arrayList2, (byte) 1);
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

    public static ue3 x0(ue3 ue3Var, float[] fArr, String[] strArr) {
        ue3 y0 = y0(strArr, fArr, ue3Var, false);
        return (y0 == null || M() || ((String) y0.c).indexOf(44) < 0) ? y0 : new ue3(y0.b, (Object) y0.s(), y0.d, (byte) 1);
    }

    public static lp3 y(int i2, long j2, fc7 fc7Var) {
        String str;
        int max;
        int max2;
        if (fc7Var != null) {
            TLRPC.Message message = fc7Var.k;
            if (message != null) {
                str = message.message;
                ArrayList<TLRPC.MessageEntity> arrayList = message.entities;
                if (!TextUtils.isEmpty(str) && arrayList != null && !arrayList.isEmpty()) {
                    int length = str.length();
                    boolean[] zArr = new boolean[length];
                    boolean z = false;
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        TLRPC.MessageEntity messageEntity = arrayList.get(i3);
                        if (((messageEntity instanceof TLRPC.TL_messageEntityPre) || (messageEntity instanceof TLRPC.TL_messageEntityCode) || (messageEntity instanceof TLRPC.TL_messageEntityUrl) || (messageEntity instanceof TLRPC.TL_messageEntityEmail) || (messageEntity instanceof TLRPC.TL_messageEntityPhone) || (messageEntity instanceof TLRPC.TL_messageEntityBotCommand) || (messageEntity instanceof TLRPC.TL_messageEntityBankCard)) && (max2 = Math.max((max = Math.max(0, Math.min(length, messageEntity.offset))), Math.min(length, messageEntity.offset + messageEntity.length))) > max) {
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
                CharSequence charSequence = fc7Var.z;
                if (charSequence != null) {
                    str = charSequence.toString();
                }
            }
            return z(i2, j2, str);
        }
        str = null;
        return z(i2, j2, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ue3 y0(String[] strArr, float[] fArr, ue3 ue3Var, boolean z) {
        if (strArr == null || fArr == null || strArr.length != fArr.length) {
            return null;
        }
        np3[] k0 = k0();
        if (k0.length == 0) {
            return null;
        }
        np3[] np3VarArr = new np3[fArr.length];
        float[] fArr2 = new float[k0.length];
        Object[] objArr = 0;
        for (int i2 = 0; i2 < fArr.length; i2++) {
            if (fArr[i2] >= 0.1f) {
                np3 i0 = i0(strArr[i2], ue3Var, z, false);
                np3VarArr[i2] = i0;
                if (i0 != null) {
                    for (int i3 = 0; i3 < k0.length; i3++) {
                        if (k0[i3] == np3VarArr[i2]) {
                            fArr2[i3] = fArr2[i3] + fArr[i2];
                        }
                    }
                }
            }
        }
        byte b2 = 1;
        int i4 = 0;
        for (int i5 = 1; i5 < k0.length; i5++) {
            if (fArr2[i5] > fArr2[i4]) {
                i4 = i5;
            }
        }
        if (fArr2[i4] == 0.0f) {
            return null;
        }
        np3 np3Var = k0[i4];
        StringBuilder sb = new StringBuilder();
        int length = fArr.length;
        Integer[] numArr = new Integer[length];
        for (int i6 = 0; i6 < length; i6++) {
            numArr[i6] = Integer.valueOf(i6);
        }
        Arrays.sort(numArr, new ap3(fArr, objArr == true ? 1 : 0));
        for (int i7 = 0; i7 < length; i7++) {
            int intValue = numArr[i7].intValue();
            if (fArr[intValue] >= 0.1f && np3VarArr[intValue] == np3Var) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(strArr[intValue]);
            }
        }
        String s = ue3Var.s();
        if (np3Var.c(s) && !K(sb.toString(), s)) {
            sb.append(',');
            sb.append(s);
        }
        return new ue3(np3Var, sb.toString(), (List) ue3Var.d, b2);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0090 -> B:28:0x0094). Please report as a decompilation issue!!! */
    public static lp3 z(int i2, long j2, CharSequence charSequence) {
        String str;
        String str2;
        pk7 u1;
        if (j2 != 0) {
            try {
                u1 = pk7.u1(i2);
                str = null;
            } catch (Throwable unused) {
                str = null;
            }
            if (j2 > 0) {
                TLRPC.User Z1 = u1.Z1(Long.valueOf(j2));
                if (Z1 != null) {
                    str = yx2.m(0, Z1.first_name, Z1.last_name);
                    String p = moc.p(Z1);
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
                TLRPC.UserFull a2 = u1.a2(j2);
                if (a2 != null) {
                    str2 = a2.about;
                }
                str2 = null;
            } else {
                long j3 = -j2;
                TLRPC.Chat M0 = u1.M0(Long.valueOf(j3));
                if (M0 != null) {
                    str = bf2.K(M0, false);
                    boolean isEmpty = TextUtils.isEmpty(str);
                    String str3 = M0.title;
                    if (isEmpty) {
                        str = str3;
                    } else if (!TextUtils.isEmpty(str3)) {
                        str = M0.title + " " + str;
                    }
                } else {
                    str = null;
                }
                TLRPC.ChatFull N0 = u1.N0(j3);
                if (N0 != null) {
                    str2 = N0.about;
                }
                str2 = null;
            }
        } else {
            str2 = null;
            str = null;
        }
        lp3 lp3Var = new lp3(H0(str), H0(str2), H0(charSequence != null ? charSequence.toString() : null));
        if (lp3Var.a()) {
            return null;
        }
        return lp3Var;
    }

    public static ue3 z0(String str, ue3 ue3Var) {
        np3 i0 = i0(str, ue3Var, false, false);
        if (i0 == null) {
            return null;
        }
        return new ue3((Object) i0, (Object) str, ue3Var.d, (byte) 1);
    }
}
