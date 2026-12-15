// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ig3 {
    public final String a;
    public final s55 b;

    public ig3(Set set, s55 s55Var) {
        this.a = b(set);
        this.b = s55Var;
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
        s55 s55Var = this.b;
        synchronized (s55Var.a) {
            unmodifiableSet = DesugarCollections.unmodifiableSet(s55Var.a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(s55Var.b());
    }
}
