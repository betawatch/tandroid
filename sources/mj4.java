// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class mj4 implements pe0 {
    public static final AtomicReference a = new AtomicReference();

    @Override // pe0
    public final void a(boolean z) {
        synchronized (oj4.k) {
            ArrayList arrayList = new ArrayList(oj4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                oj4 oj4Var = (oj4) obj;
                if (oj4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = oj4Var.i.iterator();
                    while (it.hasNext()) {
                        oj4 oj4Var2 = ((lj4) it.next()).a;
                        if (!z) {
                            ((pc3) oj4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
