package org.telegram.ui.Dictation;

import android.content.Context;
import android.os.SystemClock;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class DictationLid {
    public static volatile long c;
    public static volatile String[] d;
    public static boolean e;
    public static volatile boolean f;
    public static volatile boolean g;
    public static volatile boolean h;
    public static long j;
    public static long k;
    public static long l;
    public static final ExecutorService a = Executors.newSingleThreadExecutor(new g40((byte) 2));
    public static final ExecutorService b = Executors.newSingleThreadExecutor();
    public static final Object i = new Object();
    public static final int[] m = {1000, 2000, 5000, 10000, 20000};

    public static void a(Context context, boolean z, boolean z2) {
        Context applicationContext = context.getApplicationContext();
        File file = new File(applicationContext.getFilesDir(), "tinylid.bin");
        byte b2 = 0;
        byte b3 = 1;
        boolean z3 = System.currentTimeMillis() - mj7.e1().getLong("tinylid_checked", 0L) > 3600000;
        if (z2 && file.exists() && !e) {
            File file2 = new File(applicationContext.getApplicationContext().getFilesDir(), "tinylid.bin");
            if (file2.exists()) {
                e = true;
                g = true;
                a.execute(new gq3(file2, b3));
            }
        }
        if (file.exists() || z || oq3.b()) {
            boolean i2 = oq3.i(oq3.f(oq3.a(), "tinylid"), file);
            if (!file.exists() || z3 || i2) {
                boolean z4 = i2 && a.r();
                if (f) {
                    return;
                }
                f = true;
                h = z4;
                File file3 = new File(applicationContext.getFilesDir(), "tinylid.bin");
                if (!file3.exists()) {
                    TLRPC.TL_transcriptionModel f2 = oq3.f(oq3.a(), "tinylid");
                    DictationAsr.i.putIfAbsent("tinylid.bin", new long[]{0, Math.max(f2 != null ? f2.document.size : 0L, 4400000L)});
                    DictationAsr.p();
                }
                b.execute(new gq3(file3, b2));
            }
        }
    }

    public static void b() {
        mj7.e1().edit().remove("tinylid_lang").apply();
    }

    public static /* synthetic */ void c() {
        long j2 = c;
        c = 0L;
        if (j2 != 0) {
            nativeFree(j2);
        }
    }

    public static /* synthetic */ void d(int i2, jq3 jq3Var, String str, byte[] bArr) {
        long j2 = c;
        if (j2 == 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        byte[] k2 = k(j2, bArr, false);
        int min = Math.min(k2.length, 960000);
        int i3 = min / 32;
        if (i3 < i2) {
            bm.f3(new f33((Object) jq3Var, i3, (byte) 3));
            return;
        }
        float[] fArr = new float[d.length];
        boolean nativePredict = nativePredict(j2, k2, 0, min, false, false, fArr);
        if (nativePredict && str != null && !str.isEmpty()) {
            nativeRestrict(j2, fArr, str);
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        cg4.b("Dictation: tinylid: " + i3 + " ms of speech heard in " + elapsedRealtime2 + " ms");
        bm.f3(new hq3(jq3Var, nativePredict, fArr, elapsedRealtime2, i3));
    }

    public static /* synthetic */ float[] e(byte[] bArr, int[] iArr, String str) {
        long j2 = c;
        if (j2 == 0) {
            return null;
        }
        byte[] k2 = k(j2, bArr, true);
        int min = Math.min(k2.length, 960000);
        int i2 = min / 32;
        iArr[0] = i2;
        if (i2 < 500) {
            return null;
        }
        float[] fArr = new float[d.length];
        if (!nativePredict(j2, k2, 0, min, false, true, fArr)) {
            return null;
        }
        if (iArr[0] < 5000 && str != null && !str.isEmpty()) {
            nativeRestrict(j2, fArr, str);
        }
        return fArr;
    }

    public static /* synthetic */ Integer f(int i2, float[] fArr) {
        long j2 = c;
        return Integer.valueOf((j2 == 0 || !m(j2)) ? -1 : nativeSpeechMs(j2, fArr, 0, i2, true));
    }

    public static void g(File file) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                int length = (int) file.length();
                byte[] bArr = new byte[length];
                int i2 = 0;
                while (i2 < length) {
                    int read = fileInputStream.read(bArr, i2, length - i2);
                    if (read <= 0) {
                        break;
                    } else {
                        i2 += read;
                    }
                }
                long nativeLoad = nativeLoad(bArr);
                if (nativeLoad == 0) {
                    cg4.d("Dictation: tinylid: model rejected (" + file.length() + " bytes)");
                } else {
                    long j2 = c;
                    d = nativeLanguages(nativeLoad);
                    c = nativeLoad;
                    if (j2 != 0) {
                        nativeFree(j2);
                    }
                    cg4.b("Dictation: tinylid: loaded " + d.length + " classes in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                }
                fileInputStream.close();
            } finally {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public static void h() {
        Object obj = i;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    public static float i(int i2) {
        if (i2 < 1000) {
            return 2.0f;
        }
        if (i2 < 2000) {
            return 0.85f;
        }
        if (i2 < 5000) {
            return 0.75f;
        }
        return i2 < 10000 ? 0.6f : 0.5f;
    }

    public static void j(int i2, jq3 jq3Var, String str, byte[] bArr) {
        if (c == 0) {
            return;
        }
        a.execute(new nv6((Object) bArr, i2, (Object) jq3Var, (Object) str, (byte) 22));
    }

    public static byte[] k(long j2, byte[] bArr, boolean z) {
        byte[] bArr2;
        byte[] bArr3;
        if (j2 == 0 || !m(j2)) {
            bArr2 = bArr;
            bArr3 = null;
        } else {
            bArr2 = bArr;
            bArr3 = nativeSpeech(j2, bArr2, 0, bArr.length, z);
        }
        if (bArr3 != null) {
            return bArr3;
        }
        byte[] l2 = l(bArr2, -55.0f);
        if (l2.length < 16000 && bArr2.length >= 64000) {
            byte[] l3 = l(bArr2, -65.0f);
            if (l3.length > l2.length) {
                return l3;
            }
        }
        return l2;
    }

    public static byte[] l(byte[] bArr, float f2) {
        int i2;
        int length = bArr.length / 960;
        if (length == 0) {
            return new byte[0];
        }
        float[] fArr = new float[length];
        int i3 = 0;
        while (i3 < length) {
            int i4 = i3 * 960;
            double d2 = 0.0d;
            while (true) {
                i2 = i3 + 1;
                if (i4 < i2 * 960) {
                    float f3 = ((short) ((bArr[i4] & 255) | (bArr[i4 + 1] << 8))) / 32768.0f;
                    d2 += f3 * f3;
                    i4 += 2;
                }
            }
            fArr[i3] = (float) (Math.log10((d2 / 480.0d) + 1.0E-12d) * 10.0d);
            i3 = i2;
        }
        float[] fArr2 = (float[]) fArr.clone();
        Arrays.sort(fArr2);
        float max = Math.max(fArr2[(int) (length * 0.1f)] + 12.0f, f2);
        boolean[] zArr = new boolean[length];
        for (int i5 = 0; i5 < length; i5++) {
            if (fArr[i5] > max) {
                for (int max2 = Math.max(0, i5 - 7); max2 <= Math.min(length - 1, i5 + 7); max2++) {
                    zArr[max2] = true;
                }
            }
        }
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            if (zArr[i7]) {
                i6++;
            }
        }
        byte[] bArr2 = new byte[i6 * 960];
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            if (zArr[i9]) {
                System.arraycopy(bArr, i9 * 960, bArr2, i8, 960);
                i8 += 960;
            }
        }
        return bArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
    
        if (nativeSetVad(r11, r8) == false) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m(long j2) {
        FileInputStream fileInputStream;
        boolean z = true;
        if (j2 == j) {
            return true;
        }
        jp3[] jp3VarArr = DictationAsr.a;
        File file = new File(DictationAsr.u(), "silero_vad.onnx");
        long lastModified = file.lastModified() ^ file.length();
        boolean z2 = false;
        if (!file.exists() || (j2 == k && lastModified == l)) {
            return false;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th) {
            th = th;
            cg4.e("Dictation: tinylid: can't read Silero VAD", th);
            z = z2;
            if (z) {
            }
            StringBuilder sb = new StringBuilder("Dictation: tinylid: Silero VAD ");
            sb.append(z ? "set" : "rejected");
            sb.append(" in ");
            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            qs9.r(" ms", sb);
            return z;
        }
        try {
            int length = (int) file.length();
            byte[] bArr = new byte[length];
            int i2 = 0;
            while (i2 < length) {
                int read = fileInputStream.read(bArr, i2, length - i2);
                if (read <= 0) {
                    break;
                }
                i2 += read;
            }
            if (i2 == length) {
            }
            z = false;
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th = th2;
                z2 = z;
                cg4.e("Dictation: tinylid: can't read Silero VAD", th);
                z = z2;
                if (z) {
                }
                StringBuilder sb2 = new StringBuilder("Dictation: tinylid: Silero VAD ");
                sb2.append(z ? "set" : "rejected");
                sb2.append(" in ");
                sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                qs9.r(" ms", sb2);
                return z;
            }
            if (z) {
                j = j2;
            } else {
                k = j2;
                l = lastModified;
            }
            StringBuilder sb22 = new StringBuilder("Dictation: tinylid: Silero VAD ");
            sb22.append(z ? "set" : "rejected");
            sb22.append(" in ");
            sb22.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            qs9.r(" ms", sb22);
            return z;
        } finally {
        }
    }

    public static kq3 n(float f2, float[] fArr) {
        String[] strArr = d;
        if (fArr == null || strArr == null || strArr.length != fArr.length) {
            return null;
        }
        boolean z = false;
        int i2 = 0;
        for (int i3 = 1; i3 < fArr.length; i3++) {
            if (fArr[i3] > fArr[i2]) {
                i2 = i3;
            }
        }
        String str = strArr[i2];
        boolean z2 = ("other".equals(str) || "nospeech".equals(str)) ? false : true;
        float f3 = fArr[i2];
        if (z2 && f3 >= f2) {
            z = true;
        }
        return new kq3(str, f3, z);
    }

    private static native void nativeFree(long j2);

    private static native String[] nativeLanguages(long j2);

    private static native long nativeLoad(byte[] bArr);

    private static native boolean nativePredict(long j2, byte[] bArr, int i2, int i3, boolean z, boolean z2, float[] fArr);

    private static native boolean nativeRestrict(long j2, float[] fArr, String str);

    private static native boolean nativeSetVad(long j2, byte[] bArr);

    private static native byte[] nativeSpeech(long j2, byte[] bArr, int i2, int i3, boolean z);

    private static native int nativeSpeechMs(long j2, float[] fArr, int i2, int i3, boolean z);
}
