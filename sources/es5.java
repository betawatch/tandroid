// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class es5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public es5(int i, Bitmap bitmap) {
        hze.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        hze.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static es5 a(int i, Bitmap bitmap) {
        f9f b;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        es5 es5Var = new es5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (z9f.class) {
            b = z9f.b(new k8f());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        ute uteVar = ute.b;
        Task task = b.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = b.i;
        if (hashMap.get(uteVar) != null && elapsedRealtime3 - ((Long) hashMap.get(uteVar)).longValue() <= 30000) {
            return es5Var;
        }
        hashMap.put(uteVar, Long.valueOf(elapsedRealtime3));
        je4 je4Var = new je4();
        je4Var.c = nre.b;
        je4Var.b = ose.b;
        je4Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        je4Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        je4Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        je4Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        je4Var.g = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        xse xseVar = new xse(je4Var);
        dvd dvdVar = new dvd((byte) 8);
        dvdVar.d = xseVar;
        yqb.c(1, new uz1(b, new nmb(dvdVar), task.isSuccessful() ? (String) task.getResult() : s46.c.a(b.g)));
        return es5Var;
    }
}
