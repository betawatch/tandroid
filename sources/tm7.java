// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class tm7 {
    public final HashMap a = new HashMap();

    public tm7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            sm7 sm7Var = (sm7) it.next();
            sm7Var.getClass();
            if (this.a.containsKey(gq5.class)) {
                Integer num = (Integer) hashMap.get(gq5.class);
                u2f.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(gq5.class, sm7Var.a);
            hashMap.put(gq5.class, 0);
        }
    }
}
