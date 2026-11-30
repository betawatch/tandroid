// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kj4 implements pd0 {
    public static final AtomicReference a = new AtomicReference();

    @Override // pd0
    public final void a(boolean z) {
        synchronized (mj4.k) {
            ArrayList arrayList = new ArrayList(mj4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                mj4 mj4Var = (mj4) obj;
                if (mj4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = mj4Var.i.iterator();
                    while (it.hasNext()) {
                        mj4 mj4Var2 = ((jj4) it.next()).a;
                        if (!z) {
                            ((tb3) mj4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
