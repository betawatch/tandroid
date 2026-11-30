// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class buc implements Runnable {
    public final /* synthetic */ cuc a;

    public buc(cuc cucVar) {
        this.a = cucVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        cuc cucVar = this.a;
        WeakHashMap weakHashMap = cucVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new gh((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            cucVar.a();
        } else {
            cucVar.d.postDelayed(this, 250L);
        }
    }
}
