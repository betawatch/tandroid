// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ms5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public ms5(int i, Bitmap bitmap) {
        r0f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        r0f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static ms5 a(int i, Bitmap bitmap) {
        laf b;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ms5 ms5Var = new ms5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (fbf.class) {
            b = fbf.b(new q9f());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        bve bveVar = bve.b;
        Task task = b.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = b.i;
        if (hashMap.get(bveVar) != null && elapsedRealtime3 - ((Long) hashMap.get(bveVar)).longValue() <= 30000) {
            return ms5Var;
        }
        hashMap.put(bveVar, Long.valueOf(elapsedRealtime3));
        hr2 hr2Var = new hr2();
        hr2Var.c = use.b;
        hr2Var.b = vte.b;
        hr2Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        hr2Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        hr2Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        hr2Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        hr2Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        eue eueVar = new eue(hr2Var);
        jwd jwdVar = new jwd((byte) 8);
        jwdVar.d = eueVar;
        irb.c(1, new xy1(b, new ylc(jwdVar), task.isSuccessful() ? (String) task.getResult() : a56.c.a(b.g)));
        return ms5Var;
    }
}
