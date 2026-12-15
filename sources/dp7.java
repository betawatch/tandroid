// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class dp7 {
    public final HashMap a = new HashMap();

    public dp7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            cp7 cp7Var = (cp7) it.next();
            cp7Var.getClass();
            if (this.a.containsKey(us5.class)) {
                Integer num = (Integer) hashMap.get(us5.class);
                j7f.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(us5.class, cp7Var.a);
            hashMap.put(us5.class, 0);
        }
    }
}
