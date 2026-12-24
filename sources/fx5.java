// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class fx5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public fx5(int i, Bitmap bitmap) {
        raf.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        raf.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static fx5 a(int i, Bitmap bitmap) {
        hkf a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        fx5 fx5Var = new fx5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (clf.class) {
            a = clf.a(new mjf());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        w4f w4fVar = w4f.b;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(w4fVar) != null && elapsedRealtime3 - ((Long) hashMap.get(w4fVar)).longValue() <= 30000) {
            return fx5Var;
        }
        hashMap.put(w4fVar, Long.valueOf(elapsedRealtime3));
        eh4 eh4Var = new eh4();
        eh4Var.c = p2f.b;
        eh4Var.b = q3f.b;
        eh4Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        eh4Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        eh4Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        eh4Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        eh4Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        z3f z3fVar = new z3f(eh4Var);
        b0e b0eVar = new b0e((byte) 11);
        b0eVar.d = z3fVar;
        m0c.c(1, new uz1(a, new zob(b0eVar), task.isSuccessful() ? (String) task.getResult() : z96.c.a(a.g)));
        return fx5Var;
    }
}
