// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class iq7 {
    public final HashMap a = new HashMap();

    public iq7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hq7 hq7Var = (hq7) it.next();
            hq7Var.getClass();
            if (this.a.containsKey(it5.class)) {
                Integer num = (Integer) hashMap.get(it5.class);
                saf.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(it5.class, hq7Var.a);
            hashMap.put(it5.class, 0);
        }
    }
}
