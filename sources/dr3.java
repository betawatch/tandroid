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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class dr3 {
    public static ArrayList a;
    public static long b;
    public static CountDownLatch c;
    public static long d;

    public static synchronized ArrayList a() {
        pvc pvcVar;
        synchronized (dr3.class) {
            if (a == null) {
                String string = mk7.g1().getString("speech_models", null);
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
                            int i2 = pvc.a;
                            pvcVar = null;
                        } else {
                            pvcVar = new pvc();
                        }
                        arrayList.add((pvc) TLObject.TLdeserialize("transcriptionModel", pvcVar, (InputSerializedData) serializedData, readInt322, true));
                    }
                    serializedData.cleanup();
                    a = arrayList;
                } catch (Throwable th) {
                    ug4.e("Dictation: speech models: cached list unreadable", th);
                    mk7.g1().edit().remove("speech_models").apply();
                }
            }
            return a;
        }
    }

    public static boolean b() {
        bu3 q = bu3.q(t9f.k());
        int e = a.e();
        au3 p = e == 1 ? q.p() : e == 2 ? q.o() : q.n();
        return p != null && p.g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x00e2, code lost:
    
        ug4.b("Dictation: speech models: " + r17 + " download stalled");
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
    public static int c(pvc pvcVar, File file, boolean z, cr3 cr3Var) {
        int i;
        int i2;
        qm7 qm7Var;
        File file2;
        BufferedInputStream bufferedInputStream;
        int i3 = 0;
        if (pvcVar != null) {
            TLRPC.Document document = pvcVar.document;
            String str = "speech_doc_" + file.getName();
            if (file.exists()) {
                if (mk7.g1().getLong(str, 0L) != document.id) {
                    if (!z && (!a.o() || !bu3.q(t9f.k()).p().g)) {
                        ug4.b("Dictation: speech models: " + file.getName() + " has an update, not on Wi-Fi / auto-download");
                        return 0;
                    }
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int k = t9f.k();
            pg4 I = pg4.I(k);
            File M = pg4.M(document, null, true, true);
            if (M.exists()) {
                i2 = 0;
                file2 = M;
                i = -1;
            } else {
                String t = pg4.t(null, document);
                CountDownLatch countDownLatch = new CountDownLatch(1);
                File[] fileArr = new File[1];
                long[] jArr = {SystemClock.elapsedRealtime()};
                br3 br3Var = new br3(t, jArr, cr3Var, fileArr, M, countDownLatch);
                int[] iArr = {ex7.Z1, ex7.a2, ex7.b2};
                i = -1;
                nm.h3(new xe7(k, (Object) iArr, (Object) br3Var, (Object) I, (Object) document, (byte) 13));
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
                            qm7Var = new qm7(k, (Object) iArr, (Object) br3Var, (byte) 21);
                            nm.h3(qm7Var);
                            File file3 = fileArr[i2];
                            if (file3 == null) {
                            }
                            if (file2 != null) {
                            }
                        }
                    } catch (Throwable th) {
                        nm.h3(new qm7(k, (Object) iArr, (Object) br3Var, (byte) 21));
                        throw th;
                    }
                }
                qm7Var = new qm7(k, (Object) iArr, (Object) br3Var, (byte) 21);
                nm.h3(qm7Var);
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
                        ug4.e("Dictation: speech models: " + r4.getName() + " unzip failed", th);
                        return i;
                    } finally {
                        file4.delete();
                        file2.delete();
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                r4 = file;
                ug4.e("Dictation: speech models: " + r4.getName() + " unzip failed", th);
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
                        ug4.b("Dictation: speech models: couldn't store " + file.getName());
                        return i;
                    }
                    mk7.g1().edit().putLong(str, document.id).apply();
                    ug4.b("Dictation: speech models: " + file.getName() + " (" + TextUtils.join(",", pvcVar.languages) + " v" + pvcVar.version + "), " + file2.length() + " → " + file.length() + " bytes in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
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
        long currentTimeMillis = System.currentTimeMillis() - mk7.g1().getLong("speech_models_checked", 0L);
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
        sb.append(z21.c);
        sb.append("/");
        sb.append(DictationAsr.N0());
        return !sb.toString().equals(mk7.g1().getString("speech_models_build", null));
    }

    public static synchronized CountDownLatch e() {
        synchronized (dr3.class) {
            CountDownLatch countDownLatch = c;
            if (countDownLatch != null) {
                return countDownLatch;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = b;
            if (j != 0 && elapsedRealtime - j < 60000) {
                return null;
            }
            int k = t9f.k();
            if (!t9f.q(k)) {
                return null;
            }
            b = elapsedRealtime;
            CountDownLatch countDownLatch2 = new CountDownLatch(1);
            c = countDownLatch2;
            i3e i3eVar = new i3e();
            i3eVar.version = DictationAsr.N0();
            ConnectionsManager.getInstance(k).sendRequest(i3eVar, new fg(countDownLatch2, (byte) 20));
            return countDownLatch2;
        }
    }

    public static pvc f(ArrayList arrayList, String... strArr) {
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
            pvc pvcVar = (pvc) obj;
            String[] strArr3 = (String[]) pvcVar.languages.toArray(new String[0]);
            Arrays.sort(strArr3);
            if (Arrays.equals(strArr2, strArr3)) {
                return pvcVar;
            }
        }
        return null;
    }

    public static void g(File file) {
        mk7.g1().edit().remove("speech_doc_" + file.getName()).apply();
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
                if (j((pvc) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean i(pvc pvcVar, File file) {
        if (pvcVar == null || !file.exists()) {
            return false;
        }
        SharedPreferences g1 = mk7.g1();
        StringBuilder sb = new StringBuilder("speech_doc_");
        sb.append(file.getName());
        return g1.getLong(sb.toString(), 0L) != pvcVar.document.id;
    }

    public static boolean j(pvc pvcVar) {
        return (pvcVar.languages.isEmpty() || pvcVar.languages.contains("tinylid") || pvcVar.languages.contains("silero-vad") || pvcVar.languages.contains("tinypar")) ? false : true;
    }

    public static void k() {
        CountDownLatch e = e();
        if (e != null) {
            new Thread(new ar3(e, (byte) 0), "DictationModels").start();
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
            ((pvc) obj).serializeToStream(serializedData);
        }
        mk7.g1().edit().putString("speech_models", Base64.encodeToString(serializedData.toByteArray(), 2)).putLong("speech_models_checked", System.currentTimeMillis()).putString("speech_models_build", z21.c + "/" + DictationAsr.N0()).apply();
        serializedData.cleanup();
    }
}
