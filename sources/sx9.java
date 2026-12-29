// default package

import android.os.Handler;
import android.os.HandlerThread;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class sx9 {
    public static File a(dc7 dc7Var, File file, AtomicBoolean atomicBoolean, ubf ubfVar) {
        qz9 qz9Var;
        if (dc7Var != null && dc7Var.u4() && dc7Var.p2() != null && file.exists()) {
            long[] d = lwh.d(file);
            int i = d != null ? (int) d[0] : 0;
            if (i > 0) {
                b4d p2 = dc7Var.p2();
                if (i <= 0) {
                    i = 30;
                }
                b1c V1 = dc7.V1(dc7Var.I0());
                qz9Var = (p2 == null || V1 == null) ? null : qz9.c(p2, V1.w, V1.h, i);
            } else {
                qz9Var = null;
            }
            if (qz9Var != null) {
                File file2 = new File(nm.F0(), "round_export_" + dc7Var.I0().id + "_" + System.nanoTime() + ".mp4");
                HandlerThread handlerThread = new HandlerThread("RoundVideoExport");
                handlerThread.start();
                Handler handler = new Handler(handlerThread.getLooper());
                CountDownLatch countDownLatch = new CountDownLatch(1);
                boolean[] zArr = new boolean[1];
                h1f[] h1fVarArr = new h1f[1];
                handler.post(new sb5(file, qz9Var, h1fVarArr, handlerThread, zArr, countDownLatch, file2, handler, new qx9(h1fVarArr, countDownLatch, atomicBoolean, ubfVar, new i50(), handler), (byte) 4));
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                    handler.post(new um9(h1fVarArr, (byte) 14));
                    Thread.currentThread().interrupt();
                }
                handlerThread.quitSafely();
                if (zArr[0]) {
                    return file2;
                }
                file2.delete();
                return null;
            }
        }
        return null;
    }
}
