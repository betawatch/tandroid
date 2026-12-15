// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ep7 {
    public final HashMap a = new HashMap();

    public ep7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            dp7 dp7Var = (dp7) it.next();
            dp7Var.getClass();
            if (this.a.containsKey(vs5.class)) {
                Integer num = (Integer) hashMap.get(vs5.class);
                l7f.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(vs5.class, dp7Var.a);
            hashMap.put(vs5.class, 0);
        }
    }
}
