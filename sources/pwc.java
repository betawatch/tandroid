// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class pwc implements Runnable {
    public final /* synthetic */ qwc a;

    public pwc(qwc qwcVar) {
        this.a = qwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        qwc qwcVar = this.a;
        WeakHashMap weakHashMap = qwcVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new gh((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            qwcVar.a();
        } else {
            qwcVar.d.postDelayed(this, 250L);
        }
    }
}
