// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class qwc implements Runnable {
    public final /* synthetic */ rwc a;

    public qwc(rwc rwcVar) {
        this.a = rwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        rwc rwcVar = this.a;
        WeakHashMap weakHashMap = rwcVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new gh((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            rwcVar.a();
        } else {
            rwcVar.d.postDelayed(this, 250L);
        }
    }
}
