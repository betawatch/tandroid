// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class lxc implements Runnable {
    public final /* synthetic */ mxc a;

    public lxc(mxc mxcVar) {
        this.a = mxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        mxc mxcVar = this.a;
        WeakHashMap weakHashMap = mxcVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new oh((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            mxcVar.a();
        } else {
            mxcVar.d.postDelayed(this, 250L);
        }
    }
}
