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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class DictationAsr {
    public static boolean c;
    public static int k;
    public static volatile dt3[] a = new dt3[0];
    public static volatile String[] b = new String[0];
    public static final String[][] d = {new String[]{"uz-Latn", "uz-Latin-Russian", "uz-Cyrl"}};
    public static final ExecutorService e = Executors.newSingleThreadExecutor();
    public static final ExecutorService f = Executors.newSingleThreadExecutor();
    public static final ExecutorService g = Executors.newSingleThreadExecutor();
    public static final ArrayList h = new ArrayList();
    public static final ConcurrentHashMap i = new ConcurrentHashMap();
    public static final Pattern j = Pattern.compile("(?is)```.*?```|`[^`]+`|\\b(?:https?://|www\\.|t\\.me/)\\S+|\\S+@\\S+\\.\\S+");

    public static void A() {
        for (dt3 dt3Var : k0()) {
            synchronized (dt3Var) {
                if (dt3Var.f != 0) {
                    if (dt3Var.j > 0) {
                        dt3Var.k.add(Long.valueOf(dt3Var.f));
                    } else {
                        nativeFree(dt3Var.f);
                    }
                    dt3Var.f = 0L;
                }
                u0(dt3Var);
                dt3Var.l = false;
            }
            synchronized (dt3Var.p) {
                dt3Var.p.clear();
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
        hu3.g(file2);
        cq7.g1().edit().remove("tinylid_etag").remove("tinylid_checked").remove("tinylid_lang").apply();
        DictationLid.e = false;
        DictationLid.a.execute(new vs3((byte) 1));
        SharedPreferences.Editor edit = cq7.g1().edit();
        for (String str : cq7.g1().getAll().keySet()) {
            if (str.startsWith("tinyasr_etag_") || str.startsWith("tinyasr_checked_") || str.startsWith("tinyasr_manual_") || str.startsWith("tinyasr_user_lang_")) {
                edit.remove(str);
            }
        }
        edit.apply();
        SharedPreferences.Editor edit2 = cq7.g1().edit();
        for (String str2 : cq7.g1().getAll().keySet()) {
            if (str2.startsWith("speech_doc_")) {
                edit2.remove(str2);
            }
        }
        edit2.apply();
        r0();
        rk4.b("Dictation: tinyasr: models, VAD, tinypar and tinylid deleted");
        v();
    }

    public static z63 A0(String str, z63 z63Var, boolean z) {
        dt3 i0 = i0(str, z63Var, z, true);
        if (i0 == null) {
            return null;
        }
        return new z63((Object) i0, (Object) str, z63Var.d, (byte) 5);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static z63 B(z63 z63Var, float[] fArr, String[] strArr) {
        byte b2;
        float[] fArr2;
        du3 n;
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
        List list = (List) z63Var.d;
        String d0 = d0(DictationLid.d, new z63(z63Var.b, z63Var.c, (list == null || list.isEmpty()) ? yt3.h(a.b) : (List) z63Var.d, (byte) 5));
        z63 z63Var2 = null;
        if (DictationLid.c != 0) {
            try {
                fArr2 = (float[]) DictationLid.a.submit(new mk3(bArr, iArr, d0, b2)).get();
            } catch (Exception unused2) {
            }
            n = DictationLid.n(0.6f, fArr2);
            if (n != null) {
                boolean z = n.c;
                String str = n.a;
                if (z) {
                    strArr[0] = str;
                    z63Var2 = A0(str, z63Var, true);
                } else if (!"other".equals(str) || n.b < 0.6f) {
                    z63Var2 = y0(DictationLid.d, fArr2, z63Var, true);
                }
            }
            if (z63Var2 == null || (n != null && !"nospeech".equals(n.a))) {
                z63Var = z63Var2;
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
            sb.append(z63Var == null ? z63Var : "unknown language");
            rk4.b(sb.toString());
            return z63Var;
        }
        fArr2 = null;
        n = DictationLid.n(0.6f, fArr2);
        if (n != null) {
        }
        if (z63Var2 == null) {
        }
        z63Var = z63Var2;
        StringBuilder sb2 = new StringBuilder("Dictation: tinylid: file, ");
        sb2.append(iArr[0]);
        sb2.append(" ms speech in ");
        sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
        sb2.append(" ms");
        sb2.append((iArr[0] < 5000 || fArr2 == null || TextUtils.isEmpty(d0)) ? "" : y50.i(" among ", d0));
        sb2.append(": ");
        sb2.append(n);
        sb2.append(" → ");
        sb2.append(z63Var == null ? z63Var : "unknown language");
        rk4.b(sb2.toString());
        return z63Var;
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

    public static z63 C(float[] fArr, String[] strArr, boolean[] zArr) {
        boolean z;
        String[] strArr2;
        z63 B;
        String str;
        if (strArr != null) {
            strArr[0] = null;
        }
        zArr[0] = false;
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        dt3[] k0 = k0();
        int length = k0.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                z = false;
                break;
            }
            dt3 dt3Var = k0[i2];
            if (N(dt3Var) && V(dt3Var)) {
                z = true;
                break;
            }
            i2++;
        }
        DictationLid.a(context, z, true);
        z63 w0 = w0(null);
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
        cq7.g1().edit().putBoolean("asr_auto", false).putString("asr_langs", str).apply();
    }

    public static File D() {
        return new File(a.b.getFilesDir(), "tinyasr");
    }

    public static void D0(boolean z) {
        cq7.g1().edit().putBoolean("asr_auto", z).apply();
    }

    public static void E(dt3 dt3Var, String str) {
        if (dt3Var != null) {
            if (N(dt3Var)) {
                if (str != null) {
                    f0(str);
                    v();
                    return;
                }
                return;
            }
            cq7.g1().edit().putBoolean("tinyasr_manual_" + dt3Var.a, true).apply();
            if (str != null) {
                synchronized (dt3Var.p) {
                    dt3Var.p.add(str);
                }
                if (dt3Var.m) {
                    v();
                    return;
                }
            }
            F(dt3Var, false);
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
        SharedPreferences.Editor putString = cq7.g1().edit().putString("asr_langs", sb.toString());
        if (sb.length() == 0) {
            putString.putBoolean("asr_auto", true);
        }
        putString.apply();
    }

    public static void F(dt3 dt3Var, boolean z) {
        long j2;
        if (dt3Var.m) {
            return;
        }
        byte b2 = 1;
        dt3Var.m = true;
        dt3Var.n = 0.0f;
        if (!new File(D(), "silero_vad.onnx").exists()) {
            TLRPC.TL_transcriptionModel f2 = hu3.f(hu3.a(), "silero-vad");
            if ((f2 != null ? f2.document.size : 0L) > 0) {
                TLRPC.TL_transcriptionModel f3 = hu3.f(hu3.a(), "silero-vad");
                j2 = f3 != null ? f3.document.size : 0L;
            } else {
                j2 = 2300000;
            }
            i.putIfAbsent("silero_vad.onnx", new long[]{0, j2});
            v();
        }
        if (!new File(D(), dt3Var.b()).exists()) {
            i.putIfAbsent(dt3Var.b(), new long[]{0, dt3Var.e});
            v();
        }
        v();
        H(z);
        f.execute(new ss3(z, dt3Var, b2));
    }

    public static void F0(String str, String str2) {
        cq7.g1().edit().putString("asr_variant_" + str, str2).apply();
    }

    public static int G(String str, TLRPC.TL_transcriptionModel tL_transcriptionModel, dt3 dt3Var, boolean z) {
        File file = new File(D(), str);
        if (tL_transcriptionModel == null && !file.exists()) {
            rk4.b("Dictation: tinyasr: " + str + " isn't on the server");
        }
        try {
            return hu3.c(tL_transcriptionModel, file, z, new cz2((Object) str, (Object) dt3Var, (Object) new long[]{0}, (byte) 7));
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
            g.execute(new ns3((byte) 0, z));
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

    public static void I(long j2, long j3, boolean[] zArr, StringBuilder sb, ArrayList arrayList, ct3 ct3Var, boolean[] zArr2) {
        String nativeFileNext;
        while (!zArr2[0] && (nativeFileNext = nativeFileNext(j2)) != null) {
            if (zArr[0]) {
                zArr[0] = false;
                rk4.b("Dictation: tinyasr: file, first words in " + (SystemClock.elapsedRealtime() - j3) + " ms");
            }
            try {
                t(sb, new JSONArray(nativeFileNext), arrayList, 0);
            } catch (Exception e2) {
                rk4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e2.getClass().getSimpleName());
            }
            o0(ct3Var, zArr2, sb.toString(), arrayList, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void I0(ArrayList arrayList, at3 at3Var, z63 z63Var, bt3 bt3Var, ct3 ct3Var, boolean[] zArr, boolean z) {
        long j2;
        long nativeFileNew;
        int i2;
        StringBuilder sb;
        ArrayList arrayList2;
        long j3;
        int i3;
        ct3 ct3Var2;
        boolean[] zArr2;
        Throwable th;
        ArrayList arrayList3 = arrayList;
        ct3 ct3Var3 = ct3Var;
        boolean[] zArr3 = zArr;
        if (z) {
            tb2.c(true);
        }
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
        dt3 dt3Var = (dt3) z63Var.b;
        long o = z ? o(dt3Var) : n(dt3Var);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (o == 0) {
            j2 = 0;
            nativeFileNew = 0;
        } else {
            j2 = 0;
            nativeFileNew = nativeFileNew(o, dt3Var.a((String) z63Var.c), P() ? 4 : 2);
        }
        if (nativeFileNew != j2 && bt3Var != null && !bt3Var.a()) {
            nativeFileSetContext(nativeFileNew, bt3Var.a, bt3Var.b, bt3Var.c, 0.0f);
        }
        long j4 = nativeFileNew;
        int i4 = 0;
        if (nativeFileNew == j2) {
            if (z) {
                tb2.c(false);
            }
            if (at3Var != null) {
                at3Var.close();
            }
            if (o != 0) {
                s0(dt3Var);
            }
            rk4.b("Dictation: tinyasr: can't transcribe");
            cn.g3(new bk3(zArr3, ct3Var3, (byte) 16));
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
                                    I(j3, elapsedRealtime, zArr4, sb3, arrayList5, ct3Var3, zArr3);
                                    i6 += 48000;
                                    ct3Var3 = ct3Var;
                                    zArr3 = zArr;
                                    i5 = i7;
                                    sb2 = sb3;
                                    arrayList4 = arrayList5;
                                    j4 = j3;
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (z) {
                                    }
                                    if (at3Var != null) {
                                    }
                                    nativeFileFree(j3);
                                    s0(dt3Var);
                                    throw th;
                                }
                            }
                        }
                        i5++;
                        arrayList3 = arrayList;
                        i4 = i2;
                        ct3Var3 = ct3Var;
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
                        tb2.c(false);
                    }
                    if (at3Var != null) {
                        at3Var.close();
                    }
                    nativeFileFree(j3);
                    s0(dt3Var);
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
        if (at3Var != null && !zArr[i2]) {
            float[] fArr2 = new float[48000];
            while (!zArr[i2]) {
                i3 = i2;
                try {
                    int c2 = at3Var.c(i3, 48000, fArr2);
                    if (c2 <= 0) {
                        break;
                    }
                    nativeFilePush(j3, fArr2, i3, c2);
                    I(j3, elapsedRealtime, zArr4, sb, arrayList2, ct3Var, zArr);
                    i2 = 0;
                } catch (Throwable th4) {
                    rk4.e("Dictation: tinyasr: stream read failed", th4);
                }
            }
        }
        i3 = 0;
        if (zArr[i3]) {
            ct3Var2 = ct3Var;
            zArr2 = zArr;
        } else {
            nativeFileFinish(j3);
            ct3Var2 = ct3Var;
            zArr2 = zArr;
            I(j3, elapsedRealtime, zArr4, sb, arrayList2, ct3Var2, zArr2);
        }
        rk4.b("Dictation: tinyasr: file " + z63Var + " in " + nativeFileLang(j3) + ", " + sb.length() + " chars in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        if (z) {
            tb2.c(false);
        }
        if (at3Var != null) {
            at3Var.close();
        }
        nativeFileFree(j3);
        s0(dt3Var);
        o0(ct3Var2, zArr2, sb.toString(), arrayList2, true);
    }

    public static boolean J(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            jSONArray = jSONArray2;
        }
        JSONObject optJSONObject = jSONArray != null ? jSONArray.optJSONObject(0) : null;
        return optJSONObject != null && optJSONObject.optBoolean("join");
    }

    public static dt3 J0(String str) {
        for (dt3 dt3Var : k0()) {
            if (dt3Var.c(str) && N(dt3Var)) {
                ArrayList a2 = hu3.a();
                if (hu3.i(hu3.f(a2, dt3Var.c), new File(D(), dt3Var.b())) || hu3.i(hu3.f(a2, "silero-vad"), new File(D(), "silero_vad.onnx")) || (X() && hu3.i(hu3.f(a2, "tinypar"), new File(D(), "tinypar.tpar")))) {
                    return dt3Var;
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
        for (dt3 dt3Var : k0()) {
            if (dt3Var.c(str) && O(dt3Var)) {
                synchronized (dt3Var.p) {
                    if (dt3Var.p.contains(str)) {
                        f2 = Math.max(f2, dt3Var.n);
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
        if (yuc.q(i2)) {
            cq7 w1 = cq7.w1(i2);
            String str = w1.r4.t0.f;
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
        return cq7.g1().getBoolean("asr_auto", true);
    }

    public static String M0(dt3 dt3Var, String str) {
        String u = u(str);
        if (u != null && !u.equals(str)) {
            for (String str2 : dt3Var.d(u)) {
                if (str2.equalsIgnoreCase(str)) {
                    return str2;
                }
            }
            str = u;
        }
        String[] d2 = dt3Var.d(str);
        if (d2.length == 0) {
            return str;
        }
        String string = cq7.g1().getString("asr_variant_" + str, null);
        int length = d2.length;
        for (int i2 = 0; i2 < length; i2++) {
            String str3 = d2[i2];
            if (str3.equalsIgnoreCase(string)) {
                return str3;
            }
        }
        return d2[0];
    }

    public static boolean N(dt3 dt3Var) {
        return dt3Var != null && new File(D(), dt3Var.b()).exists() && new File(D(), "silero_vad.onnx").exists();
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

    public static boolean O(dt3 dt3Var) {
        return dt3Var != null && dt3Var.m;
    }

    public static void O0(dt3 dt3Var, boolean z, et3 et3Var) {
        byte b2 = 1;
        if (dt3Var.f != 0) {
            et3Var.a(true);
            return;
        }
        if (!N(dt3Var) && !z && !hu3.b()) {
            et3Var.a(false);
            return;
        }
        dt3Var.o.add(et3Var);
        if (!N(dt3Var)) {
            F(dt3Var, false);
        } else {
            if (dt3Var.l) {
                return;
            }
            dt3Var.l = true;
            e.execute(new ys3(dt3Var, b2));
        }
    }

    public static boolean P() {
        return xwa.o() == 2;
    }

    public static boolean Q(String str) {
        String string = cq7.g1().getString("asr_langs", null);
        if (string != null) {
            return jz6.n(",", string, ",").contains("," + str + ",");
        }
        if (str != null) {
            dt3[] k0 = k0();
            int length = k0.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                dt3 dt3Var = k0[i2];
                if (!dt3Var.c(str) || !N(dt3Var)) {
                    i2++;
                } else if (cq7.g1().getBoolean("tinyasr_user_lang_".concat(str), false)) {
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

    public static boolean S(dt3 dt3Var) {
        return (dt3Var == null || dt3Var.f == 0) ? false : true;
    }

    public static boolean T(int i2) {
        if (yuc.h(i2).p()) {
            return cq7.g1().getBoolean("asr_local_premium", false);
        }
        return true;
    }

    public static boolean U(int i2) {
        return L(i2) && hu3.h();
    }

    public static boolean V(dt3 dt3Var) {
        if (dt3Var != null) {
            if (cq7.g1().getBoolean("tinyasr_manual_" + dt3Var.a, false)) {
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
                rk4.b("Dictation: tinyasr: isOgg=false read=" + read + " magic=" + String.format(Locale.US, "%02x%02x%02x%02x", Integer.valueOf(bArr[0] & 255), Integer.valueOf(bArr[1] & 255), Integer.valueOf(bArr[2] & 255), Integer.valueOf(bArr[3] & 255)));
                fileInputStream.close();
                return false;
            } finally {
            }
        } catch (IOException e2) {
            rk4.b("Dictation: tinyasr: isOgg io error: " + e2);
            return false;
        }
    }

    public static boolean X() {
        return cq7.g1().getBoolean("asr_paragraphs", true);
    }

    public static boolean Y() {
        boolean z = e41.a;
        return cq7.g1().getBoolean("asr_show_detected", false);
    }

    public static boolean Z() {
        return L(yuc.w0) && hu3.h();
    }

    public static boolean a0() {
        if (Z()) {
            return s() || hu3.b();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b0(String str, boolean[] zArr, hmc hmcVar, z63 z63Var, bt3 bt3Var) {
        byte b2;
        hqb hqbVar;
        hqb hqbVar2;
        File file;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            file = new File(str);
            try {
            } catch (Throwable th) {
                th = th;
                rk4.e("Dictation: tinyasr: openAudioStream failed", th);
                hqbVar = null;
                if (hqbVar != null) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            b2 = 0;
        }
        if (W(str)) {
            int[] iArr = new int[3];
            b2 = 0;
            long nativeDecodeOpen = nativeDecodeOpen(str, iArr);
            if (nativeDecodeOpen == 0) {
                rk4.b("Dictation: tinyasr: nativeDecodeOpen failed err=" + iArr[0] + " errno=" + iArr[1] + " len=" + file.length());
                hqbVar = null;
            } else {
                zs3 zs3Var = new zs3();
                zs3Var.a = nativeDecodeOpen;
                hqbVar = zs3Var;
            }
        } else {
            b2 = 0;
            long[] jArr = rqb.L;
            hqbVar = new hqb(new t7b(file.getAbsolutePath(), file, (byte) 1), 0L, 0L, null, null);
            if (!(hqbVar.b != null)) {
                hqbVar.close();
                hqbVar = null;
            }
            if (hqbVar == null) {
                rk4.b("Dictation: tinyasr: openAudio returned null (not ogg, exists=" + file.exists() + " canRead=" + file.canRead() + " len=" + file.length() + ")");
            }
        }
        if (hqbVar != null) {
            rk4.b("Dictation: tinyasr: can't decode " + str);
            cn.g3(new os3(zArr, hmcVar, b2));
            return;
        }
        int i2 = b2;
        ArrayList arrayList = new ArrayList();
        int[] iArr2 = {i2};
        try {
            boolean q0 = q0(hqbVar, arrayList, iArr2, 96000, zArr);
            if (zArr[i2]) {
                hqbVar.close();
                return;
            }
            if (iArr2[i2] == 0) {
                hqbVar.close();
                rk4.b("Dictation: tinyasr: empty audio " + str);
                cn.g3(new os3(zArr, hmcVar, (byte) 1));
                return;
            }
            rk4.b("Dictation: tinyasr: first " + (iArr2[0] / 16) + " ms decoded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            String[] strArr = new String[1];
            z63 B = B(z63Var, x(iArr2[0], arrayList), strArr);
            if (!zArr[0] && !q0 && strArr[0] == null && iArr2[0] < 480000) {
                q0 = q0(hqbVar, arrayList, iArr2, 480000, zArr);
                if (!zArr[0]) {
                    B = B(z63Var, x(iArr2[0], arrayList), strArr);
                }
            }
            if (!zArr[0] && !q0 && strArr[0] == null && iArr2[0] < 1440000) {
                q0 = q0(hqbVar, arrayList, iArr2, 1440000, zArr);
                if (!zArr[0]) {
                    B = B(z63Var, x(iArr2[0], arrayList), strArr);
                }
            }
            String G0 = (B == null && strArr[0] == null) ? G0() : null;
            if (G0 != null) {
                B = A0(G0, z63Var, true);
                rk4.b("Dictation: tinylid: file, unknown language: the only one picked → " + B);
            }
            z63 z63Var2 = B;
            if (zArr[0]) {
                hqbVar.close();
                return;
            }
            if (q0) {
                hqbVar.close();
                hqbVar2 = null;
            } else {
                hqbVar2 = hqbVar;
            }
            cn.g3(new ps3(zArr, hqbVar2, z63Var2, hmcVar, arrayList, bt3Var));
        } catch (Throwable th3) {
            rk4.e("Dictation: tinyasr: prefix decode failed", th3);
            hqbVar.close();
            cn.g3(new os3(zArr, hmcVar, (byte) 2));
        }
    }

    public static String[] c0() {
        if (!c) {
            r0();
        }
        return b;
    }

    public static String d0(String[] strArr, z63 z63Var) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (((List) z63Var.d) != null && M()) {
            linkedHashSet.addAll((List) z63Var.d);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && i0(str, z63Var, false, false) != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e0(dt3 dt3Var) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        File file = new File(D(), dt3Var.b());
        File file2 = new File(D(), "silero_vad.onnx");
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        try {
            long nativeLoad = nativeLoad(file.getAbsolutePath(), file2.getAbsolutePath(), null);
            if (nativeLoad == 0) {
                rk4.d("Dictation: tinyasr: " + dt3Var.a + " rejected (" + file.length() + " + " + file2.length() + " bytes)");
                file.delete();
                hu3.g(file);
                SharedPreferences.Editor edit = cq7.g1().edit();
                StringBuilder sb = new StringBuilder("tinyasr_checked_");
                sb.append(dt3Var.a);
                edit.remove(sb.toString()).apply();
                dt3Var.l = false;
                if (dt3Var.f == 0) {
                    cn.g3(new ss3(z, dt3Var, objArr4 == true ? 1 : 0));
                }
                v();
                return;
            }
            String[] nativeLangs = nativeLangs(nativeLoad);
            if (nativeLangs != null && nativeLangs.length > 0) {
                dt3Var.d = nativeLangs;
            }
            synchronized (dt3Var) {
                long j2 = dt3Var.f;
                dt3Var.f = nativeLoad;
                if (j2 != 0) {
                    if (dt3Var.j > 0) {
                        dt3Var.k.add(Long.valueOf(j2));
                    } else {
                        nativeFree(j2);
                    }
                }
                u0(dt3Var);
            }
            rk4.b("Dictation: tinyasr: " + dt3Var.a + " loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            cn.g3(new ss3(true, dt3Var, objArr3 == true ? 1 : 0));
        } catch (Throwable th) {
            rk4.e("Dictation: tinyasr: load failed", th);
            dt3Var.l = false;
            cn.g3(new ss3(objArr2 == true ? 1 : 0, dt3Var, objArr == true ? 1 : 0));
        }
    }

    public static void f0(String str) {
        if (str == null) {
            return;
        }
        cq7.g1().edit().putBoolean("tinyasr_user_lang_".concat(str), true).apply();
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

    public static dt3 i0(String str, z63 z63Var, boolean z, boolean z2) {
        List list;
        String u = u(str);
        if (z || M() || Q(u)) {
            List list2 = z ? null : (List) z63Var.d;
            dt3 dt3Var = (dt3) z63Var.b;
            if (dt3Var.c(u) && r(u, dt3Var, list2)) {
                return dt3Var;
            }
            boolean z3 = z || z2 || (list2 != null && list2.contains(u)) || (!M() && Q(u));
            for (dt3 dt3Var2 : k0()) {
                if (dt3Var2.c(u) && N(dt3Var2) && ((z3 || V(dt3Var2)) && r(u, dt3Var2, list2))) {
                    return dt3Var2;
                }
            }
            dt3 j0 = j0(u);
            if (j0 != null && (((list = (List) z63Var.d) != null && list.contains(u)) || (z2 && r(u, j0, list2)))) {
                return j0;
            }
        }
        return null;
    }

    public static dt3 j0(String str) {
        dt3 dt3Var = null;
        for (dt3 dt3Var2 : k0()) {
            if (dt3Var2.c(str) && (dt3Var == null || p0(dt3Var2, str) > p0(dt3Var, str))) {
                dt3Var = dt3Var2;
            }
        }
        return dt3Var;
    }

    public static dt3[] k0() {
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

    public static boolean m0(dt3 dt3Var) {
        return (dt3Var == null || dt3Var.f != 0 || N(dt3Var) || hu3.b()) ? false : true;
    }

    public static long n(dt3 dt3Var) {
        long j2;
        synchronized (dt3Var) {
            if (dt3Var.f != 0) {
                dt3Var.j++;
            }
            j2 = dt3Var.f;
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

    public static long o(dt3 dt3Var) {
        boolean z;
        long j2;
        if (!X() || !new File(D(), "tinypar.tpar").exists()) {
            return n(dt3Var);
        }
        synchronized (dt3Var.i) {
            synchronized (dt3Var) {
                try {
                    z = (dt3Var.g != 0 || dt3Var.h || dt3Var.f == 0) ? false : true;
                } finally {
                }
            }
            if (z) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    j2 = nativeLoad(new File(D(), dt3Var.b()).getAbsolutePath(), new File(D(), "silero_vad.onnx").getAbsolutePath(), new File(D(), "tinypar.tpar").getAbsolutePath());
                } catch (Throwable th) {
                    rk4.e("Dictation: tinyasr: load with tinypar failed", th);
                    j2 = 0;
                }
                synchronized (dt3Var) {
                    try {
                        if (j2 == 0) {
                            dt3Var.h = true;
                            rk4.d("Dictation: tinyasr: " + dt3Var.a + " with tinypar rejected: no paragraphs");
                        } else if (dt3Var.g == 0 && dt3Var.f != 0 && X()) {
                            dt3Var.g = j2;
                            rk4.b("Dictation: tinyasr: " + dt3Var.a + " with tinypar loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                        } else {
                            nativeFree(j2);
                        }
                    } finally {
                    }
                }
            }
            synchronized (dt3Var) {
                long j3 = dt3Var.g;
                if (j3 == 0) {
                    return n(dt3Var);
                }
                dt3Var.j++;
                return j3;
            }
        }
    }

    public static void o0(ct3 ct3Var, boolean[] zArr, String str, ArrayList arrayList, boolean z) {
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        cn.g3(new bo7((Object) zArr, (Object) ct3Var, (Object) str, (Object) iArr, z, (byte) 9));
    }

    public static void p(Runnable runnable) {
        h.add(runnable);
    }

    public static int p0(dt3 dt3Var, String str) {
        String[] d2 = dt3Var.d(str);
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

    public static void q(ArrayList arrayList, dt3[] dt3VarArr, String[] strArr, String[] strArr2, long j2) {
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
            if (((dt3) obj).a.equals(l0)) {
                return;
            }
        }
        for (dt3 dt3Var : dt3VarArr) {
            if (dt3Var.a.equals(l0)) {
                if (j2 > 0) {
                    dt3Var.e = j2;
                }
                dt3Var.c = strArr2;
                arrayList.add(dt3Var);
                return;
            }
        }
        arrayList.add(new dt3(l0, strArr3, strArr2, j2));
    }

    public static boolean q0(at3 at3Var, ArrayList arrayList, int[] iArr, int i2, boolean[] zArr) {
        int i3;
        while (!zArr[0] && (i3 = iArr[0]) < i2) {
            int min = Math.min(48000, i2 - i3);
            float[] fArr = new float[min];
            int i4 = 0;
            while (!zArr[0] && i4 < min) {
                int c2 = at3Var.c(i4, min - i4, fArr);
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

    public static boolean r(String str, dt3 dt3Var, List list) {
        if (list == null || "en".equals(str) || list.contains(str) || (!M() && Q(str))) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!"en".equals(str2) && dt3Var.c(str2)) {
                return false;
            }
        }
        return true;
    }

    public static synchronized void r0() {
        dt3 dt3Var;
        int i2;
        String[] strArr;
        synchronized (DictationAsr.class) {
            c = true;
            dt3[] dt3VarArr = a;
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
            ArrayList a2 = hu3.a();
            if (a2 != null) {
                int size = a2.size();
                int i5 = 0;
                while (i5 < size) {
                    int i6 = i5 + 1;
                    TLRPC.TL_transcriptionModel tL_transcriptionModel = (TLRPC.TL_transcriptionModel) a2.get(i5);
                    if (hu3.j(tL_transcriptionModel)) {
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
                        q(arrayList, dt3VarArr, strArr3, strArr2, tL_transcriptionModel.document.size);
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
                    z |= B0(((dt3) obj2).c, strArr5);
                }
                if (!z) {
                    q(arrayList, dt3VarArr, strArr5, strArr5, new File(D(), l0(strArr5) + ".tzf").length());
                }
                i8 = i9;
            }
            loop6: while (true) {
                int size5 = arrayList.size();
                int i11 = i3;
                while (i11 < size5) {
                    Object obj3 = arrayList.get(i11);
                    i11++;
                    dt3Var = (dt3) obj3;
                    String[] strArr6 = dt3Var.b;
                    int length2 = strArr6.length;
                    int i12 = i3;
                    int i13 = i12;
                    while (i12 < length2) {
                        String str = strArr6[i12];
                        int p0 = p0(dt3Var, str);
                        int size6 = arrayList.size();
                        int i14 = i3;
                        int i15 = i14;
                        while (i15 < size6) {
                            Object obj4 = arrayList.get(i15);
                            i15++;
                            dt3 dt3Var2 = (dt3) obj4;
                            if (dt3Var2 != dt3Var) {
                                i14 = Math.max(i14, p0(dt3Var2, str));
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
                        dt3 dt3Var3 = (dt3) obj5;
                        if (i13 == 0 && dt3Var3 != dt3Var) {
                            int length3 = dt3Var3.b.length;
                            String[] strArr7 = dt3Var.b;
                            if (length3 > strArr7.length) {
                                int length4 = strArr7.length;
                                boolean z2 = true;
                                for (int i17 = i3; i17 < length4; i17++) {
                                    String str2 = strArr7[i17];
                                    z2 &= p0(dt3Var3, str2) >= p0(dt3Var, str2);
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
                arrayList.remove(dt3Var);
                i3 = 0;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size8 = arrayList.size();
            int i18 = 0;
            while (i18 < size8) {
                Object obj6 = arrayList.get(i18);
                i18++;
                Collections.addAll(linkedHashSet, ((dt3) obj6).b);
            }
            a = (dt3[]) arrayList.toArray(new dt3[0]);
            b = (String[]) linkedHashSet.toArray(new String[0]);
        }
    }

    public static boolean s() {
        for (dt3 dt3Var : k0()) {
            if (N(dt3Var)) {
                return true;
            }
        }
        return false;
    }

    public static void s0(dt3 dt3Var) {
        synchronized (dt3Var) {
            int i2 = dt3Var.j - 1;
            dt3Var.j = i2;
            if (i2 > 0) {
                return;
            }
            ArrayList arrayList = dt3Var.k;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                nativeFree(((Long) obj).longValue());
            }
            dt3Var.k.clear();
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

    public static void u0(dt3 dt3Var) {
        long j2 = dt3Var.g;
        if (j2 != 0) {
            if (dt3Var.j > 0) {
                dt3Var.k.add(Long.valueOf(j2));
            } else {
                nativeFree(j2);
            }
            dt3Var.g = 0L;
        }
        dt3Var.h = false;
    }

    public static void v() {
        cn.g3(new vs3((byte) 0));
    }

    public static z63 v0(String str, ArrayList arrayList, ArrayList arrayList2) {
        dt3 j0 = j0(str);
        int i2 = 0;
        if (j0 != null) {
            int i3 = -1;
            for (dt3 dt3Var : k0()) {
                if (dt3Var.c(str)) {
                    int p0 = (N(dt3Var) ? 1 : 0) + (p0(dt3Var, str) * 1000);
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        String str2 = (String) obj;
                        if (!str.equals(str2) && dt3Var.c(str2)) {
                            p0 += 10;
                        }
                    }
                    if (p0 > i3) {
                        j0 = dt3Var;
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
        return new z63((Object) j0, (Object) sb.toString(), (Object) arrayList2, (byte) 5);
    }

    public static String w(String str, String str2, boolean z) {
        return str.isEmpty() ? str2 : str2.isEmpty() ? str : z ? str.concat(str2) : jz6.n(str, " ", str2);
    }

    public static z63 w0(ArrayList arrayList) {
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
        dt3[] k0 = k0();
        dt3 dt3Var = null;
        if (k0.length == 0) {
            hu3.k();
            return null;
        }
        int length = k0.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                break;
            }
            dt3 dt3Var2 = k0[i5];
            if (N(dt3Var2) && V(dt3Var2)) {
                dt3Var = dt3Var2;
                break;
            }
            i5++;
        }
        for (dt3 dt3Var3 : k0) {
            if (dt3Var == null && N(dt3Var3)) {
                dt3Var = dt3Var3;
            }
        }
        if (dt3Var == null) {
            dt3Var = k0[0];
        }
        return new z63((Object) dt3Var, (Object) TextUtils.join(",", dt3Var.b), (Object) arrayList2, (byte) 5);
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

    public static z63 x0(z63 z63Var, float[] fArr, String[] strArr) {
        z63 y0 = y0(strArr, fArr, z63Var, false);
        return (y0 == null || M() || ((String) y0.c).indexOf(44) < 0) ? y0 : new z63(y0.b, (Object) y0.o(), y0.d, (byte) 5);
    }

    public static bt3 y(int i2, long j2, qh7 qh7Var) {
        String str;
        int max;
        int max2;
        if (qh7Var != null) {
            TLRPC.Message message = qh7Var.k;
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
                CharSequence charSequence = qh7Var.z;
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
    public static z63 y0(String[] strArr, float[] fArr, z63 z63Var, boolean z) {
        if (strArr == null || fArr == null || strArr.length != fArr.length) {
            return null;
        }
        dt3[] k0 = k0();
        if (k0.length == 0) {
            return null;
        }
        dt3[] dt3VarArr = new dt3[fArr.length];
        float[] fArr2 = new float[k0.length];
        Object[] objArr = 0;
        for (int i2 = 0; i2 < fArr.length; i2++) {
            if (fArr[i2] >= 0.1f) {
                dt3 i0 = i0(strArr[i2], z63Var, z, false);
                dt3VarArr[i2] = i0;
                if (i0 != null) {
                    for (int i3 = 0; i3 < k0.length; i3++) {
                        if (k0[i3] == dt3VarArr[i2]) {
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
        dt3 dt3Var = k0[i4];
        StringBuilder sb = new StringBuilder();
        int length = fArr.length;
        Integer[] numArr = new Integer[length];
        for (int i6 = 0; i6 < length; i6++) {
            numArr[i6] = Integer.valueOf(i6);
        }
        Arrays.sort(numArr, new qs3(fArr, objArr == true ? 1 : 0));
        for (int i7 = 0; i7 < length; i7++) {
            int intValue = numArr[i7].intValue();
            if (fArr[intValue] >= 0.1f && dt3VarArr[intValue] == dt3Var) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(strArr[intValue]);
            }
        }
        String o = z63Var.o();
        if (dt3Var.c(o) && !K(sb.toString(), o)) {
            sb.append(',');
            sb.append(o);
        }
        return new z63((Object) dt3Var, (Object) sb.toString(), z63Var.d, (byte) 5);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0090 -> B:28:0x0094). Please report as a decompilation issue!!! */
    public static bt3 z(int i2, long j2, CharSequence charSequence) {
        String str;
        String str2;
        cq7 w1;
        if (j2 != 0) {
            try {
                w1 = cq7.w1(i2);
                str = null;
            } catch (Throwable unused) {
                str = null;
            }
            if (j2 > 0) {
                TLRPC.User b2 = w1.b2(Long.valueOf(j2));
                if (b2 != null) {
                    str = h03.m(0, b2.first_name, b2.last_name);
                    String p = lvc.p(b2);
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
                TLRPC.UserFull c2 = w1.c2(j2);
                if (c2 != null) {
                    str2 = c2.about;
                }
                str2 = null;
            } else {
                long j3 = -j2;
                TLRPC.Chat O0 = w1.O0(Long.valueOf(j3));
                if (O0 != null) {
                    str = fh2.K(O0, false);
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
                TLRPC.ChatFull P0 = w1.P0(j3);
                if (P0 != null) {
                    str2 = P0.about;
                }
                str2 = null;
            }
        } else {
            str2 = null;
            str = null;
        }
        bt3 bt3Var = new bt3(H0(str), H0(str2), H0(charSequence != null ? charSequence.toString() : null));
        if (bt3Var.a()) {
            return null;
        }
        return bt3Var;
    }

    public static z63 z0(String str, z63 z63Var) {
        dt3 i0 = i0(str, z63Var, false, false);
        if (i0 == null) {
            return null;
        }
        return new z63((Object) i0, (Object) str, z63Var.d, (byte) 5);
    }
}
