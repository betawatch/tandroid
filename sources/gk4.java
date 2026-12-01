// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class gk4 implements zd0 {
    public static final AtomicReference a = new AtomicReference();

    @Override // zd0
    public final void a(boolean z) {
        synchronized (ik4.k) {
            ArrayList arrayList = new ArrayList(ik4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ik4 ik4Var = (ik4) obj;
                if (ik4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = ik4Var.i.iterator();
                    while (it.hasNext()) {
                        ik4 ik4Var2 = ((fk4) it.next()).a;
                        if (!z) {
                            ((nc3) ik4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
