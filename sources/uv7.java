// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uv7 {
    public final HashMap a = new HashMap();

    public uv7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            tv7 tv7Var = (tv7) it.next();
            tv7Var.getClass();
            if (this.a.containsKey(oy5.class)) {
                Integer num = (Integer) hashMap.get(oy5.class);
                t2h.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(oy5.class, tv7Var.a);
            hashMap.put(oy5.class, 0);
        }
    }
}
