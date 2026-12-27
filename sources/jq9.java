// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jq9 {
    public final HashMap a = new HashMap();

    public jq9(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            iq9 iq9Var = (iq9) it.next();
            HashMap hashMap = this.a;
            iq9Var.getClass();
            hashMap.put(fa3.class, iq9Var.a);
        }
    }

    public jq9() {
    }
}
