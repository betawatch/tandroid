// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ftg extends vrg implements Set, j$.util.Set {
    public transient msg b;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    return containsAll(set);
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i += next != null ? next.hashCode() : 0;
        }
        return i;
    }

    @Override // vrg
    public msg k() {
        msg msgVar = this.b;
        if (msgVar != null) {
            return msgVar;
        }
        msg n = n();
        this.b = n;
        return n;
    }

    public msg n() {
        Object[] array = toArray(vrg.a);
        asg asgVar = msg.b;
        return msg.o(array.length, array);
    }
}
