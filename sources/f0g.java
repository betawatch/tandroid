// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class f0g implements Runnable {
    public final /* synthetic */ g0g a;

    public f0g(g0g g0gVar) {
        this.a = g0gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        g0g g0gVar = this.a;
        WeakHashMap weakHashMap = g0gVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new rf((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            g0gVar.a();
        } else {
            g0gVar.d.postDelayed(this, 250L);
        }
    }
}
