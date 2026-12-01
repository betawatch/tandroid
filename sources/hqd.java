// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class hqd extends yod implements Set, j$.util.Set {
    public transient ppd b;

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

    @Override // yod
    public ppd k() {
        ppd ppdVar = this.b;
        if (ppdVar != null) {
            return ppdVar;
        }
        ppd n = n();
        this.b = n;
        return n;
    }

    public ppd n() {
        Object[] array = toArray(yod.a);
        dpd dpdVar = ppd.b;
        return ppd.o(array.length, array);
    }
}
