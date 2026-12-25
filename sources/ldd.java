// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ldd implements Runnable {
    public final /* synthetic */ mdd a;

    public ldd(mdd mddVar) {
        this.a = mddVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        mdd mddVar = this.a;
        WeakHashMap weakHashMap = mddVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new cj((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            mddVar.a();
        } else {
            mddVar.d.postDelayed(this, 250L);
        }
    }
}
