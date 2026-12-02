// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class dm7 {
    public final HashMap a = new HashMap();

    public dm7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            cm7 cm7Var = (cm7) it.next();
            cm7Var.getClass();
            if (this.a.containsKey(kp5.class)) {
                Integer num = (Integer) hashMap.get(kp5.class);
                x1f.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(kp5.class, cm7Var.a);
            hashMap.put(kp5.class, 0);
        }
    }
}
