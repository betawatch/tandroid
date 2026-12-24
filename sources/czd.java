// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class czd extends sxd implements Set, j$.util.Set {
    public transient jyd b;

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

    @Override // sxd
    public jyd k() {
        jyd jydVar = this.b;
        if (jydVar != null) {
            return jydVar;
        }
        jyd n = n();
        this.b = n;
        return n;
    }

    public jyd n() {
        Object[] array = toArray(sxd.a);
        xxd xxdVar = jyd.b;
        return jyd.o(array.length, array);
    }
}
