// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
