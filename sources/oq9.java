// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class oq9 {
    public final HashMap a = new HashMap();

    public oq9(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            nq9 nq9Var = (nq9) it.next();
            HashMap hashMap = this.a;
            nq9Var.getClass();
            hashMap.put(na3.class, nq9Var.a);
        }
    }

    public oq9() {
    }
}
