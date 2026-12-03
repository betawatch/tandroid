// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class sm7 {
    public final HashMap a = new HashMap();

    public sm7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            rm7 rm7Var = (rm7) it.next();
            rm7Var.getClass();
            if (this.a.containsKey(eq5.class)) {
                Integer num = (Integer) hashMap.get(eq5.class);
                u2f.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(eq5.class, rm7Var.a);
            hashMap.put(eq5.class, 0);
        }
    }
}
