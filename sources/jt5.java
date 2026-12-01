// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jt5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public jt5(int i, Bitmap bitmap) {
        w1f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        w1f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static jt5 a(int i, Bitmap bitmap) {
        nbf a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        jt5 jt5Var = new jt5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (hcf.class) {
            a = hcf.a(new saf());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        dwe dweVar = dwe.b;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(dweVar) != null && elapsedRealtime3 - ((Long) hashMap.get(dweVar)).longValue() <= 30000) {
            return jt5Var;
        }
        hashMap.put(dweVar, Long.valueOf(elapsedRealtime3));
        as2 as2Var = new as2();
        as2Var.c = wte.b;
        as2Var.b = xue.b;
        as2Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        as2Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        as2Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        as2Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        as2Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        gve gveVar = new gve(as2Var);
        mxd mxdVar = new mxd((byte) 8);
        mxdVar.d = gveVar;
        nsb.c(1, new jz1(a, new pob(mxdVar), task.isSuccessful() ? (String) task.getResult() : y56.c.a(a.g)));
        return jt5Var;
    }
}
