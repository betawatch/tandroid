// default package

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nd3 {
    public final String a;
    public final t25 b;

    public nd3(Set set, t25 t25Var) {
        this.a = b(set);
        this.b = t25Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            wb0 wb0Var = (wb0) it.next();
            sb.append(wb0Var.a);
            sb.append('/');
            sb.append(wb0Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        t25 t25Var = this.b;
        synchronized (((HashSet) t25Var.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) t25Var.a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(t25Var.B());
    }
}
