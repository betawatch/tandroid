// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class re9 {
    public final HashMap a = new HashMap();

    public re9(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            qe9 qe9Var = (qe9) it.next();
            HashMap hashMap = this.a;
            qe9Var.getClass();
            hashMap.put(t63.class, qe9Var.a);
        }
    }

    public final void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) this.a.remove(runnable);
        if (runnable2 != null) {
            gl.r(runnable2);
        }
    }

    public final void b() {
        HashMap hashMap = this.a;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            gl.r((Runnable) ((Map.Entry) it.next()).getValue());
        }
        hashMap.clear();
    }

    public re9() {
    }
}
