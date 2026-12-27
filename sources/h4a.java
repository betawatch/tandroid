// default package

import android.os.Handler;
import android.os.HandlerThread;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class h4a {
    public static File a(hh7 hh7Var, File file, AtomicBoolean atomicBoolean, ege egeVar) {
        h6a h6aVar;
        if (hh7Var != null && hh7Var.s4() && hh7Var.n2() != null && file.exists()) {
            long[] d = l0h.d(file);
            int i = d != null ? (int) d[0] : 0;
            if (i > 0) {
                vec n2 = hh7Var.n2();
                if (i <= 0) {
                    i = 30;
                }
                TLRPC.TL_documentAttributeVideo U1 = hh7.U1(hh7Var.I0());
                h6aVar = (n2 == null || U1 == null) ? null : h6a.c(n2, U1.w, U1.h, i);
            } else {
                h6aVar = null;
            }
            if (h6aVar != null) {
                File file2 = new File(an.F0(), "round_export_" + hh7Var.I0().id + "_" + System.nanoTime() + ".mp4");
                HandlerThread handlerThread = new HandlerThread("RoundVideoExport");
                handlerThread.start();
                Handler handler = new Handler(handlerThread.getLooper());
                CountDownLatch countDownLatch = new CountDownLatch(1);
                boolean[] zArr = new boolean[1];
                q5e[] q5eVarArr = new q5e[1];
                handler.post(new tf5(file, h6aVar, q5eVarArr, handlerThread, zArr, countDownLatch, file2, handler, new f4a(q5eVarArr, countDownLatch, atomicBoolean, egeVar, new x50(), handler), (byte) 4));
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                    handler.post(new bx9(q5eVarArr, (byte) 9));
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
