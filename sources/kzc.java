// default package

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class kzc implements Runnable {
    public final /* synthetic */ lzc a;

    public kzc(lzc lzcVar) {
        this.a = lzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        lzc lzcVar = this.a;
        WeakHashMap weakHashMap = lzcVar.e;
        Collection.-EL.removeIf(weakHashMap.entrySet(), new vh((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            lzcVar.a();
        } else {
            lzcVar.d.postDelayed(this, 250L);
        }
    }
}
