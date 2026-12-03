// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class mxc implements Runnable {
    public final /* synthetic */ nxc a;

    public mxc(nxc nxcVar) {
        this.a = nxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        nxc nxcVar = this.a;
        WeakHashMap weakHashMap = nxcVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new ph((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            nxcVar.a();
        } else {
            nxcVar.d.postDelayed(this, 250L);
        }
    }
}
