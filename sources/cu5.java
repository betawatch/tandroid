// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cu5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public cu5(int i, Bitmap bitmap) {
        u2f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        u2f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static cu5 a(int i, Bitmap bitmap) {
        ncf a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        cu5 cu5Var = new cu5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (hdf.class) {
            a = hdf.a(new sbf());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        bxe bxeVar = bxe.b;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(bxeVar) != null && elapsedRealtime3 - ((Long) hashMap.get(bxeVar)).longValue() <= 30000) {
            return cu5Var;
        }
        hashMap.put(bxeVar, Long.valueOf(elapsedRealtime3));
        ns2 ns2Var = new ns2();
        ns2Var.c = uue.b;
        ns2Var.b = vve.b;
        ns2Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ns2Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ns2Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ns2Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        ns2Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ewe eweVar = new ewe(ns2Var);
        myd mydVar = new myd((byte) 8);
        mydVar.d = eweVar;
        ttb.c(1, new wz1(a, new pib(mydVar), task.isSuccessful() ? (String) task.getResult() : r66.c.a(a.g)));
        return cu5Var;
    }
}
