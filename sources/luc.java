// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class luc implements Runnable {
    public final /* synthetic */ muc a;

    public luc(muc mucVar) {
        this.a = mucVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        muc mucVar = this.a;
        WeakHashMap weakHashMap = mucVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new hi((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            mucVar.a();
        } else {
            mucVar.d.postDelayed(this, 250L);
        }
    }
}
