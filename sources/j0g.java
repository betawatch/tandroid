// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class j0g implements Runnable {
    public final /* synthetic */ k0g a;

    public j0g(k0g k0gVar) {
        this.a = k0gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        k0g k0gVar = this.a;
        WeakHashMap weakHashMap = k0gVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new uf((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            k0gVar.a();
        } else {
            k0gVar.d.postDelayed(this, 250L);
        }
    }
}
