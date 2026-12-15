// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ig3 {
    public final String a;
    public final r55 b;

    public ig3(Set set, r55 r55Var) {
        this.a = b(set);
        this.b = r55Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            jb0 jb0Var = (jb0) it.next();
            sb.append(jb0Var.a);
            sb.append('/');
            sb.append(jb0Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        r55 r55Var = this.b;
        synchronized (r55Var.a) {
            unmodifiableSet = DesugarCollections.unmodifiableSet(r55Var.a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(r55Var.b());
    }
}
