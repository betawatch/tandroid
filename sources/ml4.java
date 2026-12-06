// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ml4 implements se0 {
    public static final AtomicReference a = new AtomicReference();

    @Override // se0
    public final void a(boolean z) {
        synchronized (ol4.k) {
            ArrayList arrayList = new ArrayList(ol4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ol4 ol4Var = (ol4) obj;
                if (ol4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = ol4Var.i.iterator();
                    while (it.hasNext()) {
                        ol4 ol4Var2 = ((ll4) it.next()).a;
                        if (!z) {
                            ((md3) ol4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
