// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class eo7 {
    public final HashMap a = new HashMap();

    public eo7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            do7 do7Var = (do7) it.next();
            do7Var.getClass();
            if (this.a.containsKey(xr5.class)) {
                Integer num = (Integer) hashMap.get(xr5.class);
                f5f.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(xr5.class, do7Var.a);
            hashMap.put(xr5.class, 0);
        }
    }
}
