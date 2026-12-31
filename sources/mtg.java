// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class mtg extends csg implements Set, j$.util.Set {
    public transient tsg b;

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

    @Override // csg
    public tsg k() {
        tsg tsgVar = this.b;
        if (tsgVar != null) {
            return tsgVar;
        }
        tsg n = n();
        this.b = n;
        return n;
    }

    public tsg n() {
        Object[] array = toArray(csg.a);
        hsg hsgVar = tsg.b;
        return tsg.o(array.length, array);
    }
}
