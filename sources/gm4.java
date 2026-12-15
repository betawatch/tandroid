// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gm4 implements ye0 {
    public static final AtomicReference a = new AtomicReference();

    @Override // ye0
    public final void a(boolean z) {
        synchronized (im4.k) {
            ArrayList arrayList = new ArrayList(im4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                im4 im4Var = (im4) obj;
                if (im4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = im4Var.i.iterator();
                    while (it.hasNext()) {
                        im4 im4Var2 = ((fm4) it.next()).a;
                        if (!z) {
                            ((de3) im4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
