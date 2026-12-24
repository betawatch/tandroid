// default package

import android.os.Handler;
import android.os.HandlerThread;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_videomessage;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class o5a {
    public static File a(fi7 fi7Var, File file, AtomicBoolean atomicBoolean, kyc kycVar) {
        n7a n7aVar;
        if (fi7Var != null && fi7Var.s4() && fi7Var.n2() != null && file.exists()) {
            long[] d = sif.d(file);
            int i = d != null ? (int) d[0] : 0;
            if (i > 0) {
                TL_videomessage.TL_videoMessageDisplayMetadata n2 = fi7Var.n2();
                if (i <= 0) {
                    i = 30;
                }
                TLRPC.TL_documentAttributeVideo U1 = fi7.U1(fi7Var.I0());
                n7aVar = (n2 == null || U1 == null) ? null : n7a.c(n2, U1.w, U1.h, i);
            } else {
                n7aVar = null;
            }
            if (n7aVar != null) {
                File file2 = new File(cn.F0(), "round_export_" + fi7Var.I0().id + "_" + System.nanoTime() + ".mp4");
                HandlerThread handlerThread = new HandlerThread("RoundVideoExport");
                handlerThread.start();
                Handler handler = new Handler(handlerThread.getLooper());
                CountDownLatch countDownLatch = new CountDownLatch(1);
                boolean[] zArr = new boolean[1];
                ync[] yncVarArr = new ync[1];
                handler.post(new cg5(file, n7aVar, yncVarArr, handlerThread, zArr, countDownLatch, file2, handler, new m5a(yncVarArr, countDownLatch, atomicBoolean, kycVar, new z50(), handler), (byte) 4));
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                    handler.post(new hy9(yncVarArr, (byte) 9));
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
