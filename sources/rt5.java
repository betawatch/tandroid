// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rt5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public rt5(int i, Bitmap bitmap) {
        z6i.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        z6i.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static rt5 a(int i, Bitmap bitmap) {
        nei b;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        rt5 rt5Var = new rt5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (ifi.class) {
            b = ifi.b(new sdi());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        dzh dzhVar = dzh.b;
        Task task = b.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = b.i;
        if (hashMap.get(dzhVar) != null && elapsedRealtime3 - ((Long) hashMap.get(dzhVar)).longValue() <= 30000) {
            return rt5Var;
        }
        hashMap.put(dzhVar, Long.valueOf(elapsedRealtime3));
        xf4 xf4Var = new xf4();
        xf4Var.c = wwh.b;
        xf4Var.b = xxh.b;
        xf4Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        xf4Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        xf4Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        xf4Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        xf4Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        gyh gyhVar = new gyh(xf4Var);
        qqf qqfVar = new qqf((byte) 23);
        qqfVar.d = gyhVar;
        mqg mqgVar = new mqg();
        mqgVar.b = new rlf();
        mqgVar.a = qqfVar;
        rfi.k();
        emg.a(1, new ty1(b, mqgVar, task.isSuccessful() ? (String) task.getResult() : j66.c.a(b.g)));
        return rt5Var;
    }
}
