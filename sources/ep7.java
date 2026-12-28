// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ep7 {
    public final HashMap a = new HashMap();

    public ep7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            dp7 dp7Var = (dp7) it.next();
            dp7Var.getClass();
            if (this.a.containsKey(bt5.class)) {
                Integer num = (Integer) hashMap.get(bt5.class);
                dvh.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(bt5.class, dp7Var.a);
            hashMap.put(bt5.class, 0);
        }
    }
}
