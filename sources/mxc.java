// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
