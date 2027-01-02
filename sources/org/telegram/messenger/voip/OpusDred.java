package org.telegram.messenger.voip;

import android.content.SharedPreferences;
import android.os.SystemClock;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class OpusDred {
    private static final long DOWNLOAD_TIMEOUT_MS = 120000;
    private static final long GROUP_CALL_WAIT_MS = 2000;
    private static final String PREFS_MODIFIED = "opus_dred_weights_modified";
    private static final String PREFS_SIZE = "opus_dred_weights_size";
    private static final long RETRY_AFTER_MS = 60000;
    private static final int VOIP_MODELS_VERSION = 1;
    private static final String WEIGHTS_SHA256 = "f4aed08a74ad36089194989e17514f0d9cd17ecde4d5c866470ea764387a84c8";
    private static final long WEIGHTS_SIZE = 1998208;
    private static boolean checkedOnDisk;
    private static Runnable downloadCleanup;
    private static int downloadGeneration;
    private static boolean downloading;
    private static long lastFailureTime;
    private static volatile String verifiedPath;
    private static boolean waitedInVain;
    private static final ArrayList<Runnable> waiters = new ArrayList<>();

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static final class GroupSettings {
        public static final GroupSettings NONE = new GroupSettings(null, 0, false);
        public final int fixedPacketLossPercent;
        public final boolean receiveEnabled;
        public final String weightsPath;

        public GroupSettings(String str, int i, boolean z) {
            this.weightsPath = str;
            this.fixedPacketLossPercent = i;
            this.receiveEnabled = z;
        }
    }

    private OpusDred() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void download(int i) {
        if (!yhf.h(i).o()) {
            failed(vd4.q(i, "account ", " is not logged in"));
            return;
        }
        tce tceVar = new tce();
        tceVar.version = 1;
        ConnectionsManager.getInstance(i).sendRequest(tceVar, new gx0(i, (byte) 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void downloadEnded() {
        int i = 0;
        downloading = false;
        downloadGeneration++;
        Runnable runnable = downloadCleanup;
        if (runnable != null) {
            runnable.run();
            downloadCleanup = null;
        }
        ArrayList<Runnable> arrayList = waiters;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((Runnable) obj).run();
        }
    }

    private static void failed(String str) {
        xc4.d("OpusDred: no weights: " + str);
        lastFailureTime = SystemClock.elapsedRealtime();
        downloadEnded();
    }

    public static GroupSettings forGroupCall(int i) {
        if (isKilled(i)) {
            return GroupSettings.NONE;
        }
        prefetch(i);
        String str = verifiedPath;
        if (str == null) {
            return GroupSettings.NONE;
        }
        return new GroupSettings(str, groupLossPercent(i), (isGroupReceiveKilled(i) || isLowEndDevice()) ? false : true);
    }

    private static int groupLossPercent(int i) {
        return rd7.w1(i).r4.Q.f();
    }

    private static boolean isGroupReceiveKilled(int i) {
        return rd7.w1(i).r4.R.f;
    }

    private static boolean isKilled(int i) {
        return rd7.w1(i).r4.S.f;
    }

    private static boolean isLowEndDevice() {
        return yda.o() == 0;
    }

    private static boolean isSavedBlob(File file) {
        return file.exists() && file.length() == WEIGHTS_SIZE && prefs().getLong(PREFS_SIZE, -1L) == file.length() && prefs().getLong(PREFS_MODIFIED, -1L) == file.lastModified();
    }

    private static boolean isTheBlob(File file) {
        if (file != null && file.length() == WEIGHTS_SIZE) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read <= 0) {
                            boolean equalsIgnoreCase = WEIGHTS_SHA256.equalsIgnoreCase(Utilities.f(messageDigest.digest()));
                            fileInputStream.close();
                            return equalsIgnoreCase;
                        }
                        messageDigest.update(bArr, 0, read);
                    }
                } finally {
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void lambda$download$7(TLObject tLObject, bvb bvbVar, int i) {
        dsb dsbVar;
        String str;
        if (tLObject instanceof Vector) {
            Vector vector = (Vector) tLObject;
            if (!vector.objects.isEmpty() && (vector.objects.get(0) instanceof lbd)) {
                dsbVar = ((lbd) vector.objects.get(0)).document;
                if (dsbVar == null && dsbVar.size == WEIGHTS_SIZE) {
                    loadDocument(i, dsbVar);
                    return;
                }
                if (bvbVar == null) {
                    str = ": " + bvbVar.text;
                } else {
                    str = "";
                }
                failed("messages.getVoipModels gave no blob of 1998208 bytes".concat(str));
            }
        }
        dsbVar = null;
        if (dsbVar == null) {
        }
        if (bvbVar == null) {
        }
        failed("messages.getVoipModels gave no blob of 1998208 bytes".concat(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$download$8(int i, TLObject tLObject, bvb bvbVar) {
        pm.h3(new x65((Object) tLObject, (Object) bvbVar, i, (byte) 22));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$loadDocument$10(File file) {
        pm.h3(new km3((byte) 4, save(file)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$loadDocument$11(String str, jq7 jq7Var, fq7[] fq7VarArr, int i, dsb dsbVar, int i2, int i3, Object[] objArr) {
        File M;
        if (objArr.length < 1 || !str.equals(objArr[0])) {
            return;
        }
        jq7Var.n(fq7VarArr[0], jq7.a2);
        fq7 fq7Var = fq7VarArr[0];
        int i4 = jq7.b2;
        jq7Var.n(fq7Var, i4);
        if (i2 == i4) {
            failed("download failed");
            return;
        }
        if (objArr.length > 1) {
            Object obj = objArr[1];
            if (obj instanceof File) {
                M = (File) obj;
                Utilities.e.b(new vn3(M, (byte) 3));
            }
        }
        sc4.I(i);
        M = sc4.M(dsbVar, null, true, true);
        Utilities.e.b(new vn3(M, (byte) 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$loadDocument$12(jq7 jq7Var, fq7[] fq7VarArr) {
        jq7Var.n(fq7VarArr[0], jq7.a2);
        jq7Var.n(fq7VarArr[0], jq7.b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$loadDocument$9(boolean z) {
        if (!z) {
            failed("the downloaded file is not the blob");
            return;
        }
        verifiedPath = weightsFile().getAbsolutePath();
        xc4.b("OpusDred: weights saved");
        downloadEnded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$prefetch$3(int i) {
        if (downloading && downloadGeneration == i) {
            failed("timed out");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$prefetch$5(int i) {
        if (!checkedOnDisk) {
            checkedOnDisk = true;
            File weightsFile = weightsFile();
            if (isSavedBlob(weightsFile) || (weightsFile.exists() && isTheBlob(weightsFile) && markSaved(weightsFile))) {
                verifiedPath = weightsFile.getAbsolutePath();
                pm.h3(new ph6((byte) 12));
                return;
            }
        }
        pm.h3(new hx0(i, (byte) 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$prefetch$6(int i) {
        if (verifiedPath != null || downloading) {
            return;
        }
        if (lastFailureTime == 0 || SystemClock.elapsedRealtime() - lastFailureTime >= RETRY_AFTER_MS) {
            downloading = true;
            int i2 = downloadGeneration + 1;
            downloadGeneration = i2;
            pm.i3(new hx0(i2, (byte) 11), DOWNLOAD_TIMEOUT_MS);
            Utilities.e.b(new hx0(i, (byte) 8));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$whenReadyForGroupCall$0(boolean[] zArr, Runnable[] runnableArr, Runnable[] runnableArr2, Runnable runnable) {
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        waiters.remove(runnableArr[0]);
        pm.r(runnableArr2[0]);
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$whenReadyForGroupCall$1(boolean[] zArr, Runnable[] runnableArr) {
        if (zArr[0]) {
            return;
        }
        waitedInVain = true;
        xc4.b("OpusDred: no weights after 2000 ms, the call starts without DRED");
        runnableArr[0].run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$whenReadyForGroupCall$2(Runnable runnable) {
        if (verifiedPath != null || !downloading) {
            runnable.run();
            return;
        }
        boolean[] zArr = new boolean[1];
        Runnable[] runnableArr = new Runnable[1];
        runnableArr[0] = new az6(zArr, runnableArr, r4, runnable, (byte) 16);
        Runnable[] runnableArr2 = {new r87(zArr, runnableArr, (byte) 1)};
        waiters.add(runnableArr[0]);
        pm.i3(runnableArr2[0], GROUP_CALL_WAIT_MS);
    }

    private static void loadDocument(final int i, final dsb dsbVar) {
        final String t = sc4.t(null, dsbVar);
        final jq7 f = jq7.f(i);
        fq7 fq7Var = new fq7() { // from class: nx7
            @Override // fq7
            public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                OpusDred.lambda$loadDocument$11(t, f, r3, i, dsbVar, i2, i3, objArr);
            }
        };
        final fq7[] fq7VarArr = {fq7Var};
        f.a(fq7Var, jq7.a2);
        f.a(fq7VarArr[0], jq7.b2);
        downloadCleanup = new sw7(f, fq7VarArr);
        sc4.I(i).a0(dsbVar, null, 3, 1);
    }

    private static boolean markSaved(File file) {
        prefs().edit().putLong(PREFS_SIZE, file.length()).putLong(PREFS_MODIFIED, file.lastModified()).apply();
        return true;
    }

    public static void prefetch(int i) {
        if (verifiedPath != null || isKilled(i)) {
            return;
        }
        pm.h3(new hx0(i, (byte) 9));
    }

    private static SharedPreferences prefs() {
        return rd7.g1();
    }

    private static boolean save(File file) {
        if (isTheBlob(file)) {
            File weightsDir = weightsDir();
            if (weightsDir.isDirectory() || weightsDir.mkdirs()) {
                File weightsFile = weightsFile();
                File file2 = new File(weightsDir, weightsFile.getName() + ".tmp");
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        try {
                            byte[] bArr = new byte[65536];
                            while (true) {
                                int read = fileInputStream.read(bArr);
                                if (read <= 0) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, read);
                            }
                            fileOutputStream.getFD().sync();
                            fileOutputStream.close();
                            fileInputStream.close();
                            if (!isTheBlob(file2) || !file2.renameTo(weightsFile)) {
                                file2.delete();
                                return false;
                            }
                            markSaved(weightsFile);
                            file.delete();
                            return true;
                        } finally {
                        }
                    } finally {
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                    file2.delete();
                    return false;
                }
            }
        }
        return false;
    }

    private static File weightsDir() {
        return new File(org.telegram.messenger.a.h(), "opus_dred");
    }

    private static File weightsFile() {
        return new File(weightsDir(), "weights-f4aed08a74ad3608.bin");
    }

    public static String weightsForPrivateCall(int i) {
        if (isKilled(i)) {
            return null;
        }
        prefetch(i);
        return verifiedPath;
    }

    public static void whenReadyForGroupCall(int i, Runnable runnable) {
        if (isKilled(i) || verifiedPath != null || waitedInVain) {
            runnable.run();
        } else {
            prefetch(i);
            pm.h3(new ps2(runnable, (byte) 3));
        }
    }
}
