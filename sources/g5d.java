// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class g5d implements Runnable {
    public final /* synthetic */ h5d a;

    public g5d(h5d h5dVar) {
        this.a = h5dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        h5d h5dVar = this.a;
        WeakHashMap weakHashMap = h5dVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new bi((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            h5dVar.a();
        } else {
            h5dVar.d.postDelayed(this, 250L);
        }
    }
}
