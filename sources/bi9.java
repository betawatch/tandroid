// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bi9 {
    public final HashMap a = new HashMap();

    public bi9(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ai9 ai9Var = (ai9) it.next();
            HashMap hashMap = this.a;
            ai9Var.getClass();
            hashMap.put(w73.class, ai9Var.a);
        }
    }

    public bi9() {
    }
}
