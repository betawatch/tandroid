// default package

import android.os.Handler;
import android.os.HandlerThread;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class tr9 {
    public static File a(z77 z77Var, File file, AtomicBoolean atomicBoolean, yjf yjfVar) {
        st9 st9Var;
        if (z77Var != null && z77Var.u4() && z77Var.p2() != null && file.exists()) {
            long[] d = p4i.d(file);
            int i = d != null ? (int) d[0] : 0;
            if (i > 0) {
                tad p2 = z77Var.p2();
                if (i <= 0) {
                    i = 30;
                }
                qvb V1 = z77.V1(z77Var.I0());
                st9Var = (p2 == null || V1 == null) ? null : st9.c(p2, V1.w, V1.h, i);
            } else {
                st9Var = null;
            }
            if (st9Var != null) {
                File file2 = new File(pm.F0(), "round_export_" + z77Var.I0().id + "_" + System.nanoTime() + ".mp4");
                HandlerThread handlerThread = new HandlerThread("RoundVideoExport");
                handlerThread.start();
                Handler handler = new Handler(handlerThread.getLooper());
                CountDownLatch countDownLatch = new CountDownLatch(1);
                boolean[] zArr = new boolean[1];
                r9f[] r9fVarArr = new r9f[1];
                handler.post(new y85(file, st9Var, r9fVarArr, handlerThread, zArr, countDownLatch, file2, handler, new rr9(r9fVarArr, countDownLatch, atomicBoolean, yjfVar, new d50(), handler), (byte) 4));
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                    handler.post(new jj9(r9fVarArr, (byte) 11));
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
