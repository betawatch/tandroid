// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class mf3 {
    public final String a;
    public final g35 b;

    public mf3(Set set, g35 g35Var) {
        this.a = b(set);
        this.b = g35Var;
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
        g35 g35Var = this.b;
        synchronized (g35Var.a) {
            unmodifiableSet = DesugarCollections.unmodifiableSet(g35Var.a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(g35Var.b());
    }
}
