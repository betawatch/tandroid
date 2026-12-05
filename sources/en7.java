// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class en7 {
    public final HashMap a = new HashMap();

    public en7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            dn7 dn7Var = (dn7) it.next();
            dn7Var.getClass();
            if (this.a.containsKey(nq5.class)) {
                Integer num = (Integer) hashMap.get(nq5.class);
                n4f.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(nq5.class, dn7Var.a);
            hashMap.put(nq5.class, 0);
        }
    }
}
