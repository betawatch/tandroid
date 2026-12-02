// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class du5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public du5(int i, Bitmap bitmap) {
        v2f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        v2f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static du5 a(int i, Bitmap bitmap) {
        ocf a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        du5 du5Var = new du5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (idf.class) {
            a = idf.a(new tbf());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        cxe cxeVar = cxe.b;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(cxeVar) != null && elapsedRealtime3 - ((Long) hashMap.get(cxeVar)).longValue() <= 30000) {
            return du5Var;
        }
        hashMap.put(cxeVar, Long.valueOf(elapsedRealtime3));
        ns2 ns2Var = new ns2();
        ns2Var.c = vue.b;
        ns2Var.b = wve.b;
        ns2Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ns2Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ns2Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ns2Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        ns2Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        fwe fweVar = new fwe(ns2Var);
        nyd nydVar = new nyd((byte) 8);
        nydVar.d = fweVar;
        utb.c(1, new wz1(a, new qib(nydVar), task.isSuccessful() ? (String) task.getResult() : s66.c.a(a.g)));
        return du5Var;
    }
}
