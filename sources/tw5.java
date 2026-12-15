// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class tw5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public tw5(int i, Bitmap bitmap) {
        l7f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        l7f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static tw5 a(int i, Bitmap bitmap) {
        xgf b;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        tw5 tw5Var = new tw5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (shf.class) {
            b = shf.b(new cgf());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        m1f m1fVar = m1f.b;
        Task task = b.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = b.i;
        if (hashMap.get(m1fVar) != null && elapsedRealtime3 - ((Long) hashMap.get(m1fVar)).longValue() <= 30000) {
            return tw5Var;
        }
        hashMap.put(m1fVar, Long.valueOf(elapsedRealtime3));
        it2 it2Var = new it2();
        it2Var.c = fze.b;
        it2Var.b = g0f.b;
        it2Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        it2Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        it2Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        it2Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        it2Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        p0f p0fVar = new p0f(it2Var);
        byd bydVar = new byd((byte) 10);
        bydVar.d = p0fVar;
        l4c.c(1, new b02(b, new sgc(bydVar), task.isSuccessful() ? (String) task.getResult() : l96.c.a(b.g)));
        return tw5Var;
    }
}
