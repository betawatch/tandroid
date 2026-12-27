// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class dye implements Runnable {
    public final /* synthetic */ eye a;

    public dye(eye eyeVar) {
        this.a = eyeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        eye eyeVar = this.a;
        WeakHashMap weakHashMap = eyeVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new bj((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            eyeVar.a();
        } else {
            eyeVar.d.postDelayed(this, 250L);
        }
    }
}
