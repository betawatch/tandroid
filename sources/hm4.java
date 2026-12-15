// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class hm4 implements ye0 {
    public static final AtomicReference a = new AtomicReference();

    @Override // ye0
    public final void a(boolean z) {
        synchronized (jm4.k) {
            ArrayList arrayList = new ArrayList(jm4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                jm4 jm4Var = (jm4) obj;
                if (jm4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = jm4Var.i.iterator();
                    while (it.hasNext()) {
                        jm4 jm4Var2 = ((gm4) it.next()).a;
                        if (!z) {
                            ((de3) jm4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
