// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class it5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public it5(int i, Bitmap bitmap) {
        x1f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        x1f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static it5 a(int i, Bitmap bitmap) {
        obf a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        it5 it5Var = new it5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (icf.class) {
            a = icf.a(new taf());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        ewe eweVar = ewe.b;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(eweVar) != null && elapsedRealtime3 - ((Long) hashMap.get(eweVar)).longValue() <= 30000) {
            return it5Var;
        }
        hashMap.put(eweVar, Long.valueOf(elapsedRealtime3));
        as2 as2Var = new as2();
        as2Var.c = xte.b;
        as2Var.b = yue.b;
        as2Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        as2Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        as2Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        as2Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        as2Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        hve hveVar = new hve(as2Var);
        nxd nxdVar = new nxd((byte) 8);
        nxdVar.d = hveVar;
        psb.c(1, new jz1(a, new qob(nxdVar), task.isSuccessful() ? (String) task.getResult() : x56.c.a(a.g)));
        return it5Var;
    }
}
