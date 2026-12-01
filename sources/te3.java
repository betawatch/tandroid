// default package

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class te3 {
    public final String a;
    public final l25 b;

    public te3(Set set, l25 l25Var) {
        this.a = b(set);
        this.b = l25Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ka0 ka0Var = (ka0) it.next();
            sb.append(ka0Var.a);
            sb.append('/');
            sb.append(ka0Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        l25 l25Var = this.b;
        synchronized (((HashSet) l25Var.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) l25Var.a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(l25Var.O());
    }
}
