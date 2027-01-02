// default package

import android.os.Handler;
import android.os.HandlerThread;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class p8i {
    public static File a(n57 n57Var, File file, AtomicBoolean atomicBoolean, xjf xjfVar) {
        jp9 jp9Var;
        if (n57Var != null && n57Var.u4() && n57Var.p2() != null && file.exists()) {
            long[] d = u4i.d(file);
            int i = d != null ? (int) d[0] : 0;
            if (i > 0) {
                xad p2 = n57Var.p2();
                if (i <= 0) {
                    i = 30;
                }
                psb V1 = n57.V1(n57Var.I0());
                jp9Var = (p2 == null || V1 == null) ? null : jp9.c(p2, V1.w, V1.h, i);
            } else {
                jp9Var = null;
            }
            if (jp9Var != null) {
                File file2 = new File(pm.F0(), "round_export_" + n57Var.I0().id + "_" + System.nanoTime() + ".mp4");
                HandlerThread handlerThread = new HandlerThread("RoundVideoExport");
                handlerThread.start();
                Handler handler = new Handler(handlerThread.getLooper());
                CountDownLatch countDownLatch = new CountDownLatch(1);
                boolean[] zArr = new boolean[1];
                s9f[] s9fVarArr = new s9f[1];
                handler.post(new c75(file, jp9Var, s9fVarArr, handlerThread, zArr, countDownLatch, file2, handler, new kn9(s9fVarArr, countDownLatch, atomicBoolean, xjfVar, new c50(), handler), (byte) 4));
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                    handler.post(new vf9(s9fVarArr, (byte) 10));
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
