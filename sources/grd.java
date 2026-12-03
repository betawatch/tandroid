// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class grd extends xpd implements Set, j$.util.Set {
    public transient oqd b;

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

    @Override // xpd
    public oqd k() {
        oqd oqdVar = this.b;
        if (oqdVar != null) {
            return oqdVar;
        }
        oqd n = n();
        this.b = n;
        return n;
    }

    public oqd n() {
        Object[] array = toArray(xpd.a);
        cqd cqdVar = oqd.b;
        return oqd.o(array.length, array);
    }
}
