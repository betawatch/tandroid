// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class sw5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public sw5(int i, Bitmap bitmap) {
        j7f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        j7f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static sw5 a(int i, Bitmap bitmap) {
        vgf b;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        sw5 sw5Var = new sw5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (qhf.class) {
            b = qhf.b(new agf());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        k1f k1fVar = k1f.b;
        Task task = b.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = b.i;
        if (hashMap.get(k1fVar) != null && elapsedRealtime3 - ((Long) hashMap.get(k1fVar)).longValue() <= 30000) {
            return sw5Var;
        }
        hashMap.put(k1fVar, Long.valueOf(elapsedRealtime3));
        it2 it2Var = new it2();
        it2Var.c = dze.b;
        it2Var.b = e0f.b;
        it2Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        it2Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        it2Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        it2Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        it2Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        n0f n0fVar = new n0f(it2Var);
        zxd zxdVar = new zxd((byte) 10);
        zxdVar.d = n0fVar;
        j4c.c(1, new b02(b, new qgc(zxdVar), task.isSuccessful() ? (String) task.getResult() : k96.c.a(b.g)));
        return sw5Var;
    }
}
