// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class t26 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public t26(int i, Bitmap bitmap) {
        rjf.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        rjf.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static t26 a(int i, Bitmap bitmap) {
        ksf a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        t26 t26Var = new t26(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (etf.class) {
            a = etf.a(new orf());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        zcf zcfVar = zcf.b;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(zcfVar) != null && elapsedRealtime3 - ((Long) hashMap.get(zcfVar)).longValue() <= 30000) {
            return t26Var;
        }
        hashMap.put(zcfVar, Long.valueOf(elapsedRealtime3));
        yl4 yl4Var = new yl4();
        yl4Var.c = saf.b;
        yl4Var.b = tbf.b;
        yl4Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        yl4Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        yl4Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        yl4Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        yl4Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ccf ccfVar = new ccf(yl4Var);
        x3e x3eVar = new x3e((byte) 14);
        x3eVar.d = ccfVar;
        u9e.a(1, new v12(a, new t7b(x3eVar), task.isSuccessful() ? (String) task.getResult() : xf6.c.a(a.g)));
        return t26Var;
    }
}
