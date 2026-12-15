// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class v1d implements Runnable {
    public final /* synthetic */ w1d a;

    public v1d(w1d w1dVar) {
        this.a = w1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        w1d w1dVar = this.a;
        WeakHashMap weakHashMap = w1dVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new bi((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            w1dVar.a();
        } else {
            w1dVar.d.postDelayed(this, 250L);
        }
    }
}
