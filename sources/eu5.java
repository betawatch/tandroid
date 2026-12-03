// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class eu5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public eu5(int i, Bitmap bitmap) {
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

    public static eu5 a(int i, Bitmap bitmap) {
        ncf a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        eu5 eu5Var = new eu5(i, bitmap);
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
            return eu5Var;
        }
        hashMap.put(bxeVar, Long.valueOf(elapsedRealtime3));
        os2 os2Var = new os2();
        os2Var.c = uue.b;
        os2Var.b = vve.b;
        os2Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        os2Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        os2Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        os2Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        os2Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ewe eweVar = new ewe(os2Var);
        myd mydVar = new myd((byte) 8);
        mydVar.d = eweVar;
        zzb.c(1, new xz1(a, new qib(mydVar), task.isSuccessful() ? (String) task.getResult() : t66.c.a(a.g)));
        return eu5Var;
    }
}
