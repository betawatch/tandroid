// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gp7 {
    public final HashMap a = new HashMap();

    public gp7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            fp7 fp7Var = (fp7) it.next();
            fp7Var.getClass();
            if (this.a.containsKey(xs5.class)) {
                Integer num = (Integer) hashMap.get(xs5.class);
                n7f.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(xs5.class, fp7Var.a);
            hashMap.put(xs5.class, 0);
        }
    }
}
