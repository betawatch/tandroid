// default package

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class fg3 {
    public final String a;
    public final d65 b;

    public fg3(Set set, d65 d65Var) {
        this.a = b(set);
        this.b = d65Var;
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
        d65 d65Var = this.b;
        synchronized (((HashSet) d65Var.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) d65Var.a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(d65Var.x());
    }
}
