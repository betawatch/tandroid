// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bx5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public bx5(int i, Bitmap bitmap) {
        ryh.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        ryh.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static bx5 a(int i, Bitmap bitmap) {
        a7i a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        bx5 bx5Var = new bx5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (u7i.class) {
            a = u7i.a(new e6i());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        prh prhVar = prh.b;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(prhVar) != null && elapsedRealtime3 - ((Long) hashMap.get(prhVar)).longValue() <= 30000) {
            return bx5Var;
        }
        hashMap.put(prhVar, Long.valueOf(elapsedRealtime3));
        bi4 bi4Var = new bi4();
        bi4Var.c = iph.b;
        bi4Var.b = jqh.b;
        bi4Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        bi4Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        bi4Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        bi4Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        bi4Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        sqh sqhVar = new sqh(bi4Var);
        sbg sbgVar = new sbg((byte) 18);
        sbgVar.d = sqhVar;
        zkg.a(1, new wz1(a, new ul9(sbgVar), task.isSuccessful() ? (String) task.getResult() : u96.c.a(a.g)));
        return bx5Var;
    }
}
