// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class al4 implements me0 {
    public static final AtomicReference a = new AtomicReference();

    @Override // me0
    public final void a(boolean z) {
        synchronized (cl4.k) {
            ArrayList arrayList = new ArrayList(cl4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                cl4 cl4Var = (cl4) obj;
                if (cl4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = cl4Var.i.iterator();
                    while (it.hasNext()) {
                        cl4 cl4Var2 = ((zk4) it.next()).a;
                        if (!z) {
                            ((gd3) cl4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
