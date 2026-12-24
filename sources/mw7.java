// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mw7 {
    public final HashMap a = new HashMap();

    public mw7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            lw7 lw7Var = (lw7) it.next();
            lw7Var.getClass();
            if (this.a.containsKey(zy5.class)) {
                Integer num = (Integer) hashMap.get(zy5.class);
                zkf.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(zy5.class, lw7Var.a);
            hashMap.put(zy5.class, 0);
        }
    }
}
