// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class mf3 {
    public final String a;
    public final f35 b;

    public mf3(Set set, f35 f35Var) {
        this.a = b(set);
        this.b = f35Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            xa0 xa0Var = (xa0) it.next();
            sb.append(xa0Var.a);
            sb.append('/');
            sb.append(xa0Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        f35 f35Var = this.b;
        synchronized (f35Var.a) {
            unmodifiableSet = DesugarCollections.unmodifiableSet(f35Var.a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(f35Var.b());
    }
}
