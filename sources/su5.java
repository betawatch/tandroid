// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class su5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public su5(int i, Bitmap bitmap) {
        r4f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        r4f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static su5 a(int i, Bitmap bitmap) {
        ief a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        su5 su5Var = new su5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (dff.class) {
            a = dff.a(new ndf());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        wye wyeVar = wye.b;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(wyeVar) != null && elapsedRealtime3 - ((Long) hashMap.get(wyeVar)).longValue() <= 30000) {
            return su5Var;
        }
        hashMap.put(wyeVar, Long.valueOf(elapsedRealtime3));
        ss2 ss2Var = new ss2();
        ss2Var.c = pwe.b;
        ss2Var.b = qxe.b;
        ss2Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ss2Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ss2Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ss2Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        ss2Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        zxe zxeVar = new zxe(ss2Var);
        g0e g0eVar = new g0e((byte) 8);
        g0eVar.d = zxeVar;
        pvb.c(1, new b02(a, new bec(g0eVar), task.isSuccessful() ? (String) task.getResult() : h76.c.a(a.g)));
        return su5Var;
    }
}
