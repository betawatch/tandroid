// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class m1d implements Runnable {
    public final /* synthetic */ n1d a;

    public m1d(n1d n1dVar) {
        this.a = n1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        n1d n1dVar = this.a;
        WeakHashMap weakHashMap = n1dVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new bi((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            n1dVar.a();
        } else {
            n1dVar.d.postDelayed(this, 250L);
        }
    }
}
