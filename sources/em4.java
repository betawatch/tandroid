// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class em4 implements ye0 {
    public static final AtomicReference a = new AtomicReference();

    @Override // ye0
    public final void a(boolean z) {
        synchronized (gm4.k) {
            ArrayList arrayList = new ArrayList(gm4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                gm4 gm4Var = (gm4) obj;
                if (gm4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = gm4Var.i.iterator();
                    while (it.hasNext()) {
                        gm4 gm4Var2 = ((dm4) it.next()).a;
                        if (!z) {
                            ((de3) gm4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
