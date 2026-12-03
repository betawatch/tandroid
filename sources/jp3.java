// default package

import android.content.SharedPreferences;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ File b;

    public /* synthetic */ jp3(File file, byte b) {
        this.a = b;
        this.b = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int c;
        byte b = this.a;
        File file = this.b;
        switch (b) {
            case 0:
                ExecutorService executorService = DictationLid.a;
                SharedPreferences e1 = yg7.e1();
                boolean z = true;
                long[] jArr = {0};
                try {
                    CountDownLatch e = qp3.e();
                    if (e != null) {
                        try {
                            e.await(20000L, TimeUnit.MILLISECONDS);
                        } catch (InterruptedException unused) {
                        }
                    }
                    TLRPC.TL_transcriptionModel f = qp3.f(qp3.a(), "tinylid");
                    if (f == null && !file.exists()) {
                        ue4.b("Dictation: tinylid: not on the server");
                    }
                    if (qp3.i(f, file)) {
                        ue4.b("Dictation: tinylid: a newer model on the server, updating");
                    }
                    c = qp3.c(f, file, true, new dv2(jArr, (byte) 27));
                    if (c >= 0) {
                        e1.edit().putLong("tinylid_checked", System.currentTimeMillis()).apply();
                    }
                } catch (Throwable th) {
                    th = th;
                    z = false;
                }
                if (c > 0) {
                    DictationLid.e = true;
                    DictationLid.g = true;
                    try {
                        DictationLid.a.execute(new jp3(file, (byte) 2));
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            ue4.e("Dictation: tinylid: download failed", th);
                            break;
                        } finally {
                            if (!z) {
                                DictationLid.h = false;
                            }
                            DictationLid.f = false;
                            DictationLid.g();
                            DictationAsr.O("tinylid.bin");
                        }
                    }
                    return;
                }
                return;
            case 1:
                DictationLid.f(file);
                return;
            case 2:
                DictationLid.f(file);
                DictationLid.h = false;
                DictationLid.g();
                return;
            default:
                OpusDred.lambda$loadDocument$10(file);
                return;
        }
    }
}
