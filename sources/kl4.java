// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class kl4 implements ne0 {
    public static final AtomicReference a = new AtomicReference();

    @Override // ne0
    public final void a(boolean z) {
        synchronized (ml4.k) {
            ArrayList arrayList = new ArrayList(ml4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ml4 ml4Var = (ml4) obj;
                if (ml4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = ml4Var.i.iterator();
                    while (it.hasNext()) {
                        ml4 ml4Var2 = ((jl4) it.next()).a;
                        if (!z) {
                            ((gd3) ml4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
