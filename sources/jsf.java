// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class jsf implements Runnable {
    public final /* synthetic */ ksf a;

    public jsf(ksf ksfVar) {
        this.a = ksfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        ksf ksfVar = this.a;
        WeakHashMap weakHashMap = ksfVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new rf((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            ksfVar.a();
        } else {
            ksfVar.d.postDelayed(this, 250L);
        }
    }
}
