// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class or9 {
    public final HashMap a = new HashMap();

    public or9(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            nr9 nr9Var = (nr9) it.next();
            HashMap hashMap = this.a;
            nr9Var.getClass();
            hashMap.put(pa3.class, nr9Var.a);
        }
    }

    public or9() {
    }
}
