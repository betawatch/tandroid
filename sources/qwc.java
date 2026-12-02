// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
