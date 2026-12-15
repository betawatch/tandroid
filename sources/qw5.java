// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class qw5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public qw5(int i, Bitmap bitmap) {
        z6f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        z6f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static qw5 a(int i, Bitmap bitmap) {
        lgf b;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        qw5 qw5Var = new qw5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (ghf.class) {
            b = ghf.b(new qff());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        a1f a1fVar = a1f.b;
        Task task = b.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = b.i;
        if (hashMap.get(a1fVar) != null && elapsedRealtime3 - ((Long) hashMap.get(a1fVar)).longValue() <= 30000) {
            return qw5Var;
        }
        hashMap.put(a1fVar, Long.valueOf(elapsedRealtime3));
        it2 it2Var = new it2();
        it2Var.c = tye.b;
        it2Var.b = uze.b;
        it2Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        it2Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        it2Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        it2Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        it2Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        d0f d0fVar = new d0f(it2Var);
        pxd pxdVar = new pxd((byte) 10);
        pxdVar.d = d0fVar;
        c4c.c(1, new b02(b, new bza(pxdVar), task.isSuccessful() ? (String) task.getResult() : i96.c.a(b.g)));
        return qw5Var;
    }
}
