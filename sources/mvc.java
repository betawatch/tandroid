// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class mvc implements Runnable {
    public final /* synthetic */ nvc a;

    public mvc(nvc nvcVar) {
        this.a = nvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        nvc nvcVar = this.a;
        WeakHashMap weakHashMap = nvcVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new hh((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            nvcVar.a();
        } else {
            nvcVar.d.postDelayed(this, 250L);
        }
    }
}
