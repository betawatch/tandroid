// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class q16 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public q16(int i, Bitmap bitmap) {
        mif.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        mif.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static q16 a(int i, Bitmap bitmap) {
        grf a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        q16 q16Var = new q16(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (asf.class) {
            a = asf.a(new kqf());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        vbf vbfVar = vbf.b;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(vbfVar) != null && elapsedRealtime3 - ((Long) hashMap.get(vbfVar)).longValue() <= 30000) {
            return q16Var;
        }
        hashMap.put(vbfVar, Long.valueOf(elapsedRealtime3));
        nu2 nu2Var = new nu2();
        nu2Var.c = o9f.b;
        nu2Var.b = paf.b;
        nu2Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        nu2Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        nu2Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        nu2Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        nu2Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        yaf yafVar = new yaf(nu2Var);
        r2e r2eVar = new r2e((byte) 14);
        r2eVar.d = yafVar;
        mke.a(1, new z02(a, new iga(r2eVar), task.isSuccessful() ? (String) task.getResult() : re6.c.a(a.g)));
        return q16Var;
    }
}
