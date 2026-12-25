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
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getTranscriptionModels;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class hu3 {
    public static ArrayList a;
    public static long b;
    public static CountDownLatch c;
    public static long d;

    public static synchronized ArrayList a() {
        synchronized (hu3.class) {
            if (a == null) {
                String string = cq7.g1().getString("speech_models", null);
                if (string == null) {
                    return null;
                }
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                    int readInt32 = serializedData.readInt32(true);
                    ArrayList arrayList = new ArrayList(readInt32);
                    for (int i = 0; i < readInt32; i++) {
                        arrayList.add(TLRPC.TL_transcriptionModel.TLdeserialize(serializedData, serializedData.readInt32(true), true));
                    }
                    serializedData.cleanup();
                    a = arrayList;
                } catch (Throwable th) {
                    rk4.e("Dictation: speech models: cached list unreadable", th);
                    cq7.g1().edit().remove("speech_models").apply();
                }
            }
            return a;
        }
    }

    public static boolean b() {
        gx3 q = gx3.q(yuc.k());
        int e = a.e();
        fx3 p = e == 1 ? q.p() : e == 2 ? q.o() : q.n();
        return p != null && p.g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x00e2, code lost:
    
        rk4.b("Dictation: speech models: " + r17 + " download stalled");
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
    public static int c(TLRPC.TL_transcriptionModel tL_transcriptionModel, File file, boolean z, gu3 gu3Var) {
        int i;
        int i2;
        gs7 gs7Var;
        File file2;
        BufferedInputStream bufferedInputStream;
        int i3 = 0;
        if (tL_transcriptionModel != null) {
            TLRPC.Document document = tL_transcriptionModel.document;
            String str = "speech_doc_" + file.getName();
            if (file.exists()) {
                if (cq7.g1().getLong(str, 0L) != document.id) {
                    if (!z && (!a.o() || !gx3.q(yuc.k()).p().g)) {
                        rk4.b("Dictation: speech models: " + file.getName() + " has an update, not on Wi-Fi / auto-download");
                        return 0;
                    }
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int k = yuc.k();
            mk4 I = mk4.I(k);
            File M = mk4.M(document, null, true, true);
            if (M.exists()) {
                i2 = 0;
                file2 = M;
                i = -1;
            } else {
                String t = mk4.t(null, document);
                CountDownLatch countDownLatch = new CountDownLatch(1);
                File[] fileArr = new File[1];
                long[] jArr = {SystemClock.elapsedRealtime()};
                fu3 fu3Var = new fu3(t, jArr, gu3Var, fileArr, M, countDownLatch);
                int[] iArr = {v28.Z1, v28.a2, v28.b2};
                i = -1;
                cn.g3(new pk7(k, (Object) iArr, (Object) fu3Var, (Object) I, (Object) document, (byte) 13));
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
                            gs7Var = new gs7(k, (Object) iArr, (Object) fu3Var, (byte) 21);
                            cn.g3(gs7Var);
                            File file3 = fileArr[i2];
                            if (file3 == null) {
                            }
                            if (file2 != null) {
                            }
                        }
                    } catch (Throwable th) {
                        cn.g3(new gs7(k, (Object) iArr, (Object) fu3Var, (byte) 21));
                        throw th;
                    }
                }
                gs7Var = new gs7(k, (Object) iArr, (Object) fu3Var, (byte) 21);
                cn.g3(gs7Var);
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
                        rk4.e("Dictation: speech models: " + r4.getName() + " unzip failed", th);
                        return i;
                    } finally {
                        file4.delete();
                        file2.delete();
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                r4 = file;
                rk4.e("Dictation: speech models: " + r4.getName() + " unzip failed", th);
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
                        rk4.b("Dictation: speech models: couldn't store " + file.getName());
                        return i;
                    }
                    cq7.g1().edit().putLong(str, document.id).apply();
                    rk4.b("Dictation: speech models: " + file.getName() + " (" + TextUtils.join(",", tL_transcriptionModel.languages) + " v" + tL_transcriptionModel.version + "), " + file2.length() + " → " + file.length() + " bytes in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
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
        long currentTimeMillis = System.currentTimeMillis() - cq7.g1().getLong("speech_models_checked", 0L);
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
        sb.append(e41.c);
        sb.append("/");
        sb.append(DictationAsr.N0());
        return !sb.toString().equals(cq7.g1().getString("speech_models_build", null));
    }

    public static synchronized CountDownLatch e() {
        synchronized (hu3.class) {
            CountDownLatch countDownLatch = c;
            if (countDownLatch != null) {
                return countDownLatch;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = b;
            if (j != 0 && elapsedRealtime - j < 60000) {
                return null;
            }
            int k = yuc.k();
            if (!yuc.q(k)) {
                return null;
            }
            b = elapsedRealtime;
            CountDownLatch countDownLatch2 = new CountDownLatch(1);
            c = countDownLatch2;
            TLMethod_messages_getTranscriptionModels tLMethod_messages_getTranscriptionModels = new TLMethod_messages_getTranscriptionModels();
            tLMethod_messages_getTranscriptionModels.version = DictationAsr.N0();
            ConnectionsManager.getInstance(k).sendRequest(tLMethod_messages_getTranscriptionModels, new ug(countDownLatch2, (byte) 20));
            return countDownLatch2;
        }
    }

    public static TLRPC.TL_transcriptionModel f(ArrayList arrayList, String... strArr) {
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
            TLRPC.TL_transcriptionModel tL_transcriptionModel = (TLRPC.TL_transcriptionModel) obj;
            String[] strArr3 = (String[]) tL_transcriptionModel.languages.toArray(new String[0]);
            Arrays.sort(strArr3);
            if (Arrays.equals(strArr2, strArr3)) {
                return tL_transcriptionModel;
            }
        }
        return null;
    }

    public static void g(File file) {
        cq7.g1().edit().remove("speech_doc_" + file.getName()).apply();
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
                if (j((TLRPC.TL_transcriptionModel) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean i(TLRPC.TL_transcriptionModel tL_transcriptionModel, File file) {
        if (tL_transcriptionModel == null || !file.exists()) {
            return false;
        }
        SharedPreferences g1 = cq7.g1();
        StringBuilder sb = new StringBuilder("speech_doc_");
        sb.append(file.getName());
        return g1.getLong(sb.toString(), 0L) != tL_transcriptionModel.document.id;
    }

    public static boolean j(TLRPC.TL_transcriptionModel tL_transcriptionModel) {
        return (tL_transcriptionModel.languages.isEmpty() || tL_transcriptionModel.languages.contains("tinylid") || tL_transcriptionModel.languages.contains("silero-vad") || tL_transcriptionModel.languages.contains("tinypar")) ? false : true;
    }

    public static void k() {
        CountDownLatch e = e();
        if (e != null) {
            new Thread(new eu3(e, (byte) 0), "DictationModels").start();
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
            ((TLRPC.TL_transcriptionModel) obj).serializeToStream(serializedData);
        }
        cq7.g1().edit().putString("speech_models", Base64.encodeToString(serializedData.toByteArray(), 2)).putLong("speech_models_checked", System.currentTimeMillis()).putString("speech_models_build", e41.c + "/" + DictationAsr.N0()).apply();
        serializedData.cleanup();
    }
}
