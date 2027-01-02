// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oj7 {
    public final HashMap a = new HashMap();

    public oj7(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            nj7 nj7Var = (nj7) it.next();
            nj7Var.getClass();
            if (this.a.containsKey(yn5.class)) {
                Integer num = (Integer) hashMap.get(yn5.class);
                c7i.h(num);
                if (num.intValue() <= 0) {
                }
            }
            this.a.put(yn5.class, nj7Var.a);
            hashMap.put(yn5.class, 0);
        }
    }
}
