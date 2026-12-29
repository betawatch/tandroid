// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jq7 {
    public final HashMap a = new HashMap();

    public jq7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            iq7 iq7Var = (iq7) it.next();
            iq7Var.getClass();
            if (this.a.containsKey(dt5.class)) {
                Integer num = (Integer) hashMap.get(dt5.class);
                ryh.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(dt5.class, iq7Var.a);
            hashMap.put(dt5.class, 0);
        }
    }
}
