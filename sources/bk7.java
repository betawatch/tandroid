// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class bk7 {
    public final HashMap a = new HashMap();

    public bk7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ak7 ak7Var = (ak7) it.next();
            ak7Var.getClass();
            if (this.a.containsKey(kn5.class)) {
                Integer num = (Integer) hashMap.get(kn5.class);
                vye.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(kn5.class, ak7Var.a);
            hashMap.put(kn5.class, 0);
        }
    }
}
