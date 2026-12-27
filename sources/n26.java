// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class n26 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public n26(int i, Bitmap bitmap) {
        t2h.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        t2h.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static n26 a(int i, Bitmap bitmap) {
        kbh a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        n26 n26Var = new n26(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (ech.class) {
            a = ech.a(new oah());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        zvg zvgVar = zvg.b;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(zvgVar) != null && elapsedRealtime3 - ((Long) hashMap.get(zvgVar)).longValue() <= 30000) {
            return n26Var;
        }
        hashMap.put(zvgVar, Long.valueOf(elapsedRealtime3));
        sl4 sl4Var = new sl4();
        sl4Var.c = stg.b;
        sl4Var.b = tug.b;
        sl4Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        sl4Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        sl4Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        sl4Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        sl4Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        cvg cvgVar = new cvg(sl4Var);
        ymf ymfVar = new ymf((byte) 14);
        ymfVar.d = cvgVar;
        vsf.a(1, new p12(a, new m7b(ymfVar), task.isSuccessful() ? (String) task.getResult() : qf6.c.a(a.g)));
        return n26Var;
    }
}
