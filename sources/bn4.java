// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bn4 implements nf0 {
    public static final AtomicReference a = new AtomicReference();

    @Override // nf0
    public final void a(boolean z) {
        synchronized (dn4.k) {
            ArrayList arrayList = new ArrayList(dn4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                dn4 dn4Var = (dn4) obj;
                if (dn4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = dn4Var.i.iterator();
                    while (it.hasNext()) {
                        dn4 dn4Var2 = ((an4) it.next()).a;
                        if (!z) {
                            ((xd3) dn4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
