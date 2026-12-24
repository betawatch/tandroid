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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class DictationAsr {
    public static boolean c;
    public static int k;
    public static volatile ft3[] a = new ft3[0];
    public static volatile String[] b = new String[0];
    public static final String[][] d = {new String[]{"uz-Latn", "uz-Latin-Russian", "uz-Cyrl"}};
    public static final ExecutorService e = Executors.newSingleThreadExecutor();
    public static final ExecutorService f = Executors.newSingleThreadExecutor();
    public static final ExecutorService g = Executors.newSingleThreadExecutor();
    public static final ArrayList h = new ArrayList();
    public static final ConcurrentHashMap i = new ConcurrentHashMap();
    public static final Pattern j = Pattern.compile("(?is)```.*?```|`[^`]+`|\\b(?:https?://|www\\.|t\\.me/)\\S+|\\S+@\\S+\\.\\S+");

    public static void A() {
        for (ft3 ft3Var : k0()) {
            synchronized (ft3Var) {
                if (ft3Var.f != 0) {
                    if (ft3Var.j > 0) {
                        ft3Var.k.add(Long.valueOf(ft3Var.f));
                    } else {
                        nativeFree(ft3Var.f);
                    }
                    ft3Var.f = 0L;
                }
                u0(ft3Var);
                ft3Var.l = false;
            }
            synchronized (ft3Var.p) {
                ft3Var.p.clear();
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
        ju3.g(file2);
        pq7.f1().edit().remove("tinylid_etag").remove("tinylid_checked").remove("tinylid_lang").apply();
        DictationLid.e = false;
        DictationLid.a.execute(new xs3((byte) 1));
        SharedPreferences.Editor edit = pq7.f1().edit();
        for (String str : pq7.f1().getAll().keySet()) {
            if (str.startsWith("tinyasr_etag_") || str.startsWith("tinyasr_checked_") || str.startsWith("tinyasr_manual_") || str.startsWith("tinyasr_user_lang_")) {
                edit.remove(str);
            }
        }
        edit.apply();
        SharedPreferences.Editor edit2 = pq7.f1().edit();
        for (String str2 : pq7.f1().getAll().keySet()) {
            if (str2.startsWith("speech_doc_")) {
                edit2.remove(str2);
            }
        }
        edit2.apply();
        r0();
        tk4.b("Dictation: tinyasr: models, VAD, tinypar and tinylid deleted");
        v();
    }

    public static b73 A0(String str, b73 b73Var, boolean z) {
        ft3 i0 = i0(str, b73Var, z, true);
        if (i0 == null) {
            return null;
        }
        return new b73((Object) i0, (Object) str, b73Var.d, (byte) 5);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b73 B(b73 b73Var, float[] fArr, String[] strArr) {
        byte b2;
        float[] fArr2;
        fu3 n;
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
        List list = (List) b73Var.d;
        String d0 = d0(DictationLid.d, new b73(b73Var.b, b73Var.c, (list == null || list.isEmpty()) ? au3.h(a.b) : (List) b73Var.d, (byte) 5));
        b73 b73Var2 = null;
        if (DictationLid.c != 0) {
            try {
                fArr2 = (float[]) DictationLid.a.submit(new ok3(bArr, iArr, d0, b2)).get();
            } catch (Exception unused2) {
            }
            n = DictationLid.n(0.6f, fArr2);
            if (n != null) {
                boolean z = n.c;
                String str = n.a;
                if (z) {
                    strArr[0] = str;
                    b73Var2 = A0(str, b73Var, true);
                } else if (!"other".equals(str) || n.b < 0.6f) {
                    b73Var2 = y0(DictationLid.d, fArr2, b73Var, true);
                }
            }
            if (b73Var2 == null || (n != null && !"nospeech".equals(n.a))) {
                b73Var = b73Var2;
            }
            StringBuilder sb = new StringBuilder("Dictation: tinylid: file, ");
            sb.append(iArr[0]);
            sb.append(" ms speech in ");
            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            sb.append(" ms");
            sb.append((iArr[0] < 5000 || fArr2 == null || TextUtils.isEmpty(d0)) ? "" : y50.i(" among ", d0));
            sb.append(": ");
            sb.append(n);
            sb.append(" → ");
            sb.append(b73Var == null ? b73Var : "unknown language");
            tk4.b(sb.toString());
            return b73Var;
        }
        fArr2 = null;
        n = DictationLid.n(0.6f, fArr2);
        if (n != null) {
        }
        if (b73Var2 == null) {
        }
        b73Var = b73Var2;
        StringBuilder sb2 = new StringBuilder("Dictation: tinylid: file, ");
        sb2.append(iArr[0]);
        sb2.append(" ms speech in ");
        sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
        sb2.append(" ms");
        sb2.append((iArr[0] < 5000 || fArr2 == null || TextUtils.isEmpty(d0)) ? "" : y50.i(" among ", d0));
        sb2.append(": ");
        sb2.append(n);
        sb2.append(" → ");
        sb2.append(b73Var == null ? b73Var : "unknown language");
        tk4.b(sb2.toString());
        return b73Var;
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

    public static b73 C(float[] fArr, String[] strArr, boolean[] zArr) {
        boolean z;
        String[] strArr2;
        b73 B;
        String str;
        if (strArr != null) {
            strArr[0] = null;
        }
        zArr[0] = false;
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        ft3[] k0 = k0();
        int length = k0.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                z = false;
                break;
            }
            ft3 ft3Var = k0[i2];
            if (N(ft3Var) && V(ft3Var)) {
                z = true;
                break;
            }
            i2++;
        }
        DictationLid.a(context, z, true);
        b73 w0 = w0(null);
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
        pq7.f1().edit().putBoolean("asr_auto", false).putString("asr_langs", str).apply();
    }

    public static File D() {
        return new File(a.b.getFilesDir(), "tinyasr");
    }

    public static void D0(boolean z) {
        pq7.f1().edit().putBoolean("asr_auto", z).apply();
    }

    public static void E(ft3 ft3Var, String str) {
        if (ft3Var != null) {
            if (N(ft3Var)) {
                if (str != null) {
                    f0(str);
                    v();
                    return;
                }
                return;
            }
            pq7.f1().edit().putBoolean("tinyasr_manual_" + ft3Var.a, true).apply();
            if (str != null) {
                synchronized (ft3Var.p) {
                    ft3Var.p.add(str);
                }
                if (ft3Var.m) {
                    v();
                    return;
                }
            }
            F(ft3Var, false);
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
        SharedPreferences.Editor putString = pq7.f1().edit().putString("asr_langs", sb.toString());
        if (sb.length() == 0) {
            putString.putBoolean("asr_auto", true);
        }
        putString.apply();
    }

    public static void F(ft3 ft3Var, boolean z) {
        long j2;
        if (ft3Var.m) {
            return;
        }
        byte b2 = 1;
        ft3Var.m = true;
        ft3Var.n = 0.0f;
        if (!new File(D(), "silero_vad.onnx").exists()) {
            TLRPC.TL_transcriptionModel f2 = ju3.f(ju3.a(), "silero-vad");
            if ((f2 != null ? f2.document.size : 0L) > 0) {
                TLRPC.TL_transcriptionModel f3 = ju3.f(ju3.a(), "silero-vad");
                j2 = f3 != null ? f3.document.size : 0L;
            } else {
                j2 = 2300000;
            }
            i.putIfAbsent("silero_vad.onnx", new long[]{0, j2});
            v();
        }
        if (!new File(D(), ft3Var.b()).exists()) {
            i.putIfAbsent(ft3Var.b(), new long[]{0, ft3Var.e});
            v();
        }
        v();
        H(z);
        f.execute(new us3(z, ft3Var, b2));
    }

    public static void F0(String str, String str2) {
        pq7.f1().edit().putString("asr_variant_" + str, str2).apply();
    }

    public static int G(String str, TLRPC.TL_transcriptionModel tL_transcriptionModel, ft3 ft3Var, boolean z) {
        File file = new File(D(), str);
        if (tL_transcriptionModel == null && !file.exists()) {
            tk4.b("Dictation: tinyasr: " + str + " isn't on the server");
        }
        try {
            return ju3.c(tL_transcriptionModel, file, z, new ez2((Object) str, (Object) ft3Var, (Object) new long[]{0}, (byte) 7));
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
            g.execute(new ps3((byte) 0, z));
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

    public static void I(long j2, long j3, boolean[] zArr, StringBuilder sb, ArrayList arrayList, et3 et3Var, boolean[] zArr2) {
        String nativeFileNext;
        while (!zArr2[0] && (nativeFileNext = nativeFileNext(j2)) != null) {
            if (zArr[0]) {
                zArr[0] = false;
                tk4.b("Dictation: tinyasr: file, first words in " + (SystemClock.elapsedRealtime() - j3) + " ms");
            }
            try {
                t(sb, new JSONArray(nativeFileNext), arrayList, 0);
            } catch (Exception e2) {
                tk4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e2.getClass().getSimpleName());
            }
            o0(et3Var, zArr2, sb.toString(), arrayList, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void I0(ArrayList arrayList, ct3 ct3Var, b73 b73Var, dt3 dt3Var, et3 et3Var, boolean[] zArr, boolean z) {
        long j2;
        long nativeFileNew;
        int i2;
        StringBuilder sb;
        ArrayList arrayList2;
        long j3;
        int i3;
        et3 et3Var2;
        boolean[] zArr2;
        Throwable th;
        ArrayList arrayList3 = arrayList;
        et3 et3Var3 = et3Var;
        boolean[] zArr3 = zArr;
        if (z) {
            vb2.c(true);
        }
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
        ft3 ft3Var = (ft3) b73Var.b;
        long o = z ? o(ft3Var) : n(ft3Var);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (o == 0) {
            j2 = 0;
            nativeFileNew = 0;
        } else {
            j2 = 0;
            nativeFileNew = nativeFileNew(o, ft3Var.a((String) b73Var.c), P() ? 4 : 2);
        }
        if (nativeFileNew != j2 && dt3Var != null && !dt3Var.a()) {
            nativeFileSetContext(nativeFileNew, dt3Var.a, dt3Var.b, dt3Var.c, 0.0f);
        }
        long j4 = nativeFileNew;
        int i4 = 0;
        if (nativeFileNew == j2) {
            if (z) {
                vb2.c(false);
            }
            if (ct3Var != null) {
                ct3Var.close();
            }
            if (o != 0) {
                s0(ft3Var);
            }
            tk4.b("Dictation: tinyasr: can't transcribe");
            cn.g3(new dk3(zArr3, et3Var3, (byte) 16));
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
                                    I(j3, elapsedRealtime, zArr4, sb3, arrayList5, et3Var3, zArr3);
                                    i6 += 48000;
                                    et3Var3 = et3Var;
                                    zArr3 = zArr;
                                    i5 = i7;
                                    sb2 = sb3;
                                    arrayList4 = arrayList5;
                                    j4 = j3;
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (z) {
                                    }
                                    if (ct3Var != null) {
                                    }
                                    nativeFileFree(j3);
                                    s0(ft3Var);
                                    throw th;
                                }
                            }
                        }
                        i5++;
                        arrayList3 = arrayList;
                        i4 = i2;
                        et3Var3 = et3Var;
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
                        vb2.c(false);
                    }
                    if (ct3Var != null) {
                        ct3Var.close();
                    }
                    nativeFileFree(j3);
                    s0(ft3Var);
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
        if (ct3Var != null && !zArr[i2]) {
            float[] fArr2 = new float[48000];
            while (!zArr[i2]) {
                i3 = i2;
                try {
                    int c2 = ct3Var.c(i3, 48000, fArr2);
                    if (c2 <= 0) {
                        break;
                    }
                    nativeFilePush(j3, fArr2, i3, c2);
                    I(j3, elapsedRealtime, zArr4, sb, arrayList2, et3Var, zArr);
                    i2 = 0;
                } catch (Throwable th4) {
                    tk4.e("Dictation: tinyasr: stream read failed", th4);
                }
            }
        }
        i3 = 0;
        if (zArr[i3]) {
            et3Var2 = et3Var;
            zArr2 = zArr;
        } else {
            nativeFileFinish(j3);
            et3Var2 = et3Var;
            zArr2 = zArr;
            I(j3, elapsedRealtime, zArr4, sb, arrayList2, et3Var2, zArr2);
        }
        tk4.b("Dictation: tinyasr: file " + b73Var + " in " + nativeFileLang(j3) + ", " + sb.length() + " chars in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        if (z) {
            vb2.c(false);
        }
        if (ct3Var != null) {
            ct3Var.close();
        }
        nativeFileFree(j3);
        s0(ft3Var);
        o0(et3Var2, zArr2, sb.toString(), arrayList2, true);
    }

    public static boolean J(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            jSONArray = jSONArray2;
        }
        JSONObject optJSONObject = jSONArray != null ? jSONArray.optJSONObject(0) : null;
        return optJSONObject != null && optJSONObject.optBoolean("join");
    }

    public static ft3 J0(String str) {
        for (ft3 ft3Var : k0()) {
            if (ft3Var.c(str) && N(ft3Var)) {
                ArrayList a2 = ju3.a();
                if (ju3.i(ju3.f(a2, ft3Var.c), new File(D(), ft3Var.b())) || ju3.i(ju3.f(a2, "silero-vad"), new File(D(), "silero_vad.onnx")) || (X() && ju3.i(ju3.f(a2, "tinypar"), new File(D(), "tinypar.tpar")))) {
                    return ft3Var;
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
        for (ft3 ft3Var : k0()) {
            if (ft3Var.c(str) && O(ft3Var)) {
                synchronized (ft3Var.p) {
                    if (ft3Var.p.contains(str)) {
                        f2 = Math.max(f2, ft3Var.n);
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
        if (hwc.q(i2)) {
            pq7 v1 = pq7.v1(i2);
            String str = v1.r4.t0.f;
            if (str != null) {
                int hashCode = str.hashCode();
                if (hashCode != -1609594047) {
                    if (hashCode != -318452137) {
                        if (hashCode == 270940796) {
                            str.equals("disabled");
                        }
                    } else if (str.equals("premium")) {
                        z = v1.getUserConfig().p();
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
        return pq7.f1().getBoolean("asr_auto", true);
    }

    public static String M0(ft3 ft3Var, String str) {
        String u = u(str);
        if (u != null && !u.equals(str)) {
            for (String str2 : ft3Var.d(u)) {
                if (str2.equalsIgnoreCase(str)) {
                    return str2;
                }
            }
            str = u;
        }
        String[] d2 = ft3Var.d(str);
        if (d2.length == 0) {
            return str;
        }
        String string = pq7.f1().getString("asr_variant_" + str, null);
        int length = d2.length;
        for (int i2 = 0; i2 < length; i2++) {
            String str3 = d2[i2];
            if (str3.equalsIgnoreCase(string)) {
                return str3;
            }
        }
        return d2[0];
    }

    public static boolean N(ft3 ft3Var) {
        return ft3Var != null && new File(D(), ft3Var.b()).exists() && new File(D(), "silero_vad.onnx").exists();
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

    public static boolean O(ft3 ft3Var) {
        return ft3Var != null && ft3Var.m;
    }

    public static void O0(ft3 ft3Var, boolean z, gt3 gt3Var) {
        byte b2 = 1;
        if (ft3Var.f != 0) {
            gt3Var.a(true);
            return;
        }
        if (!N(ft3Var) && !z && !ju3.b()) {
            gt3Var.a(false);
            return;
        }
        ft3Var.o.add(gt3Var);
        if (!N(ft3Var)) {
            F(ft3Var, false);
        } else {
            if (ft3Var.l) {
                return;
            }
            ft3Var.l = true;
            e.execute(new at3(ft3Var, b2));
        }
    }

    public static boolean P() {
        return yxa.o() == 2;
    }

    public static boolean Q(String str) {
        String string = pq7.f1().getString("asr_langs", null);
        if (string != null) {
            return yz6.m(",", string, ",").contains("," + str + ",");
        }
        if (str != null) {
            ft3[] k0 = k0();
            int length = k0.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                ft3 ft3Var = k0[i2];
                if (!ft3Var.c(str) || !N(ft3Var)) {
                    i2++;
                } else if (pq7.f1().getBoolean("tinyasr_user_lang_".concat(str), false)) {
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

    public static boolean S(ft3 ft3Var) {
        return (ft3Var == null || ft3Var.f == 0) ? false : true;
    }

    public static boolean T(int i2) {
        if (hwc.h(i2).p()) {
            return pq7.f1().getBoolean("asr_local_premium", false);
        }
        return true;
    }

    public static boolean U(int i2) {
        return L(i2) && ju3.h();
    }

    public static boolean V(ft3 ft3Var) {
        if (ft3Var != null) {
            if (pq7.f1().getBoolean("tinyasr_manual_" + ft3Var.a, false)) {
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
                tk4.b("Dictation: tinyasr: isOgg=false read=" + read + " magic=" + String.format(Locale.US, "%02x%02x%02x%02x", Integer.valueOf(bArr[0] & 255), Integer.valueOf(bArr[1] & 255), Integer.valueOf(bArr[2] & 255), Integer.valueOf(bArr[3] & 255)));
                fileInputStream.close();
                return false;
            } finally {
            }
        } catch (IOException e2) {
            tk4.b("Dictation: tinyasr: isOgg io error: " + e2);
            return false;
        }
    }

    public static boolean X() {
        return pq7.f1().getBoolean("asr_paragraphs", true);
    }

    public static boolean Y() {
        boolean z = g41.a;
        return pq7.f1().getBoolean("asr_show_detected", false);
    }

    public static boolean Z() {
        return L(hwc.w0) && ju3.h();
    }

    public static boolean a0() {
        if (Z()) {
            return s() || ju3.b();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00e2  */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b0(String str, boolean[] zArr, pnc pncVar, b73 b73Var, dt3 dt3Var) {
        boolean z;
        int i2;
        grb grbVar;
        grb grbVar2;
        File file;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        byte b2 = 1;
        try {
            file = new File(str);
            z = W(str);
            try {
            } catch (Throwable th) {
                th = th;
                tk4.e("Dictation: tinyasr: openAudioStream failed", th);
                i2 = z;
                grbVar = null;
                if (grbVar != null) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            z = false;
        }
        if (z) {
            int[] iArr = new int[3];
            i2 = 0;
            i2 = 0;
            long nativeDecodeOpen = nativeDecodeOpen(str, iArr);
            if (nativeDecodeOpen == 0) {
                tk4.b("Dictation: tinyasr: nativeDecodeOpen failed err=" + iArr[0] + " errno=" + iArr[1] + " len=" + file.length());
                grbVar = null;
            } else {
                bt3 bt3Var = new bt3();
                bt3Var.a = nativeDecodeOpen;
                grbVar = bt3Var;
            }
        } else {
            i2 = 0;
            i2 = 0;
            long[] jArr = qrb.L;
            grbVar = new grb(new s8b(file.getAbsolutePath(), file, b2), 0L, 0L, null, null);
            if (!(grbVar.b != null)) {
                grbVar.close();
                grbVar = null;
            }
            if (grbVar == null) {
                tk4.b("Dictation: tinyasr: openAudio returned null (not ogg, exists=" + file.exists() + " canRead=" + file.canRead() + " len=" + file.length() + ")");
            }
        }
        if (grbVar != null) {
            tk4.b("Dictation: tinyasr: can't decode " + str);
            cn.g3(new qs3(zArr, pncVar, i2));
            return;
        }
        ArrayList arrayList = new ArrayList();
        int[] iArr2 = {i2};
        try {
            boolean q0 = q0(grbVar, arrayList, iArr2, 96000, zArr);
            if (zArr[i2]) {
                grbVar.close();
                return;
            }
            if (iArr2[i2] == 0) {
                grbVar.close();
                tk4.b("Dictation: tinyasr: empty audio " + str);
                cn.g3(new qs3(zArr, pncVar, b2));
                return;
            }
            tk4.b("Dictation: tinyasr: first " + (iArr2[0] / 16) + " ms decoded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            String[] strArr = new String[1];
            b73 B = B(b73Var, x(iArr2[0], arrayList), strArr);
            if (!zArr[0] && !q0 && strArr[0] == null && iArr2[0] < 480000) {
                q0 = q0(grbVar, arrayList, iArr2, 480000, zArr);
                if (!zArr[0]) {
                    B = B(b73Var, x(iArr2[0], arrayList), strArr);
                }
            }
            if (!zArr[0] && !q0 && strArr[0] == null && iArr2[0] < 1440000) {
                q0 = q0(grbVar, arrayList, iArr2, 1440000, zArr);
                if (!zArr[0]) {
                    B = B(b73Var, x(iArr2[0], arrayList), strArr);
                }
            }
            b73 b73Var2 = B;
            if (zArr[0]) {
                grbVar.close();
                return;
            }
            if (q0) {
                grbVar.close();
                grbVar2 = null;
            } else {
                grbVar2 = grbVar;
            }
            cn.g3(new rs3(zArr, grbVar2, b73Var2, pncVar, arrayList, dt3Var));
        } catch (Throwable th3) {
            tk4.e("Dictation: tinyasr: prefix decode failed", th3);
            grbVar.close();
            cn.g3(new qs3(zArr, pncVar, (byte) 2));
        }
    }

    public static String[] c0() {
        if (!c) {
            r0();
        }
        return b;
    }

    public static String d0(String[] strArr, b73 b73Var) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (((List) b73Var.d) != null && M()) {
            linkedHashSet.addAll((List) b73Var.d);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && i0(str, b73Var, false, false) != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e0(ft3 ft3Var) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        File file = new File(D(), ft3Var.b());
        File file2 = new File(D(), "silero_vad.onnx");
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        try {
            long nativeLoad = nativeLoad(file.getAbsolutePath(), file2.getAbsolutePath(), null);
            if (nativeLoad == 0) {
                tk4.d("Dictation: tinyasr: " + ft3Var.a + " rejected (" + file.length() + " + " + file2.length() + " bytes)");
                file.delete();
                ju3.g(file);
                SharedPreferences.Editor edit = pq7.f1().edit();
                StringBuilder sb = new StringBuilder("tinyasr_checked_");
                sb.append(ft3Var.a);
                edit.remove(sb.toString()).apply();
                ft3Var.l = false;
                if (ft3Var.f == 0) {
                    cn.g3(new us3(z, ft3Var, objArr4 == true ? 1 : 0));
                }
                v();
                return;
            }
            String[] nativeLangs = nativeLangs(nativeLoad);
            if (nativeLangs != null && nativeLangs.length > 0) {
                ft3Var.d = nativeLangs;
            }
            synchronized (ft3Var) {
                long j2 = ft3Var.f;
                ft3Var.f = nativeLoad;
                if (j2 != 0) {
                    if (ft3Var.j > 0) {
                        ft3Var.k.add(Long.valueOf(j2));
                    } else {
                        nativeFree(j2);
                    }
                }
                u0(ft3Var);
            }
            tk4.b("Dictation: tinyasr: " + ft3Var.a + " loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            cn.g3(new us3(true, ft3Var, objArr3 == true ? 1 : 0));
        } catch (Throwable th) {
            tk4.e("Dictation: tinyasr: load failed", th);
            ft3Var.l = false;
            cn.g3(new us3(objArr2 == true ? 1 : 0, ft3Var, objArr == true ? 1 : 0));
        }
    }

    public static void f0(String str) {
        if (str == null) {
            return;
        }
        pq7.f1().edit().putBoolean("tinyasr_user_lang_".concat(str), true).apply();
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

    public static ft3 i0(String str, b73 b73Var, boolean z, boolean z2) {
        List list;
        String u = u(str);
        if (z || M() || Q(u)) {
            List list2 = z ? null : (List) b73Var.d;
            ft3 ft3Var = (ft3) b73Var.b;
            if (ft3Var.c(u) && r(u, ft3Var, list2)) {
                return ft3Var;
            }
            boolean z3 = z || z2 || (list2 != null && list2.contains(u)) || (!M() && Q(u));
            for (ft3 ft3Var2 : k0()) {
                if (ft3Var2.c(u) && N(ft3Var2) && ((z3 || V(ft3Var2)) && r(u, ft3Var2, list2))) {
                    return ft3Var2;
                }
            }
            ft3 j0 = j0(u);
            if (j0 != null && (((list = (List) b73Var.d) != null && list.contains(u)) || (z2 && r(u, j0, list2)))) {
                return j0;
            }
        }
        return null;
    }

    public static ft3 j0(String str) {
        ft3 ft3Var = null;
        for (ft3 ft3Var2 : k0()) {
            if (ft3Var2.c(str) && (ft3Var == null || p0(ft3Var2, str) > p0(ft3Var, str))) {
                ft3Var = ft3Var2;
            }
        }
        return ft3Var;
    }

    public static ft3[] k0() {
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

    public static boolean m0(ft3 ft3Var) {
        return (ft3Var == null || ft3Var.f != 0 || N(ft3Var) || ju3.b()) ? false : true;
    }

    public static long n(ft3 ft3Var) {
        long j2;
        synchronized (ft3Var) {
            if (ft3Var.f != 0) {
                ft3Var.j++;
            }
            j2 = ft3Var.f;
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

    public static long o(ft3 ft3Var) {
        boolean z;
        long j2;
        if (!X() || !new File(D(), "tinypar.tpar").exists()) {
            return n(ft3Var);
        }
        synchronized (ft3Var.i) {
            synchronized (ft3Var) {
                try {
                    z = (ft3Var.g != 0 || ft3Var.h || ft3Var.f == 0) ? false : true;
                } finally {
                }
            }
            if (z) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    j2 = nativeLoad(new File(D(), ft3Var.b()).getAbsolutePath(), new File(D(), "silero_vad.onnx").getAbsolutePath(), new File(D(), "tinypar.tpar").getAbsolutePath());
                } catch (Throwable th) {
                    tk4.e("Dictation: tinyasr: load with tinypar failed", th);
                    j2 = 0;
                }
                synchronized (ft3Var) {
                    try {
                        if (j2 == 0) {
                            ft3Var.h = true;
                            tk4.d("Dictation: tinyasr: " + ft3Var.a + " with tinypar rejected: no paragraphs");
                        } else if (ft3Var.g == 0 && ft3Var.f != 0 && X()) {
                            ft3Var.g = j2;
                            tk4.b("Dictation: tinyasr: " + ft3Var.a + " with tinypar loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                        } else {
                            nativeFree(j2);
                        }
                    } finally {
                    }
                }
            }
            synchronized (ft3Var) {
                long j3 = ft3Var.g;
                if (j3 == 0) {
                    return n(ft3Var);
                }
                ft3Var.j++;
                return j3;
            }
        }
    }

    public static void o0(et3 et3Var, boolean[] zArr, String str, ArrayList arrayList, boolean z) {
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        cn.g3(new oo7((Object) zArr, (Object) et3Var, (Object) str, (Object) iArr, z, (byte) 9));
    }

    public static void p(Runnable runnable) {
        h.add(runnable);
    }

    public static int p0(ft3 ft3Var, String str) {
        String[] d2 = ft3Var.d(str);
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

    public static void q(ArrayList arrayList, ft3[] ft3VarArr, String[] strArr, String[] strArr2, long j2) {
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
            if (((ft3) obj).a.equals(l0)) {
                return;
            }
        }
        for (ft3 ft3Var : ft3VarArr) {
            if (ft3Var.a.equals(l0)) {
                if (j2 > 0) {
                    ft3Var.e = j2;
                }
                ft3Var.c = strArr2;
                arrayList.add(ft3Var);
                return;
            }
        }
        arrayList.add(new ft3(l0, strArr3, strArr2, j2));
    }

    public static boolean q0(ct3 ct3Var, ArrayList arrayList, int[] iArr, int i2, boolean[] zArr) {
        int i3;
        while (!zArr[0] && (i3 = iArr[0]) < i2) {
            int min = Math.min(48000, i2 - i3);
            float[] fArr = new float[min];
            int i4 = 0;
            while (!zArr[0] && i4 < min) {
                int c2 = ct3Var.c(i4, min - i4, fArr);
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

    public static boolean r(String str, ft3 ft3Var, List list) {
        if (list == null || "en".equals(str) || list.contains(str) || (!M() && Q(str))) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!"en".equals(str2) && ft3Var.c(str2)) {
                return false;
            }
        }
        return true;
    }

    public static synchronized void r0() {
        ft3 ft3Var;
        int i2;
        String[] strArr;
        synchronized (DictationAsr.class) {
            c = true;
            ft3[] ft3VarArr = a;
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
            ArrayList a2 = ju3.a();
            if (a2 != null) {
                int size = a2.size();
                int i5 = 0;
                while (i5 < size) {
                    int i6 = i5 + 1;
                    TLRPC.TL_transcriptionModel tL_transcriptionModel = (TLRPC.TL_transcriptionModel) a2.get(i5);
                    if (ju3.j(tL_transcriptionModel)) {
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
                        q(arrayList, ft3VarArr, strArr3, strArr2, tL_transcriptionModel.document.size);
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
                    z |= B0(((ft3) obj2).c, strArr5);
                }
                if (!z) {
                    q(arrayList, ft3VarArr, strArr5, strArr5, new File(D(), l0(strArr5) + ".tzf").length());
                }
                i8 = i9;
            }
            loop6: while (true) {
                int size5 = arrayList.size();
                int i11 = i3;
                while (i11 < size5) {
                    Object obj3 = arrayList.get(i11);
                    i11++;
                    ft3Var = (ft3) obj3;
                    String[] strArr6 = ft3Var.b;
                    int length2 = strArr6.length;
                    int i12 = i3;
                    int i13 = i12;
                    while (i12 < length2) {
                        String str = strArr6[i12];
                        int p0 = p0(ft3Var, str);
                        int size6 = arrayList.size();
                        int i14 = i3;
                        int i15 = i14;
                        while (i15 < size6) {
                            Object obj4 = arrayList.get(i15);
                            i15++;
                            ft3 ft3Var2 = (ft3) obj4;
                            if (ft3Var2 != ft3Var) {
                                i14 = Math.max(i14, p0(ft3Var2, str));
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
                        ft3 ft3Var3 = (ft3) obj5;
                        if (i13 == 0 && ft3Var3 != ft3Var) {
                            int length3 = ft3Var3.b.length;
                            String[] strArr7 = ft3Var.b;
                            if (length3 > strArr7.length) {
                                int length4 = strArr7.length;
                                boolean z2 = true;
                                for (int i17 = i3; i17 < length4; i17++) {
                                    String str2 = strArr7[i17];
                                    z2 &= p0(ft3Var3, str2) >= p0(ft3Var, str2);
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
                arrayList.remove(ft3Var);
                i3 = 0;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size8 = arrayList.size();
            int i18 = 0;
            while (i18 < size8) {
                Object obj6 = arrayList.get(i18);
                i18++;
                Collections.addAll(linkedHashSet, ((ft3) obj6).b);
            }
            a = (ft3[]) arrayList.toArray(new ft3[0]);
            b = (String[]) linkedHashSet.toArray(new String[0]);
        }
    }

    public static boolean s() {
        for (ft3 ft3Var : k0()) {
            if (N(ft3Var)) {
                return true;
            }
        }
        return false;
    }

    public static void s0(ft3 ft3Var) {
        synchronized (ft3Var) {
            int i2 = ft3Var.j - 1;
            ft3Var.j = i2;
            if (i2 > 0) {
                return;
            }
            ArrayList arrayList = ft3Var.k;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                nativeFree(((Long) obj).longValue());
            }
            ft3Var.k.clear();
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

    public static void u0(ft3 ft3Var) {
        long j2 = ft3Var.g;
        if (j2 != 0) {
            if (ft3Var.j > 0) {
                ft3Var.k.add(Long.valueOf(j2));
            } else {
                nativeFree(j2);
            }
            ft3Var.g = 0L;
        }
        ft3Var.h = false;
    }

    public static void v() {
        cn.g3(new xs3((byte) 0));
    }

    public static b73 v0(String str, ArrayList arrayList, ArrayList arrayList2) {
        ft3 j0 = j0(str);
        int i2 = 0;
        if (j0 != null) {
            int i3 = -1;
            for (ft3 ft3Var : k0()) {
                if (ft3Var.c(str)) {
                    int p0 = (N(ft3Var) ? 1 : 0) + (p0(ft3Var, str) * 1000);
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        String str2 = (String) obj;
                        if (!str.equals(str2) && ft3Var.c(str2)) {
                            p0 += 10;
                        }
                    }
                    if (p0 > i3) {
                        j0 = ft3Var;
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
        return new b73((Object) j0, (Object) sb.toString(), (Object) arrayList2, (byte) 5);
    }

    public static String w(String str, String str2, boolean z) {
        return str.isEmpty() ? str2 : str2.isEmpty() ? str : z ? str.concat(str2) : yz6.m(str, " ", str2);
    }

    public static b73 w0(ArrayList arrayList) {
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
        ft3[] k0 = k0();
        ft3 ft3Var = null;
        if (k0.length == 0) {
            ju3.k();
            return null;
        }
        int length = k0.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                break;
            }
            ft3 ft3Var2 = k0[i5];
            if (N(ft3Var2) && V(ft3Var2)) {
                ft3Var = ft3Var2;
                break;
            }
            i5++;
        }
        for (ft3 ft3Var3 : k0) {
            if (ft3Var == null && N(ft3Var3)) {
                ft3Var = ft3Var3;
            }
        }
        if (ft3Var == null) {
            ft3Var = k0[0];
        }
        return new b73((Object) ft3Var, (Object) TextUtils.join(",", ft3Var.b), (Object) arrayList2, (byte) 5);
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

    public static b73 x0(b73 b73Var, float[] fArr, String[] strArr) {
        b73 y0 = y0(strArr, fArr, b73Var, false);
        return (y0 == null || M() || ((String) y0.c).indexOf(44) < 0) ? y0 : new b73(y0.b, (Object) y0.o(), y0.d, (byte) 5);
    }

    public static dt3 y(int i2, long j2, fi7 fi7Var) {
        String str;
        int max;
        int max2;
        if (fi7Var != null) {
            TLRPC.Message message = fi7Var.k;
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
                CharSequence charSequence = fi7Var.z;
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
    public static b73 y0(String[] strArr, float[] fArr, b73 b73Var, boolean z) {
        if (strArr == null || fArr == null || strArr.length != fArr.length) {
            return null;
        }
        ft3[] k0 = k0();
        if (k0.length == 0) {
            return null;
        }
        ft3[] ft3VarArr = new ft3[fArr.length];
        float[] fArr2 = new float[k0.length];
        Object[] objArr = 0;
        for (int i2 = 0; i2 < fArr.length; i2++) {
            if (fArr[i2] >= 0.1f) {
                ft3 i0 = i0(strArr[i2], b73Var, z, false);
                ft3VarArr[i2] = i0;
                if (i0 != null) {
                    for (int i3 = 0; i3 < k0.length; i3++) {
                        if (k0[i3] == ft3VarArr[i2]) {
                            fArr2[i3] = fArr2[i3] + fArr[i2];
                        }
                    }
                }
            }
        }
        int i4 = 0;
        for (int i5 = 1; i5 < k0.length; i5++) {
            if (fArr2[i5] > fArr2[i4]) {
                i4 = i5;
            }
        }
        if (fArr2[i4] == 0.0f) {
            return null;
        }
        ft3 ft3Var = k0[i4];
        StringBuilder sb = new StringBuilder();
        int length = fArr.length;
        Integer[] numArr = new Integer[length];
        for (int i6 = 0; i6 < length; i6++) {
            numArr[i6] = Integer.valueOf(i6);
        }
        Arrays.sort(numArr, new ss3(fArr, objArr == true ? 1 : 0));
        for (int i7 = 0; i7 < length; i7++) {
            int intValue = numArr[i7].intValue();
            if (fArr[intValue] >= 0.1f && ft3VarArr[intValue] == ft3Var) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(strArr[intValue]);
            }
        }
        String o = b73Var.o();
        if (ft3Var.c(o) && !K(sb.toString(), o)) {
            sb.append(',');
            sb.append(o);
        }
        return new b73((Object) ft3Var, (Object) sb.toString(), b73Var.d, (byte) 5);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0090 -> B:28:0x0094). Please report as a decompilation issue!!! */
    public static dt3 z(int i2, long j2, CharSequence charSequence) {
        String str;
        String str2;
        pq7 v1;
        if (j2 != 0) {
            try {
                v1 = pq7.v1(i2);
                str = null;
            } catch (Throwable unused) {
                str = null;
            }
            if (j2 > 0) {
                TLRPC.User a2 = v1.a2(Long.valueOf(j2));
                if (a2 != null) {
                    str = j03.m(0, a2.first_name, a2.last_name);
                    String p = uwc.p(a2);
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
                TLRPC.UserFull b2 = v1.b2(j2);
                if (b2 != null) {
                    str2 = b2.about;
                }
                str2 = null;
            } else {
                long j3 = -j2;
                TLRPC.Chat N0 = v1.N0(Long.valueOf(j3));
                if (N0 != null) {
                    str = hh2.K(N0, false);
                    boolean isEmpty = TextUtils.isEmpty(str);
                    String str3 = N0.title;
                    if (isEmpty) {
                        str = str3;
                    } else if (!TextUtils.isEmpty(str3)) {
                        str = N0.title + " " + str;
                    }
                } else {
                    str = null;
                }
                TLRPC.ChatFull O0 = v1.O0(j3);
                if (O0 != null) {
                    str2 = O0.about;
                }
                str2 = null;
            }
        } else {
            str2 = null;
            str = null;
        }
        dt3 dt3Var = new dt3(H0(str), H0(str2), H0(charSequence != null ? charSequence.toString() : null));
        if (dt3Var.a()) {
            return null;
        }
        return dt3Var;
    }

    public static b73 z0(String str, b73 b73Var) {
        ft3 i0 = i0(str, b73Var, false, false);
        if (i0 == null) {
            return null;
        }
        return new b73((Object) i0, (Object) str, b73Var.d, (byte) 5);
    }
}
