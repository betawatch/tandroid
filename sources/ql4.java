// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ql4 implements xe0 {
    public static final AtomicReference a = new AtomicReference();

    @Override // xe0
    public final void a(boolean z) {
        synchronized (sl4.k) {
            ArrayList arrayList = new ArrayList(sl4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                sl4 sl4Var = (sl4) obj;
                if (sl4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = sl4Var.i.iterator();
                    while (it.hasNext()) {
                        sl4 sl4Var2 = ((pl4) it.next()).a;
                        if (!z) {
                            ((rd3) sl4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
