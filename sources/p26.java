// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class p26 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public p26(int i, Bitmap bitmap) {
        g4h.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        g4h.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static p26 a(int i, Bitmap bitmap) {
        zch b;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        p26 p26Var = new p26(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (tdh.class) {
            b = tdh.b(new dch());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        oxg oxgVar = oxg.b;
        Task task = b.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = b.i;
        if (hashMap.get(oxgVar) != null && elapsedRealtime3 - ((Long) hashMap.get(oxgVar)).longValue() <= 30000) {
            return p26Var;
        }
        hashMap.put(oxgVar, Long.valueOf(elapsedRealtime3));
        tl4 tl4Var = new tl4();
        tl4Var.c = hvg.b;
        tl4Var.b = iwg.b;
        tl4Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        tl4Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        tl4Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        tl4Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        tl4Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        rwg rwgVar = new rwg(tl4Var);
        nof nofVar = new nof((byte) 14);
        nofVar.d = rwgVar;
        kuf.a(1, new q12(b, new l8b(nofVar), task.isSuccessful() ? (String) task.getResult() : sf6.c.a(b.g)));
        return p26Var;
    }
}
