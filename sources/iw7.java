// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class iw7 {
    public final HashMap a = new HashMap();

    public iw7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hw7 hw7Var = (hw7) it.next();
            hw7Var.getClass();
            if (this.a.containsKey(qy5.class)) {
                Integer num = (Integer) hashMap.get(qy5.class);
                g4h.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(qy5.class, hw7Var.a);
            hashMap.put(qy5.class, 0);
        }
    }
}
