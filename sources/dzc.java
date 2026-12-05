// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class dzc implements Runnable {
    public final /* synthetic */ ezc a;

    public dzc(ezc ezcVar) {
        this.a = ezcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        ezc ezcVar = this.a;
        WeakHashMap weakHashMap = ezcVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new ph((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            ezcVar.a();
        } else {
            ezcVar.d.postDelayed(this, 250L);
        }
    }
}
