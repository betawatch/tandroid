// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ir9 {
    public final HashMap a = new HashMap();

    public ir9(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hr9 hr9Var = (hr9) it.next();
            HashMap hashMap = this.a;
            hr9Var.getClass();
            hashMap.put(ga3.class, hr9Var.a);
        }
    }

    public ir9() {
    }
}
