// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dm7 {
    public final HashMap a = new HashMap();

    public dm7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            cm7 cm7Var = (cm7) it.next();
            cm7Var.getClass();
            if (this.a.containsKey(lp5.class)) {
                Integer num = (Integer) hashMap.get(lp5.class);
                w1f.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(lp5.class, cm7Var.a);
            hashMap.put(lp5.class, 0);
        }
    }
}
