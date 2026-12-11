// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class uzc implements Runnable {
    public final /* synthetic */ vzc a;

    public uzc(vzc vzcVar) {
        this.a = vzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        vzc vzcVar = this.a;
        WeakHashMap weakHashMap = vzcVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new ai((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            vzcVar.a();
        } else {
            vzcVar.d.postDelayed(this, 250L);
        }
    }
}
