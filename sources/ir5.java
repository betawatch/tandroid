// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ir5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public ir5(int i, Bitmap bitmap) {
        vye.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        vye.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static ir5 a(int i, Bitmap bitmap) {
        t8f b;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ir5 ir5Var = new ir5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (n9f.class) {
            b = n9f.b(new y7f());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        ite iteVar = ite.b;
        Task task = b.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = b.i;
        if (hashMap.get(iteVar) != null && elapsedRealtime3 - ((Long) hashMap.get(iteVar)).longValue() <= 30000) {
            return ir5Var;
        }
        hashMap.put(iteVar, Long.valueOf(elapsedRealtime3));
        ce4 ce4Var = new ce4();
        ce4Var.c = bre.b;
        ce4Var.b = cse.b;
        ce4Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ce4Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ce4Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ce4Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        ce4Var.g = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        lse lseVar = new lse(ce4Var);
        ewd ewdVar = new ewd((byte) 7);
        ewdVar.d = lseVar;
        mqb.c(1, new xy1(b, new qkc(ewdVar), task.isSuccessful() ? (String) task.getResult() : x36.c.a(b.g)));
        return ir5Var;
    }
}
