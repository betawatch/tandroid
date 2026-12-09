// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class c0d implements Runnable {
    public final /* synthetic */ d0d a;

    public c0d(d0d d0dVar) {
        this.a = d0dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        d0d d0dVar = this.a;
        WeakHashMap weakHashMap = d0dVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new bi((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            d0dVar.a();
        } else {
            d0dVar.d.postDelayed(this, 250L);
        }
    }
}
