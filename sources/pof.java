// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class pof implements Runnable {
    public final /* synthetic */ qof a;

    public pof(qof qofVar) {
        this.a = qofVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        qof qofVar = this.a;
        WeakHashMap weakHashMap = qofVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new rf((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            qofVar.a();
        } else {
            qofVar.d.postDelayed(this, 250L);
        }
    }
}
