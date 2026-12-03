// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class nf3 {
    public final String a;
    public final h35 b;

    public nf3(Set set, h35 h35Var) {
        this.a = b(set);
        this.b = h35Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ya0 ya0Var = (ya0) it.next();
            sb.append(ya0Var.a);
            sb.append('/');
            sb.append(ya0Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        h35 h35Var = this.b;
        synchronized (h35Var.a) {
            unmodifiableSet = DesugarCollections.unmodifiableSet(h35Var.a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(h35Var.b());
    }
}
