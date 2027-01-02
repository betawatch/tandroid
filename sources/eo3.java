// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPInputStream;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Dictation.DictationAsr;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class eo3 {
    public static ArrayList a;
    public static long b;
    public static CountDownLatch c;
    public static long d;
    public static final za4 e = new za4("CLOSED", (byte) 2);

    public static synchronized ArrayList a() {
        c2d c2dVar;
        synchronized (eo3.class) {
            if (a == null) {
                String string = rd7.g1().getString("speech_models", null);
                if (string == null) {
                    return null;
                }
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                    int readInt32 = serializedData.readInt32(true);
                    ArrayList arrayList = new ArrayList(readInt32);
                    for (int i = 0; i < readInt32; i++) {
                        int readInt322 = serializedData.readInt32(true);
                        if (12676885 != readInt322) {
                            int i2 = c2d.a;
                            c2dVar = null;
                        } else {
                            c2dVar = new c2d();
                        }
                        arrayList.add((c2d) TLObject.TLdeserialize("transcriptionModel", c2dVar, (InputSerializedData) serializedData, readInt322, true));
                    }
                    serializedData.cleanup();
                    a = arrayList;
                } catch (Throwable th) {
                    xc4.e("Dictation: speech models: cached list unreadable", th);
                    rd7.g1().edit().remove("speech_models").apply();
                }
            }
            return a;
        }
    }

    public static boolean b() {
        cr3 q = cr3.q(yhf.k());
        int e2 = a.e();
        br3 p = e2 == 1 ? q.p() : e2 == 2 ? q.o() : q.n();
        return p != null && p.g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x00e2, code lost:
    
        xc4.b("Dictation: speech models: " + r17 + " download stalled");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int c(c2d c2dVar, File file, boolean z, do3 do3Var) {
        int i;
        int i2;
        ce7 ce7Var;
        File file2;
        BufferedInputStream bufferedInputStream;
        int i3 = 0;
        if (c2dVar != null) {
            dsb dsbVar = c2dVar.document;
            String str = "speech_doc_" + file.getName();
            if (file.exists()) {
                if (rd7.g1().getLong(str, 0L) != dsbVar.id) {
                    if (!z && (!a.o() || !cr3.q(yhf.k()).p().g)) {
                        xc4.b("Dictation: speech models: " + file.getName() + " has an update, not on Wi-Fi / auto-download");
                        return 0;
                    }
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int k = yhf.k();
            sc4 I = sc4.I(k);
            File M = sc4.M(dsbVar, null, true, true);
            if (M.exists()) {
                i2 = 0;
                file2 = M;
                i = -1;
            } else {
                String t = sc4.t(null, dsbVar);
                CountDownLatch countDownLatch = new CountDownLatch(1);
                File[] fileArr = new File[1];
                long[] jArr = {SystemClock.elapsedRealtime()};
                co3 co3Var = new co3(t, jArr, do3Var, fileArr, M, countDownLatch);
                int[] iArr = {jq7.Z1, jq7.a2, jq7.b2};
                i = -1;
                pm.h3(new h87(k, (Object) iArr, (Object) co3Var, (Object) I, (Object) dsbVar, (byte) 13));
                while (true) {
                    try {
                        try {
                            i2 = i3;
                        } catch (InterruptedException unused) {
                            i2 = i3;
                        }
                        try {
                            if (countDownLatch.await(10L, TimeUnit.SECONDS)) {
                                break;
                            }
                            if (SystemClock.elapsedRealtime() - jArr[i2] > 120000) {
                                break;
                            }
                            i3 = i2;
                        } catch (InterruptedException unused2) {
                            ce7Var = new ce7(k, (Object) iArr, (Object) co3Var, (byte) 21);
                            pm.h3(ce7Var);
                            File file3 = fileArr[i2];
                            if (file3 == null) {
                            }
                            if (file2 != null) {
                            }
                        }
                    } catch (Throwable th) {
                        pm.h3(new ce7(k, (Object) iArr, (Object) co3Var, (byte) 21));
                        throw th;
                    }
                }
                ce7Var = new ce7(k, (Object) iArr, (Object) co3Var, (byte) 21);
                pm.h3(ce7Var);
                File file32 = fileArr[i2];
                file2 = (file32 == null && file32.exists()) ? fileArr[i2] : null;
            }
            if (file2 != null) {
                return i;
            }
            File parentFile = file.getParentFile();
            StringBuilder sb = new StringBuilder();
            sb.append(file.getName());
            ?? r4 = ".part";
            sb.append(".part");
            File file4 = new File(parentFile, sb.toString());
            try {
                try {
                    file.getParentFile().mkdirs();
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        xc4.e("Dictation: speech models: " + r4.getName() + " unzip failed", th);
                        return i;
                    } finally {
                        file4.delete();
                        file2.delete();
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                r4 = file;
                xc4.e("Dictation: speech models: " + r4.getName() + " unzip failed", th);
                return i;
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file4);
                try {
                    bufferedInputStream.mark(2);
                    int i4 = (bufferedInputStream.read() == 31 && bufferedInputStream.read() == 139) ? 1 : i2;
                    bufferedInputStream.reset();
                    InputStream gZIPInputStream = i4 != 0 ? new GZIPInputStream(bufferedInputStream, 65536) : bufferedInputStream;
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int read = gZIPInputStream.read(bArr);
                        if (read <= 0) {
                            break;
                        }
                        fileOutputStream.write(bArr, i2, read);
                    }
                    fileOutputStream.close();
                    bufferedInputStream.close();
                    if (!file4.renameTo(file)) {
                        xc4.b("Dictation: speech models: couldn't store " + file.getName());
                        return i;
                    }
                    rd7.g1().edit().putLong(str, dsbVar.id).apply();
                    xc4.b("Dictation: speech models: " + file.getName() + " (" + TextUtils.join(",", c2dVar.languages) + " v" + c2dVar.version + "), " + file2.length() + " → " + file.length() + " bytes in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                    return 1;
                } catch (Throwable th4) {
                    r4 = file;
                    try {
                        try {
                            fileOutputStream.close();
                            throw th4;
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                            throw th4;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        Throwable th7 = th;
                        try {
                            bufferedInputStream.close();
                            throw th7;
                        } catch (Throwable th8) {
                            th7.addSuppressed(th8);
                            throw th7;
                        }
                    }
                }
            } catch (Throwable th9) {
                th = th9;
                r4 = file;
            }
        } else if (!file.exists()) {
            return -1;
        }
        return 0;
    }

    public static boolean d() {
        ArrayList a2 = a();
        long currentTimeMillis = System.currentTimeMillis() - rd7.g1().getLong("speech_models_checked", 0L);
        if (a2 == null) {
            return true;
        }
        if (currentTimeMillis > (a2.isEmpty() ? 3600000L : 86400000L)) {
            return true;
        }
        if (a2.isEmpty() && b == 0) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i21.c);
        sb.append("/");
        sb.append(DictationAsr.L0());
        return !sb.toString().equals(rd7.g1().getString("speech_models_build", null));
    }

    public static synchronized CountDownLatch e() {
        synchronized (eo3.class) {
            CountDownLatch countDownLatch = c;
            if (countDownLatch != null) {
                return countDownLatch;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = b;
            if (j != 0 && elapsedRealtime - j < 60000) {
                return null;
            }
            int k = yhf.k();
            if (!yhf.q(k)) {
                return null;
            }
            b = elapsedRealtime;
            CountDownLatch countDownLatch2 = new CountDownLatch(1);
            c = countDownLatch2;
            pce pceVar = new pce();
            pceVar.version = DictationAsr.L0();
            ConnectionsManager.getInstance(k).sendRequest(pceVar, new jg(countDownLatch2, (byte) 20));
            return countDownLatch2;
        }
    }

    public static c2d f(ArrayList arrayList, String... strArr) {
        if (arrayList == null) {
            return null;
        }
        String[] strArr2 = (String[]) strArr.clone();
        Arrays.sort(strArr2);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c2d c2dVar = (c2d) obj;
            String[] strArr3 = (String[]) c2dVar.languages.toArray(new String[0]);
            Arrays.sort(strArr3);
            if (Arrays.equals(strArr2, strArr3)) {
                return c2dVar;
            }
        }
        return null;
    }

    public static final Object g(zy9 zy9Var, long j, bt4 bt4Var) {
        while (true) {
            zy9 zy9Var2 = zy9Var;
            while (true) {
                if (zy9Var2.d >= j && !zy9Var2.d()) {
                    return zy9Var2;
                }
                Object objectVolatile = iy.a.getObjectVolatile(zy9Var2, er2.a);
                za4 za4Var = e;
                if (objectVolatile == za4Var) {
                    return za4Var;
                }
                zy9Var = (zy9) ((er2) objectVolatile);
                if (zy9Var == null) {
                    zy9 zy9Var3 = (zy9) bt4Var.invoke(Long.valueOf(zy9Var2.d + 1), zy9Var2);
                    while (true) {
                        Unsafe unsafe = iy.a;
                        long j2 = er2.a;
                        if (unsafe.compareAndSwapObject(zy9Var2, j2, (Object) null, zy9Var3)) {
                            if (zy9Var2.d()) {
                                zy9Var2.e();
                            }
                            zy9Var2 = zy9Var3;
                        } else if (unsafe.getObjectVolatile(zy9Var2, j2) != null) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public static void h(File file) {
        rd7.g1().edit().remove("speech_doc_" + file.getName()).apply();
    }

    public static boolean i() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = d;
        if (j == 0 || elapsedRealtime - j > 60000) {
            d = elapsedRealtime;
            if (d()) {
                e();
            }
        }
        ArrayList a2 = a();
        if (a2 != null) {
            int size = a2.size();
            int i = 0;
            while (i < size) {
                Object obj = a2.get(i);
                i++;
                if (k((c2d) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean j(c2d c2dVar, File file) {
        if (c2dVar == null || !file.exists()) {
            return false;
        }
        SharedPreferences g1 = rd7.g1();
        StringBuilder sb = new StringBuilder("speech_doc_");
        sb.append(file.getName());
        return g1.getLong(sb.toString(), 0L) != c2dVar.document.id;
    }

    public static boolean k(c2d c2dVar) {
        return (c2dVar.languages.isEmpty() || c2dVar.languages.contains("tinylid") || c2dVar.languages.contains("silero-vad") || c2dVar.languages.contains("tinypar")) ? false : true;
    }

    public static void l() {
        CountDownLatch e2 = e();
        if (e2 != null) {
            new Thread(new bo3(e2, (byte) 0), "DictationModels").start();
        }
    }

    public static void m(ArrayList arrayList) {
        SerializedData serializedData = new SerializedData();
        serializedData.writeInt32(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((c2d) obj).serializeToStream(serializedData);
        }
        rd7.g1().edit().putString("speech_models", Base64.encodeToString(serializedData.toByteArray(), 2)).putLong("speech_models_checked", System.currentTimeMillis()).putString("speech_models_build", i21.c + "/" + DictationAsr.L0()).apply();
        serializedData.cleanup();
    }
}
