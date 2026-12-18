// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class icd implements Runnable {
    public final /* synthetic */ jcd a;

    public icd(jcd jcdVar) {
        this.a = jcdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        jcd jcdVar = this.a;
        WeakHashMap weakHashMap = jcdVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new ci((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            jcdVar.a();
        } else {
            jcdVar.d.postDelayed(this, 250L);
        }
    }
}
