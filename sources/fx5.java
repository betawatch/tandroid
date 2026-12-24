// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class fx5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public fx5(int i, Bitmap bitmap) {
        saf.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        saf.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static fx5 a(int i, Bitmap bitmap) {
        ikf a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        fx5 fx5Var = new fx5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (dlf.class) {
            a = dlf.a(new njf());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        x4f x4fVar = x4f.b;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(x4fVar) != null && elapsedRealtime3 - ((Long) hashMap.get(x4fVar)).longValue() <= 30000) {
            return fx5Var;
        }
        hashMap.put(x4fVar, Long.valueOf(elapsedRealtime3));
        eh4 eh4Var = new eh4();
        eh4Var.c = p2f.b;
        eh4Var.b = q3f.b;
        eh4Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        eh4Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        eh4Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        eh4Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        eh4Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        a4f a4fVar = new a4f(eh4Var);
        b0e b0eVar = new b0e((byte) 11);
        b0eVar.d = a4fVar;
        m0c.c(1, new uz1(a, new zob(b0eVar), task.isSuccessful() ? (String) task.getResult() : z96.c.a(a.g)));
        return fx5Var;
    }
}
