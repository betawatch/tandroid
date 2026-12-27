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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class cu3 {
    public static ArrayList a;
    public static long b;
    public static CountDownLatch c;
    public static long d;

    public static synchronized ArrayList a() {
        o8c o8cVar;
        synchronized (cu3.class) {
            if (a == null) {
                String string = wp7.g1().getString("speech_models", null);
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
                            int i2 = o8c.a;
                            o8cVar = null;
                        } else {
                            o8cVar = new o8c();
                        }
                        arrayList.add((o8c) TLObject.TLdeserialize("transcriptionModel", o8cVar, (InputSerializedData) serializedData, readInt322, true));
                    }
                    serializedData.cleanup();
                    a = arrayList;
                } catch (Throwable th) {
                    lk4.e("Dictation: speech models: cached list unreadable", th);
                    wp7.g1().edit().remove("speech_models").apply();
                }
            }
            return a;
        }
    }

    public static boolean b() {
        bx3 q = bx3.q(aee.k());
        int e = a.e();
        ax3 p = e == 1 ? q.p() : e == 2 ? q.o() : q.n();
        return p != null && p.g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x00e2, code lost:
    
        lk4.b("Dictation: speech models: " + r17 + " download stalled");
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
    public static int c(o8c o8cVar, File file, boolean z, bu3 bu3Var) {
        int i;
        int i2;
        bs7 bs7Var;
        File file2;
        BufferedInputStream bufferedInputStream;
        int i3 = 0;
        if (o8cVar != null) {
            TLRPC.Document document = o8cVar.document;
            String str = "speech_doc_" + file.getName();
            if (file.exists()) {
                if (wp7.g1().getLong(str, 0L) != document.id) {
                    if (!z && (!a.o() || !bx3.q(aee.k()).p().g)) {
                        lk4.b("Dictation: speech models: " + file.getName() + " has an update, not on Wi-Fi / auto-download");
                        return 0;
                    }
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int k = aee.k();
            gk4 I = gk4.I(k);
            File M = gk4.M(document, null, true, true);
            if (M.exists()) {
                i2 = 0;
                file2 = M;
                i = -1;
            } else {
                String t = gk4.t(null, document);
                CountDownLatch countDownLatch = new CountDownLatch(1);
                File[] fileArr = new File[1];
                long[] jArr = {SystemClock.elapsedRealtime()};
                au3 au3Var = new au3(t, jArr, bu3Var, fileArr, M, countDownLatch);
                int[] iArr = {q28.Z1, q28.a2, q28.b2};
                i = -1;
                an.h3(new ek7(k, (Object) iArr, (Object) au3Var, (Object) I, (Object) document, (byte) 13));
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
                            bs7Var = new bs7(k, (Object) iArr, (Object) au3Var, (byte) 21);
                            an.h3(bs7Var);
                            File file3 = fileArr[i2];
                            if (file3 == null) {
                            }
                            if (file2 != null) {
                            }
                        }
                    } catch (Throwable th) {
                        an.h3(new bs7(k, (Object) iArr, (Object) au3Var, (byte) 21));
                        throw th;
                    }
                }
                bs7Var = new bs7(k, (Object) iArr, (Object) au3Var, (byte) 21);
                an.h3(bs7Var);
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
                        lk4.e("Dictation: speech models: " + r4.getName() + " unzip failed", th);
                        return i;
                    } finally {
                        file4.delete();
                        file2.delete();
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                r4 = file;
                lk4.e("Dictation: speech models: " + r4.getName() + " unzip failed", th);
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
                        lk4.b("Dictation: speech models: couldn't store " + file.getName());
                        return i;
                    }
                    wp7.g1().edit().putLong(str, document.id).apply();
                    lk4.b("Dictation: speech models: " + file.getName() + " (" + TextUtils.join(",", o8cVar.languages) + " v" + o8cVar.version + "), " + file2.length() + " → " + file.length() + " bytes in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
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
        long currentTimeMillis = System.currentTimeMillis() - wp7.g1().getLong("speech_models_checked", 0L);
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
        sb.append(z31.c);
        sb.append("/");
        sb.append(DictationAsr.N0());
        return !sb.toString().equals(wp7.g1().getString("speech_models_build", null));
    }

    public static synchronized CountDownLatch e() {
        synchronized (cu3.class) {
            CountDownLatch countDownLatch = c;
            if (countDownLatch != null) {
                return countDownLatch;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = b;
            if (j != 0 && elapsedRealtime - j < 60000) {
                return null;
            }
            int k = aee.k();
            if (!aee.q(k)) {
                return null;
            }
            b = elapsedRealtime;
            CountDownLatch countDownLatch2 = new CountDownLatch(1);
            c = countDownLatch2;
            d7d d7dVar = new d7d();
            d7dVar.version = DictationAsr.N0();
            ConnectionsManager.getInstance(k).sendRequest(d7dVar, new sg(countDownLatch2, (byte) 20));
            return countDownLatch2;
        }
    }

    public static o8c f(ArrayList arrayList, String... strArr) {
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
            o8c o8cVar = (o8c) obj;
            String[] strArr3 = (String[]) o8cVar.languages.toArray(new String[0]);
            Arrays.sort(strArr3);
            if (Arrays.equals(strArr2, strArr3)) {
                return o8cVar;
            }
        }
        return null;
    }

    public static void g(File file) {
        wp7.g1().edit().remove("speech_doc_" + file.getName()).apply();
    }

    public static boolean h() {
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
                if (j((o8c) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean i(o8c o8cVar, File file) {
        if (o8cVar == null || !file.exists()) {
            return false;
        }
        SharedPreferences g1 = wp7.g1();
        StringBuilder sb = new StringBuilder("speech_doc_");
        sb.append(file.getName());
        return g1.getLong(sb.toString(), 0L) != o8cVar.document.id;
    }

    public static boolean j(o8c o8cVar) {
        return (o8cVar.languages.isEmpty() || o8cVar.languages.contains("tinylid") || o8cVar.languages.contains("silero-vad") || o8cVar.languages.contains("tinypar")) ? false : true;
    }

    public static void k() {
        CountDownLatch e = e();
        if (e != null) {
            new Thread(new zt3(e, (byte) 0), "DictationModels").start();
        }
    }

    public static void l(ArrayList arrayList) {
        SerializedData serializedData = new SerializedData();
        serializedData.writeInt32(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((o8c) obj).serializeToStream(serializedData);
        }
        wp7.g1().edit().putString("speech_models", Base64.encodeToString(serializedData.toByteArray(), 2)).putLong("speech_models_checked", System.currentTimeMillis()).putString("speech_models_build", z31.c + "/" + DictationAsr.N0()).apply();
        serializedData.cleanup();
    }
}
