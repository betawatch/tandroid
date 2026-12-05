// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class lu5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public lu5(int i, Bitmap bitmap) {
        n4f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        n4f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static lu5 a(int i, Bitmap bitmap) {
        cef a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        lu5 lu5Var = new lu5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (xef.class) {
            a = xef.a(new hdf());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        sye syeVar = sye.b;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(syeVar) != null && elapsedRealtime3 - ((Long) hashMap.get(syeVar)).longValue() <= 30000) {
            return lu5Var;
        }
        hashMap.put(syeVar, Long.valueOf(elapsedRealtime3));
        os2 os2Var = new os2();
        os2Var.c = lwe.b;
        os2Var.b = mxe.b;
        os2Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        os2Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        os2Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        os2Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        os2Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        vxe vxeVar = new vxe(os2Var);
        c0e c0eVar = new c0e((byte) 8);
        c0eVar.d = vxeVar;
        wub.c(1, new wz1(a, new dkb(c0eVar), task.isSuccessful() ? (String) task.getResult() : c76.c.a(a.g)));
        return lu5Var;
    }
}
