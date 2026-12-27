// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class owe implements Runnable {
    public final /* synthetic */ pwe a;

    public owe(pwe pweVar) {
        this.a = pweVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        pwe pweVar = this.a;
        WeakHashMap weakHashMap = pweVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new bj((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            pweVar.a();
        } else {
            pweVar.d.postDelayed(this, 250L);
        }
    }
}
