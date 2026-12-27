// default package

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bj3 {
    public final String a;
    public final jb5 b;

    public bj3(Set set, jb5 jb5Var) {
        this.a = b(set);
        this.b = jb5Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            sc0 sc0Var = (sc0) it.next();
            sb.append(sc0Var.a);
            sb.append('/');
            sb.append(sc0Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        jb5 jb5Var = this.b;
        synchronized (((HashSet) jb5Var.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) jb5Var.a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(jb5Var.R0());
    }
}
