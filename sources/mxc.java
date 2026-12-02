// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        Collection.-EL.removeIf(weakHashMap.entrySet(), new oh((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            nxcVar.a();
        } else {
            nxcVar.d.postDelayed(this, 250L);
        }
    }
}
