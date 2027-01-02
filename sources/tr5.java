// default package

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tr5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public tr5(int i, Bitmap bitmap) {
        c7i.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        c7i.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static tr5 a(int i, Bitmap bitmap) {
        hei b;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        tr5 tr5Var = new tr5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (bfi.class) {
            b = bfi.b(new mdi());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        wyh wyhVar = wyh.b;
        Task task = b.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = b.i;
        if (hashMap.get(wyhVar) != null && elapsedRealtime3 - ((Long) hashMap.get(wyhVar)).longValue() <= 30000) {
            return tr5Var;
        }
        hashMap.put(wyhVar, Long.valueOf(elapsedRealtime3));
        ee4 ee4Var = new ee4();
        ee4Var.c = pwh.b;
        ee4Var.b = qxh.b;
        ee4Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ee4Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ee4Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ee4Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        ee4Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        zxh zxhVar = new zxh(ee4Var);
        mlf mlfVar = new mlf((byte) 25);
        mlfVar.d = zxhVar;
        slg slgVar = new slg();
        slgVar.b = new rlf();
        slgVar.a = mlfVar;
        kfi.l();
        zlg.a(1, new gy1(b, slgVar, task.isSuccessful() ? (String) task.getResult() : e46.c.a(b.g)));
        return tr5Var;
    }
}
